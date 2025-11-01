package p000X;

import android.net.Uri;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class PM8 extends AbstractC54000QlN {
    public final long A00;
    public final Uri A01;
    public final C53607QRo A02;
    public final PME A03;
    public final RDP A04;
    public final String A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PM8(C132756Mc c132756Mc, PME pme, String str, String str2, String str3, List list, List list2, List list3, List list4, long j, long j2) {
        RDP rdp;
        super(c132756Mc, pme, list, list2, list3, list4, j);
        String strA0u = str;
        this.A01 = Uri.parse(((C52825Pu4) C18N.A0p(list)).A03);
        long j3 = pme.A00;
        C53607QRo c53607QRo = j3 <= 0 ? null : new C53607QRo(null, pme.A01, j3);
        this.A02 = c53607QRo;
        if (str == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(c132756Mc.A0Z);
            sbA0k.append(".");
            sbA0k.append(c132756Mc.A0Y);
            sbA0k.append(".");
            strA0u = AbstractC50863Ofy.A0u(sbA0k, j);
        }
        this.A05 = strA0u;
        this.A07 = str2;
        this.A06 = str3;
        this.A00 = j2;
        if (c53607QRo != null) {
            rdp = null;
        } else {
            C53607QRo c53607QRo2 = new C53607QRo(null, 0L, -1L);
            rdp = new RDP();
            rdp.A00 = c53607QRo2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A04 = rdp;
        this.A03 = pme;
    }
}
