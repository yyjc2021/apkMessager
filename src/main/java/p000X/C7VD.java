package p000X;

import android.webkit.MimeTypeMap;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLConnection;

/* renamed from: X.7VD */
/* loaded from: classes4.dex */
public abstract class C7VD {
    public static final String A00(String str, String str2, boolean z) throws IOException {
        int iA05;
        if (str != null) {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
            String strGuessContentTypeFromStream = null;
            if (fileExtensionFromUrl != null) {
                if (fileExtensionFromUrl.length() == 0 && (iA05 = AbstractC18130li.A05(str, '.', str.length() - 1)) >= 0) {
                    fileExtensionFromUrl = AbstractC93734aB.A18(str, iA05 + 1);
                }
                strGuessContentTypeFromStream = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
            }
            if (z && strGuessContentTypeFromStream == null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(str);
                    try {
                        strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(new BufferedInputStream(fileInputStream));
                        fileInputStream.close();
                    } finally {
                    }
                } catch (Exception unused) {
                    return str2;
                }
            }
            if (strGuessContentTypeFromStream != null) {
                return strGuessContentTypeFromStream;
            }
        }
        return str2;
    }
}
