package p000X;

import android.net.Uri;
import com.facebook.tigon.tigonhuc.HucClient;

/* loaded from: classes8.dex */
public final class JSD {
    public final Uri A00;
    public final String A01;
    public final String A02;

    public JSD(C0C9 c0c9, C39274Il3 c39274Il3, Integer num) {
        AbstractC93764aE.A0j(1, c39274Il3, num, c0c9);
        String strName = c39274Il3.A08.name();
        int iIntValue = num.intValue();
        String strA0b = AbstractC10760Rg.A0b(strName, iIntValue != 0 ? AbstractC22351AkC.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS) : "IMAGE", '-');
        this.A02 = strA0b;
        this.A01 = C18O.A0j("_", AbstractC165617oR.A0y(strA0b, c39274Il3.A0C), null);
        Uri uri = iIntValue != 0 ? c39274Il3.A05 : c39274Il3.A03;
        String strA03 = c0c9.A03(c39274Il3.A09, uri.toString(), AbstractC93754aD.A0s(c39274Il3.A02));
        if (strA03 != null) {
            try {
                Uri uriA04 = C0C4.A04(strA03);
                if (uriA04 != null) {
                    uri = uriA04;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        this.A00 = uri;
    }
}
