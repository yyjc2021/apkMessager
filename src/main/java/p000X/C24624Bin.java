package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bin, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24624Bin extends C1H4 {
    public FbUserSession A00;
    public BTN A01;
    public EAE A02;
    public CLL A03;
    public MigColorScheme A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(82572);
        Object objA01 = C272118f.A01(82999);
        C22487AmR c22487AmR = new C22487AmR(this.A02, (ImmutableList) this.A01.A00, null, "");
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        c22487AmR.A02.size();
        Integer num = C0RG.A01;
        ImmutableList immutableListA00 = C22651ApD.A00(fbUserSession, c22487AmR, migColorScheme, num, null);
        int size = immutableListA00.size();
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(192.0d);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, jDoubleToRawLongBits), C0RG.A0u, 0, jDoubleToRawLongBits);
        long jA0B = AbstractC165627oS.A0B();
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22360AkL.A0V(AbstractC165637oT.A0K(c29xA00, AbstractC22353AkE.A0l(0, jA0B), 0, jA06), C22597AoG.A00(this, 32)), num, C22597AoG.A00(this, 33));
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, AbstractC22352AkD.A0f(jA0B), AbstractC22352AkD.A0f(jA06), AbstractC22352AkD.A0f(jA06));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(immutableListA00), C29895E0o.A00, new E46(size, 1, this, objA01));
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0Y, null, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
