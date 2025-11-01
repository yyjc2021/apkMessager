package p000X;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import v2signature.V2SignatureNotFoundException;
import v2signature.V2SignatureUtils;
import v2signature.V2TargetIDNotFoundException;
import v2signature.ZipFormatException;
import v2signature.ZipSection;

/* renamed from: X.7Zg, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7Zg {
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0045, code lost:
    
        if (r2 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str) throws Throwable {
        String str2;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
                    try {
                        ZipSection zipSectionA03 = V2SignatureUtils.A03(randomAccessFile2, V2SignatureUtils.A01(randomAccessFile2));
                        C24750yX.A0F(zipSectionA03);
                        String strA01 = A01(zipSectionA03);
                        randomAccessFile2.close();
                        return strA01;
                    } catch (C5K4 unused) {
                        randomAccessFile = randomAccessFile2;
                        str2 = "V2_UNTAGGED";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str2;
                    } catch (UnsupportedEncodingException unused2) {
                        randomAccessFile = randomAccessFile2;
                        str2 = "V2_ENCODE_ERROR";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str2;
                    } catch (IOException e) {
                        e = e;
                        randomAccessFile = randomAccessFile2;
                        str2 = e instanceof FileNotFoundException ? "V2_NO_FILE" : "V2_IO_FAILED";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str2;
                    } catch (V2SignatureNotFoundException unused3) {
                        randomAccessFile = randomAccessFile2;
                        str2 = "V2_SIGN_NOT_FOUND";
                    } catch (ZipFormatException unused4) {
                        randomAccessFile = randomAccessFile2;
                        str2 = "V2_MALFORM_ZIP_FORMAT";
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return str2;
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused5) {
                            }
                        }
                        throw th;
                    }
                } catch (C5K4 unused6) {
                } catch (UnsupportedEncodingException unused7) {
                } catch (IOException e2) {
                    e = e2;
                } catch (V2SignatureNotFoundException unused8) {
                } catch (ZipFormatException unused9) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused10) {
        }
    }

    public static final String A01(ZipSection zipSection) throws ZipFormatException, C5K4 {
        try {
            byte[] bArrA06 = V2SignatureUtils.A06(zipSection, -12887656);
            C24750yX.A0F(bArrA06);
            Charset charsetForName = Charset.forName("UTF-8");
            C24750yX.A0C(charsetForName);
            return new String(bArrA06, charsetForName);
        } catch (V2TargetIDNotFoundException unused) {
            throw new C5K4("TAG ID -12887656not found");
        }
    }
}
