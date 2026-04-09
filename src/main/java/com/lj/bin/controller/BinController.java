package com.lj.bin.controller;

import com.lj.bin.domain.Bin;
import com.lj.bin.service.impl.BinService;
import com.lj.bin.util.JsonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.util.List;

@RestController
@RequestMapping("/bin")
public class BinController {

    @Autowired
    private BinService binService;

    @GetMapping("/detail{bid}")
    public JsonResult<List<Bin>> getallbybid(@PathVariable int bid){

        List<Bin> data= null;
        try {
            data = binService.getAllByBid(bid);
        } catch (FileNotFoundException e) {
            e.getCause();
        }
        return new JsonResult<>(200,data);
    }
}

