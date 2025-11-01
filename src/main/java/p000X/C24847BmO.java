package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.BmO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24847BmO extends C1H4 {
    public View A00;
    public Fragment A01;
    public D90 A02;
    public C41792Jnf A03;
    public EnumC25882CIc A04;
    public ThreadKey A05;
    public C41998JtT A06;
    public C146426sY A07;
    public InterfaceC22548AnS A08;
    public C4H5 A09;
    public InterfaceC30135E9v A0A;
    public String A0B;
    public List A0C;
    public boolean A0D;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = this.A0C;
        if (list.isEmpty()) {
            return null;
        }
        C2J4.A00(c479229a, C29573Duq.A00, new Object[0]);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSessionA0G), 36317483246301775L);
        C29Y c29y = C29X.A02;
        C29X c29xA0e = AbstractC22362AkN.A0e(null, c479229a, C01882._name_removed__res_0x7f19004c, 0);
        Boolean boolValueOf = Boolean.valueOf(this.A0D);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            AnonymousClass655.A03(anonymousClass655A0Y, obj, C29939E2g.A00, C29940E2h.A00, null, new E4B(this, fbUserSessionA0G, obj, i, 1, zA1X));
            i = i2;
        }
        return new C120995n2(c4fk, null, null, null, null, c29xA0e, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, boolValueOf, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
