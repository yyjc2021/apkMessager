package com.facebook.common.miputil;

import com.facebook.jni.HybridData;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import p000X.AbstractC18130li;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47128Mco;

/* loaded from: classes9.dex */
public final class MIPUtils {
    public static final C47128Mco Companion = new C47128Mco();
    public static final String TAG = "MipUtils|ZipRawData";
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("mip_utils_jni");
    }

    private final String getFilename(byte[] bArr, int i) {
        int i2 = 0;
        for (int i3 = i; bArr[i3] != 0; i3++) {
            i2++;
        }
        Charset charset = StandardCharsets.US_ASCII;
        C24750yX.A0D(charset);
        return new String(bArr, i, i2, charset);
    }

    private final int getInteger(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native byte[] getProfileRawData(boolean z, byte b);

    public static final native HybridData initHybrid();

    public final ByteArrayOutputStream compressProfileRawData(boolean z, byte b) {
        return compressProfileRawDataImpl(getProfileRawData(z, b), false);
    }

    public final ByteArrayOutputStream compressProfileRawDataImpl(byte[] bArr, boolean z) throws IOException {
        C24750yX.A0G(bArr, 0);
        int integer = getInteger(bArr, 0);
        int length = 4;
        if (integer <= 4) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
            while (length < integer) {
                try {
                    String filename = getFilename(bArr, length);
                    length += filename.length() + 1;
                    if (z) {
                        zipOutputStream.putNextEntry(new ZipEntry(AbstractC93734aB.A18(filename, AbstractC18130li.A05(filename, '/', filename.length() - 1) + 1)));
                        File fileA0G = AnonymousClass001.A0G(filename);
                        try {
                            FileInputStream fileInputStream = new FileInputStream(fileA0G);
                            try {
                                byte[] bArr2 = new byte[4096];
                                while (true) {
                                    int i = fileInputStream.read(bArr2);
                                    if (i == -1) {
                                        break;
                                    }
                                    zipOutputStream.write(bArr2, 0, i);
                                }
                                fileInputStream.close();
                                fileInputStream.close();
                            } finally {
                            }
                        } catch (IOException e) {
                            C18960nH.A0K(TAG, "IOException thrown while compress archiving `%s'", e, fileA0G);
                            zipOutputStream.close();
                            return null;
                        }
                    } else {
                        zipOutputStream.putNextEntry(new ZipEntry(filename));
                        int integer2 = getInteger(bArr, length);
                        int i2 = length + 4;
                        zipOutputStream.write(bArr, i2, integer2);
                        length = i2 + integer2;
                    }
                    zipOutputStream.closeEntry();
                } finally {
                }
            }
            zipOutputStream.flush();
            C18960nH.A0F(TAG, "Successfully compressed profile raw data into byte output stream");
            zipOutputStream.close();
            return byteArrayOutputStream;
        } catch (IOException e2) {
            C18960nH.A0Q(TAG, e2, "IOException thrown while compresssing profile raw data");
            return null;
        }
    }

    public final boolean compressProfileRawDataToFile(String str, boolean z, byte b) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            try {
                ByteArrayOutputStream byteArrayOutputStreamCompressProfileRawDataImpl = compressProfileRawDataImpl(getProfileRawData(z, b), false);
                if (byteArrayOutputStreamCompressProfileRawDataImpl == null) {
                    fileOutputStream.close();
                    return false;
                }
                byteArrayOutputStreamCompressProfileRawDataImpl.writeTo(fileOutputStream);
                C18960nH.A0O(TAG, "Successfully wrote compressed MIP profile raw data into `%s'", str);
                fileOutputStream.close();
                return true;
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0Q(TAG, e, "IOException thrown while writing byte array into file");
            return false;
        }
    }

    public final native void dumpProfileInfoToFile(String str, boolean z, byte b);

    public final native void resetProfileRawData(byte b);
}
