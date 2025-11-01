package p000X;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public final class QYF {
    public InterfaceC55615Rlc A00;

    public static File A00(QYF qyf) {
        File fileAcz = qyf.A00.Acz();
        if (fileAcz.isFile()) {
            fileAcz.delete();
        }
        if (!fileAcz.exists()) {
            fileAcz.mkdirs();
        }
        return fileAcz;
    }

    public static String A01(Ph3 ph3, String str, boolean z) {
        String strA0Z = z ? AbstractC10760Rg.A0Z(".temp", ph3.extension) : ph3.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strA0Z.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sbA0k = AnonymousClass001.A0k();
                for (byte b : bArrDigest) {
                    sbA0k.append(String.format("%02x", Byte.valueOf(b)));
                }
                strReplaceAll = sbA0k.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return AbstractC10760Rg.A0k("lottie_cache_", strReplaceAll, strA0Z);
    }

    public File A02(Ph3 ph3, InputStream inputStream, String str) throws IOException {
        File fileA0F = AnonymousClass001.A0F(A00(this), A01(ph3, str, true));
        try {
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStreamA0b.flush();
                        return fileA0F;
                    }
                    fileOutputStreamA0b.write(bArr, 0, i);
                }
            } finally {
                fileOutputStreamA0b.close();
            }
        } finally {
            inputStream.close();
        }
    }
}
