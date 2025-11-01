package p000X;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bp7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25016Bp7 extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public BTH A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function0 A05;

    private final SpannableString A05(InterfaceC881248q interfaceC881248q, String str, String str2) {
        C0DK c0dkA0D = AbstractC22361AkM.A0D(interfaceC881248q.AgU().A0C, str);
        if (str2 != null) {
            EFW efwA0p = AbstractC165627oS.A0p();
            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(AbstractC480329m.A00(interfaceC881248q), this.A00, this.A03, efwA0p);
            c0dkA0D.A03(" ");
            AbstractC165617oR.A15(c0dkA0D, str2, abstractC30254EFdA0h, 33);
        }
        return c0dkA0D.A00();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA03;
        C24750yX.A0G(c479229a, 0);
        BTH bth = this.A02;
        BT1 bt1 = (BT1) bth.A00;
        C51332Ox c51332Ox = (C51332Ox) C2J4.A00(c479229a, C22592AoB.A00(this, 9), new Object[]{bt1 != null ? bt1.A00 : null, bt1 != null ? bt1.A01 : null});
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(30.0d);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC22362AkN.A1O(c41681s62, c2h4A0V, c29xA00);
        C2HE c2heA0e = AbstractC22353AkE.A0e(c51332Ox != null ? AbstractC22354AkF.A0Y(new C53312Zh(this.A01, AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.ImageView", 0), num, 0.0f, 1), new C53292Zf(0.0f, 0.0f, 17.42f, 0.0f, 0.0f, 0, 90, 0, 0, 58), EnumC53302Zg.ROUND_RECT, EnumC53302Zg.CIRCULAR, this.A03, c51332Ox, null, null, null), c41681s62, AbstractC165627oS.A0V(c41681s62)) : null, c41681s62, c2h4A0V, 0);
        c2heA0e.A2q(this.A02.A04);
        c2heA0e.A2D(true);
        c2heA0e.A2Y();
        c2heA0e.A2U();
        c2heA0e.A2p(this.A03);
        c2heA0e.A2Q();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        Integer num2 = C0RG.A01;
        c2heA0e.A1z(anonymousClass277, C8t6.A01(num2));
        Integer num3 = C0RG.A00;
        c2heA0e.A1L(C8t6.A01(num3));
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        if (bth.A02 != null) {
            C2HE c2heA05 = C2H9.A05(c41681s62, 0);
            BTH bth2 = this.A02;
            AbstractC22358AkJ.A1P(c2heA05, A05(c2h4A0V, bth2.A02, bth2.A03));
            c2heA05.A2p(this.A03);
            c2heA05.A2Q();
            c2heA05.A1z(anonymousClass277, C8t6.A01(num2));
            c2heA05.A1L(C8t6.A01(num3));
            AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        }
        List list = (List) this.A02.A01;
        if (list == null || list.isEmpty()) {
            c26tA03 = C2H5.A03(c41681s62, AbstractC165627oS.A0V(c41681s62));
        } else {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            long jA0E = AbstractC165627oS.A0E();
            long jA02 = C8t6.A02(num3);
            C29X c29xA0X = AbstractC22362AkN.A0X(null, AbstractC22353AkE.A0n(0, jA02), 0, jA0E);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                BTM btm = (BTM) obj;
                C29X c29xA0J = AbstractC22362AkN.A0J(null, i == 0 ? 0.0d : C8t6.A00(C0RG.A0N), 0);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                EnumC34131dQ enumC34131dQ = (EnumC34131dQ) btm.A00;
                MigColorScheme migColorScheme = this.A03;
                Drawable drawableA0A = c45761zkA0O.A0A(enumC34131dQ, migColorScheme.B2r());
                long jA022 = C8t6.A02(num2);
                Integer num4 = C0RG.A09;
                C29X c29xA002 = C61682qx.A00(null, num4, 0, jA022);
                C41681s6 c41681s64 = c2h4A0V3.A00;
                AbstractC22363AkO.A0w(drawableA0A, c41681s64, c2h4A0V3, c29xA002, 0);
                C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(num4, 0, jA02), 0, jA0E);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
                C41681s6 c41681s65 = c2h4A0V4.A00;
                C2HE c2heA052 = C2H9.A05(c41681s65, 0);
                c2heA052.A2q(btm.A03);
                c2heA052.A2b();
                c2heA052.A2U();
                AbstractC22358AkJ.A1H(c2h4A0V4, migColorScheme, c2heA052);
                C2HE c2heA053 = C2H9.A05(c41681s65, 0);
                AbstractC22358AkJ.A1P(c2heA053, A05(c2h4A0V4, btm.A01, btm.A02));
                c2heA053.A2p(migColorScheme);
                AbstractC22361AkM.A1E(c41681s64, c2h4A0V4, c2h4A0V3, c29xA0M, c2heA053);
                AbstractC22353AkE.A1J(c41681s63, c2h4A0V3, c2h4A0V2, c29xA0J);
                i = i2;
            }
            c26tA03 = C2H5.A0F(c41681s62, c2h4A0V2, c29xA0X);
        }
        c2h4A0V.A00(c26tA03);
        long jA0E2 = AbstractC165627oS.A0E();
        Integer num5 = C0RG.A0A;
        C29X c29xA003 = C61682qx.A00(null, num5, 0, jA0E2);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s66 = c2h4A0V5.A00;
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s66);
        MigColorScheme migColorScheme2 = this.A03;
        c24067BZoA05.A2R(migColorScheme2);
        c24067BZoA05.A2P(2132021708);
        long jA023 = C8t6.A02(num);
        long jA024 = C8t6.A02(num3);
        Integer num6 = C0RG.A0G;
        AbstractC49322Fi.A00(c24067BZoA05, C61682qx.A00(C61682qx.A00(null, num6, 0, jA024), num5, 0, jA023));
        c2h4A0V5.A00(C24067BZo.A06(DFG.A00(this, 58), c24067BZoA05));
        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s66);
        c22934Au6A05.A2R(migColorScheme2);
        c22934Au6A05.A2P(2132021709);
        AbstractC49322Fi.A00(c22934Au6A05, AbstractC22362AkN.A0Z(null, AbstractC165607oQ.A0s(num6, 0, jA024), 0, jA023));
        AbstractC165627oS.A1I(C22934Au6.A06(c22934Au6A05, this, 59), c41681s62, c2h4A0V5, c2h4A0V, c29xA003);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
