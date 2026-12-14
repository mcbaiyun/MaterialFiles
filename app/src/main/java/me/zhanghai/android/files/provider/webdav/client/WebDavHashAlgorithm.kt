/*
 * Copyright (c) 2026 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package me.zhanghai.android.files.provider.webdav.client

import me.zhanghai.android.files.fileproperties.checksum.Adler32MessageDigest
import me.zhanghai.android.files.fileproperties.checksum.ChecksumInfo
import java.security.MessageDigest

enum class WebDavHashAlgorithm(val wantDigestName: String, val displayName: String) {
    ADLER32("adler32", "Adler-32"),
    CRC32("crc32", "CRC-32"),
    MD5("md5", "MD5"),
    SHA1("sha-1", "SHA-1"),
    SHA256("sha-256", "SHA-256"),
    SHA512("sha-512", "SHA-512");

    fun createMessageDigest(): MessageDigest =
        if (this == ADLER32) {
            Adler32MessageDigest()
        } else {
            ChecksumInfo.Algorithm.valueOf(name).createMessageDigest()
        }
}

enum class WebDavHashCompareMode {
    HASH_ONLY,
    HASH_AND_SIZE
}
