package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* renamed from: X.7vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169427vv extends C1H4 {
    public final InterfaceC22181AhA A00;
    public final InterfaceC22136AgM A01;
    public final InterfaceC22137AgN A02;
    public final InterfaceC21908AcS A03;
    public final boolean A04;
    public final boolean A05;
    public final FbUserSession A06;
    public final C1GB A07;
    public final boolean A08;

    public C169427vv(FbUserSession fbUserSession, C1GB c1gb, InterfaceC22181AhA interfaceC22181AhA, InterfaceC22136AgM interfaceC22136AgM, InterfaceC22137AgN interfaceC22137AgN, InterfaceC21908AcS interfaceC21908AcS, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(fbUserSession, 1);
        this.A06 = fbUserSession;
        this.A07 = c1gb;
        this.A03 = interfaceC21908AcS;
        this.A00 = interfaceC22181AhA;
        this.A01 = interfaceC22136AgM;
        this.A02 = interfaceC22137AgN;
        this.A05 = z;
        this.A04 = z2;
        this.A08 = z3;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0g;
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, new C186698qT(10, c479229a, this), new Object[0]);
        C41681s6 c41681s6 = c479229a.A06;
        C2GO c2goA00 = C2GL.A00(c41681s6);
        if (this.A08) {
            C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
            c2h4.A00(this.A07);
            c1gbA0g = C2H5.A0g(c41681s6, c2h4, null, null, null, null, null, null, false);
        } else {
            c1gbA0g = this.A07;
        }
        c2goA00.A2P(c1gbA0g);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A04, new C186668qQ(49, objA00, this), 2));
        boolean z = this.A05;
        C186678qR c186678qR = new C186678qR(0, objA00, this);
        Integer num = C0RG.A02;
        if (!z) {
            c186678qR = null;
        }
        C29X c29x2 = new C29X(c29x, new C61692qy(num, c186678qR, 2));
        Context contextA00 = AbstractC480329m.A00(c479229a);
        C186678qR c186678qR2 = new C186678qR(1, c479229a, this);
        if (AbstractC879047q.A01(contextA00, true)) {
            c29x2 = c29x2.A00(new C29X(null, new C61692qy(C0RG.A1G, c186678qR2, 2)));
        }
        AbstractC49322Fi.A00(c2goA00, c29x2);
        return c2goA00.A2N();
    }
}
