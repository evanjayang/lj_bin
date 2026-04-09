package com.lj.bin.service;

import com.lj.bin.domain.Bin;


import java.io.FileNotFoundException;
import java.util.List;

public interface IBinService {

    List<Bin> getAllByBid(int bid)throws FileNotFoundException;
}
