package com.lj.bin.service.impl;

import com.lj.bin.domain.Bin;

import com.lj.bin.mapper.BinMapper;
import com.lj.bin.service.IBinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;

@Service
public class BinService implements IBinService {

    @Autowired
    private BinMapper binMapper;

    @Override
    public List<Bin> getAllByBid(int bid) throws FileNotFoundException {
        FileInputStream file = new FileInputStream("data.txt");
        return binMapper.getAllByBid(bid);

    }
}
