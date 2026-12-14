/*
 * Copyright (c) 2026 Hai Zhang <dreaming.in.code.zh@gmail.com>
 * All Rights Reserved.
 */

package me.zhanghai.android.files.fileproperties.checksum

import java.security.MessageDigest
import java.util.zip.Adler32

class Adler32MessageDigest : MessageDigest("Adler32") {
    private val adler32 = Adler32()

    override fun engineUpdate(input: Byte) {
        adler32.update(input.toInt())
    }

    override fun engineUpdate(input: ByteArray, offset: Int, length: Int) {
        adler32.update(input, offset, length)
    }

    override fun engineDigest(): ByteArray {
        val value = adler32.value
        adler32.reset()
        return ByteArray(4).apply {
            this[0] = (value ushr 24).toByte()
            this[1] = (value ushr 16).toByte()
            this[2] = (value ushr 8).toByte()
            this[3] = value.toByte()
        }
    }

    override fun engineReset() {
        adler32.reset()
    }
}
