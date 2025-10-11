package com.walter.springboot.webapp.springboot_web.controllers;

import com.walter.springboot.webapp.springboot_web.models.dto.ParamDto;
import com.walter.springboot.webapp.springboot_web.models.dto.ParamMixDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/param")
public class RequestParamsController {

    @GetMapping("/foo")
    public ParamDto foo(@RequestParam(defaultValue = "escribe algo") String message) {
        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }

    @GetMapping("/bar")
    public ParamMixDto bar(@RequestParam String message, @RequestParam(required = false) String code) {
        Integer codex = null;
        try {
            codex = Integer.parseInt(code);
        } catch (NumberFormatException e) {
            codex = 0;
        }

        ParamMixDto paramMix = new ParamMixDto();
        paramMix.setMessage(message);
        paramMix.setCode(codex);
        return paramMix;
    }


    @GetMapping("/request")
    public ParamMixDto request(HttpServletRequest request){
        Integer code = 10;
        try {
            code = Integer.parseInt(request.getParameter("code"));
        } catch(NumberFormatException e) {
            code = 0;
        }

        ParamMixDto params =new ParamMixDto();
        params.setCode(code);
        params.setMessage(request.getParameter("message"));

        return params;
    }
}