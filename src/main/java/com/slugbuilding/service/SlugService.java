package com.slugbuilding.service;

import org.springframework.web.multipart.MultipartFile;

public interface SlugService {

    /**
     * Build slugs for the given wave file and persist them.
     *
     * @param waveFile wave file upload (content similar to Wave_File.r)
     * @return number of slugs created
     */
    int buildSlugs(MultipartFile waveFile);
}

