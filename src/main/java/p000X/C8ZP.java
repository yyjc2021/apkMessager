package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.orca.R$style.C01942;
import java.util.ArrayList;

/* renamed from: X.8ZP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8ZP extends C1H4 {
    public final C6ZV A00;
    public final FbUserSession A01;
    public final InterfaceC187048r6 A02;
    public final C178098Yy A03;

    public C8ZP(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C178098Yy c178098Yy, C6ZV c6zv) {
        C24750yX.A0G(c178098Yy, 2);
        this.A01 = fbUserSession;
        this.A03 = c178098Yy;
        this.A02 = interfaceC187048r6;
        this.A00 = c6zv;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C5EU c5eu = (C5EU) AbstractC272018e.A05(67704);
        C2VJ c2vj = (C2VJ) C28231Dh.A01(AbstractC480329m.A00(c479229a), 68519);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(new C29X(new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)), new C61682qx(C0RG.A1O, 0, Double.doubleToRawLongBits(20.0d))), new C61682qx(C0RG.A03, 0, Double.doubleToRawLongBits(4.0d))), new C61692qy(C0RG.A1G, new C186668qQ(32, c479229a, this), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C2HE c2heA05 = C2H9.A05(c2h4.A00, C01942._name_removed__res_0x7f1f0219);
        c2heA05.A2t(false);
        C178098Yy c178098Yy = this.A03;
        try {
            ComponentsSystrace.A01("TimestampDividerItemComponent#getTransformation");
            CharSequence transformation = c5eu.getTransformation(C2VJ.A01(c2vj, c178098Yy.A00, true), null);
            ComponentsSystrace.A00();
            c2heA05.A2q(transformation);
            c2heA05.A2p(this.A02.B0P());
            c2heA05.A2n(C29V.A0B);
            c2heA05.A2o(C29T.A04);
            c2heA05.A1s(AnonymousClass277.LEFT, 5.0f);
            c2heA05.A1s(AnonymousClass277.RIGHT, 5.0f);
            c2heA05.A1o(C28u.CENTER);
            c2h4.A00(c2heA05.A2N());
            return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
        } catch (Throwable th) {
            ComponentsSystrace.A00();
            throw th;
        }
    }
}
