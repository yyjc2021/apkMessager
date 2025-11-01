package com.facebook.cameracore.ardelivery.compression.zip;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import p000X.AbstractC38241l7;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C38161kz;
import p000X.MOU;
import p000X.NMW;

/* loaded from: classes9.dex */
public final class ZipDecompressor {
    public static final NMW Companion = new NMW();
    public static final int UNZIP_BUFFER_SIZE = 4096;

    public static final void createDirIfNotExist(String str, String str2) {
        NMW.A02(str, str2);
    }

    public static final int unZipToFolderBuffered(InputStream inputStream, String str) {
        return NMW.A00(inputStream, str);
    }

    public MOU decompress(String str, String str2) throws IOException {
        MOU mou;
        C24750yX.A0I(str, str2);
        try {
            FileInputStream fileInputStreamA00 = AbstractC38241l7.A00(new C38161kz(str));
            try {
                if (NMW.A00(fileInputStreamA00, str2) > 0) {
                    File fileA0G = AnonymousClass001.A0G(str2);
                    mou = new MOU();
                    mou.A00 = fileA0G;
                } else {
                    mou = new MOU();
                }
                fileInputStreamA00.close();
                return mou;
            } finally {
            }
        } catch (IOException | IllegalArgumentException e) {
            e.getMessage();
            return new MOU();
        }
    }
}
