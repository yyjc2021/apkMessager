package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bnm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24933Bnm extends C1H4 {
    public static final int A03;
    public static final int A04;
    public static final int A05 = AbstractC22353AkE.A00();
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;

    static {
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        A03 = enumC45451zD.A00();
        A04 = enumC45451zD.A00();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0F = AbstractC22362AkN.A0F(C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, Double.doubleToRawLongBits(30.0d)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A01;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2a();
        c2heA05.A2U();
        c2heA05.A2S();
        long jA05 = AbstractC22352AkD.A05(A04);
        Integer num = C0RG.A0G;
        AbstractC49322Fi.A00(c2heA05, C61682qx.A00(null, num, zA1b ? 1 : 0, jA05));
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V, 2132033658);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s62, c2h4A0V, migColorScheme, c2heA05, zA1b ? 1 : 0);
        c2heA0Y.A2Z();
        c2heA0Y.A2V();
        c2heA0Y.A2S();
        c2heA0Y.A1o(C28u.STRETCH);
        AbstractC49322Fi.A00(c2heA0Y, AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(num, zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, AbstractC22352AkD.A05(A03)));
        AbstractC165607oQ.A1S(c2heA0Y, c2h4A0V, 2132033657);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0Y);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A2P(2132033653);
        AbstractC49322Fi.A00(c24067BZoA05, AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(num, zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, AbstractC22352AkD.A05(A05)));
        return AbstractC165607oQ.A0Y(C24067BZo.A06(DFG.A00(this, 3), c24067BZoA05), c41681s6, c2h4A0V, c29xA0F);
    }
}
