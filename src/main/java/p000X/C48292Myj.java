package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Myj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48292Myj {
    public Set A00;

    public static final String A00(String... strArr) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('[');
        int length = strArr.length - 1;
        if (length >= 0) {
            int i = 0;
            while (true) {
                sbA0k.append('\"');
                sbA0k.append(strArr[i]);
                sbA0k.append('\"');
                if (i != length) {
                    sbA0k.append(',');
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        String strA0p = C18P.A0p(sbA0k);
        C24750yX.A0C(strA0p);
        return strA0p;
    }

    public final ArrayList A01() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA00 = A00("download_uri", "hash", "name");
        String[] strArrA1b = AbstractC44811L6q.A1b(this.A00, 0);
        arrayListA0t.add(new BasicNameValuePair("hashes", A00((String[]) Arrays.copyOf(strArrA1b, strArrA1b.length))));
        arrayListA0t.add(new BasicNameValuePair("fields", strA00));
        return arrayListA0t;
    }
}
