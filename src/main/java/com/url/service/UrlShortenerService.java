package com.url.service;

import com.url.util.Base62Util;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UrlShortenerService {
    private final Map<String, String> shortToLong = new HashMap<>();
    private final Map<String, String> longToShort = new HashMap<>();

    private final AtomicLong counter = new AtomicLong(1);

    public String shorten(String longUrl){

        if(longToShort.containsKey(longUrl)){
            return longToShort.get(longUrl);
        }

        long id = counter.getAndIncrement();
        String shortCode = Base62Util.encode(id);

        shortToLong.put(shortCode, longUrl);
        longToShort.put(longUrl, shortCode);

        return shortCode;
    }

    public String getlongUrl(String shortCode){
        return shortToLong.get(shortCode);
    }
}
