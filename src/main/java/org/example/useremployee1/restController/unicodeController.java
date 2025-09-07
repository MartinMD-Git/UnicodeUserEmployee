package org.example.useremployee1.restController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class unicodeController {

    @GetMapping("/unicode/{i}")

    public String unicodeToChar(@PathVariable int i) {

        char c = (char)i;

        return "unicode=" + i + " char=" + c;
    }
    @GetMapping("/unicode/tochar/{ii}")
    public String charToUnicode(@PathVariable String ii) {

        char c = ii.charAt(0);

        int unicode = (int)c;

        return "char=" + ii + " unicode=" + unicode;
    }





}
