package p000X;

import android.net.Uri;
import android.util.Base64;
import java.io.ByteArrayInputStream;

/* renamed from: X.7Id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154167Id extends AbstractC64512w6 {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0053  */
    @Override // p000X.AbstractC64512w6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2CF A00(C2CD c2cd) {
        byte[] bytes;
        String string = c2cd.A05.toString();
        C18N.A1T(string.substring(0, 5).equals("data:"));
        int iIndexOf = string.indexOf(44);
        String strSubstring = string.substring(iIndexOf + 1, string.length());
        String strSubstring2 = string.substring(0, iIndexOf);
        if (strSubstring2.contains(";")) {
            if (strSubstring2.split(";")[r1.length - 1].equals("base64")) {
                bytes = Base64.decode(strSubstring, 0);
            } else {
                String strDecode = Uri.decode(strSubstring);
                C0CO.A02(strDecode);
                bytes = strDecode.getBytes();
            }
        }
        return A01(new ByteArrayInputStream(bytes), bytes.length);
    }

    @Override // p000X.AbstractC64512w6
    public String A02() {
        return "DataFetchProducer";
    }
}
