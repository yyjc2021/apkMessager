package p000X;

import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: X.0TG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0TG implements C0TF {
    public String A00;
    public HashMap A01;

    public static boolean A00(String str, String str2) {
        HashMap map = FileProvider.A05;
        int length = str.length();
        if (length > 0) {
            int i = length - 1;
            if (str.charAt(i) == '/') {
                str = AnonymousClass001.A0d(str, i);
            }
        }
        int length2 = str2.length();
        if (length2 > 0) {
            int i2 = length2 - 1;
            if (str2.charAt(i2) == '/') {
                str2 = AnonymousClass001.A0d(str2, i2);
            }
        }
        return str.equals(str2) || str.startsWith(AbstractC10760Rg.A0M(str2, '/'));
    }

    @Override // p000X.C0TF
    public File Aok(Uri uri) throws IOException {
        String encodedPath = uri.getEncodedPath();
        int iIndexOf = encodedPath.indexOf(47, 1);
        String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
        String strDecode2 = Uri.decode(AnonymousClass001.A0W(iIndexOf, encodedPath));
        File file = (File) this.A01.get(strDecode);
        if (file == null) {
            throw AnonymousClass002.A05(uri, "Unable to find configured root for ", AnonymousClass001.A0k());
        }
        File fileA0F = AnonymousClass001.A0F(file, strDecode2);
        try {
            File canonicalFile = fileA0F.getCanonicalFile();
            if (A00(canonicalFile.getPath(), file.getPath())) {
                return canonicalFile;
            }
            throw AnonymousClass001.A0V("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            throw AnonymousClass002.A05(fileA0F, "Failed to resolve canonical path for ", AnonymousClass001.A0k());
        }
    }
}
