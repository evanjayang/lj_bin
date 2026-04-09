package com.lj.bin.mapper;

import com.lj.bin.domain.Bin;
import com.lj.bin.domain.Message;

import java.util.List;

public interface BinMapper {

   List<Bin> getAllByBid(int bid) ;

}
