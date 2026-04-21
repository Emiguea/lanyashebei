package com.lanyashebei.dormitory.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(AccessDeniedException.class)
    public String handleAccessDeniedException(
            AccessDeniedException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes,
            Model model) {
        
        logger.warn("访问被拒绝: {} - 用户: {}, URL: {}", 
                e.getMessage(),
                request.getUserPrincipal() != null ? request.getUserPrincipal().getName() : "匿名用户",
                request.getRequestURI());
        
        String referer = request.getHeader("Referer");
        if (referer != null && !referer.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:" + referer;
        }
        
        model.addAttribute("errorMessage", e.getMessage());
        model.addAttribute("errorType", "权限不足");
        return "error/access-denied";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgumentException(
            IllegalArgumentException e,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes) {
        
        logger.warn("参数错误: {}", e.getMessage());
        
        String referer = request.getHeader("Referer");
        if (referer != null && !referer.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:" + referer;
        }
        
        return "redirect:/error";
    }

    @ExceptionHandler(RuntimeException.class)
    public String handleRuntimeException(
            RuntimeException e,
            HttpServletRequest request,
            Model model) {
        
        logger.error("运行时异常: ", e);
        
        model.addAttribute("errorMessage", "系统内部错误，请联系管理员");
        model.addAttribute("errorType", "系统错误");
        model.addAttribute("exception", e.getMessage());
        return "error/error";
    }

    @ExceptionHandler(Exception.class)
    public String handleException(
            Exception e,
            HttpServletRequest request,
            Model model) {
        
        logger.error("未处理的异常: ", e);
        
        model.addAttribute("errorMessage", "系统发生未知错误，请联系管理员");
        model.addAttribute("errorType", "未知错误");
        return "error/error";
    }
}
