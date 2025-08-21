package com.prosper.tontine.web;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class SpaController {
  @RequestMapping({"/{path:[^\\.]*}", "/**/{path:[^\\.]*}"})
  public String forward(HttpServletRequest req) {
    String uri = req.getRequestURI();
    if (uri.startsWith("/api") || uri.startsWith("/assets") || uri.contains(".")) return "forward:" + uri;
    return "forward:/index.html";
  }
}
