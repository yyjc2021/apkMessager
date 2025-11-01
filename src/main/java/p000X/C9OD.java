package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OD */
/* loaded from: classes5.dex */
public final class C9OD extends C1H4 {
    public static final long A05 = AbstractC165627oS.A0D();
    public static final long A06 = AbstractC165627oS.A0E();
    public FbUserSession A00;
    public C273418w A01;
    public C1GB A02;
    public C200279dr A03;
    public MigColorScheme A04;

    public C9OD(FbUserSession fbUserSession, C1GB c1gb, C200279dr c200279dr, MigColorScheme migColorScheme) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = migColorScheme;
        this.A02 = c1gb;
        this.A03 = c200279dr;
        this.A01 = AbstractC165607oQ.A0M();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawableA09;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H9 c2h9A2N = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A02);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0L(C61682qx.A00(AbstractC165637oT.A0P(AbstractC165637oT.A0Q(null, C0RG.A00, 0, 2), C0RG.A0N, 0), C0RG.A01, 1, AbstractC165617oR.A04()), AbstractC165607oQ.A0r(0, A05), 0, A06), C0RG.A0Y, C2GD.ABSOLUTE, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C200279dr c200279dr = this.A03;
        EnumC34131dQ enumC34131dQ = c200279dr instanceof C197499Rx ? ((C197499Rx) c200279dr).A00 : c200279dr.A00;
        try {
            C45761zk c45761zkA0D = AbstractC165617oR.A0D(this.A01);
            if (enumC34131dQ == null) {
                enumC34131dQ = EnumC34131dQ.A31;
            }
            drawableA09 = c45761zkA0D.A09(enumC34131dQ);
            C24750yX.A0F(drawableA09);
        } catch (IllegalArgumentException unused) {
            drawableA09 = AbstractC165617oR.A0D(this.A01).A09(EnumC34131dQ.A31);
            C24750yX.A0F(drawableA09);
        }
        C41681s6 c41681s63 = c2h4A0V2.A00;
        AbstractC165607oQ.A1Q(c2h4A0V2, AbstractC165637oT.A0X(drawableA09, c41681s63));
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        boolean z = c200279dr instanceof C197499Rx;
        c2heA05.A2q(z ? ((C197499Rx) c200279dr).A02 : c200279dr.A02);
        c2heA05.A2Q();
        c2heA05.A2X();
        c2heA05.A2T();
        c2heA05.A2g(2);
        MigColorScheme migColorScheme = this.A04;
        c2heA05.A2p(migColorScheme);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
        String str = z ? ((C197499Rx) c200279dr).A01 : c200279dr.A01;
        if (str != null && str.length() != 0) {
            C2HE c2heA052 = C2H9.A05(c41681s63, 0);
            c2heA052.A2q(str);
            c2heA052.A2Q();
            c2heA052.A2W();
            c2heA052.A2T();
            c2heA052.A2g(2);
            c2heA052.A2p(migColorScheme);
            c2h9A2N = c2heA052.A2N();
        }
        return AbstractC165617oR.A0H(AbstractC165607oQ.A0a(c2h9A2N, c41681s62, c2h4A0V2, c29xA01), c41681s6, c2h4A0V);
    }
}
