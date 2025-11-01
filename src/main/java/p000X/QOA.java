package p000X;

import android.util.Base64;
import java.util.List;

/* loaded from: classes10.dex */
public final class QOA {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List A04;

    public QOA(String str, String str2, String str3, List list) {
        C06D.A02(str);
        this.A01 = str;
        C06D.A02(str2);
        this.A02 = str2;
        this.A03 = str3;
        C06D.A02(list);
        this.A04 = list;
        this.A00 = AbstractC10760Rg.A12(str, "-", str2, "-", str3);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC10760Rg.A15("FontRequest {mProviderAuthority: ", this.A01, ", mProviderPackage: ", this.A02, ", mQuery: ", this.A03, ", mCertificates:"));
        int i = 0;
        while (true) {
            List list = this.A04;
            if (i >= list.size()) {
                sbA0k.append("}");
                AbstractC93764aE.A18("mCertificatesArray: ", sbA0k, 0);
                return sbA0k.toString();
            }
            sbA0k.append(" [");
            List list2 = (List) list.get(i);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                sbA0k.append(" \"");
                sbA0k.append(Base64.encodeToString(AbstractC50863Ofy.A1X(list2, i2), 0));
                sbA0k.append("\"");
            }
            sbA0k.append(" ]");
            i++;
        }
    }
}
