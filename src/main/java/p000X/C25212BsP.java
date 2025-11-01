package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.BsP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25212BsP extends C1H4 {
    public EB9 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    private final C1GB A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C2JG c2jg) {
        if (!AbstractC165627oS.A1Y(c2jg)) {
            return new C24961BoE(fbUserSession, SY2.A1c, AbstractC165607oQ.A0b(new C22477AmH(14, this, c2jg)), AbstractC480029j.A08(interfaceC881248q, 2132031333));
        }
        C1287364s c1287364sA05 = C1287264r.A05(interfaceC881248q.AgU());
        c1287364sA05.A0D();
        C1287264r c1287264r = c1287364sA05.A01;
        C24750yX.A0C(c1287264r);
        return c1287264r;
    }

    private final C1H4 A06(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q) {
        if (!NPR.A05()) {
            return new C24961BoE(fbUserSession, SY2.AHS, AbstractC165607oQ.A0b(C29976E3r.A01(this, 38)), AbstractC480029j.A08(interfaceC881248q, 2132031333));
        }
        int i = C01892.messenger_icons_share_32;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29976E3r.A01(this, 37));
        C29Y c29y = C29X.A02;
        int i2 = 0;
        return new C25029BpK(c49332FjA0b, C61692qy.A01(null, C0RG.A0N, AbstractC480029j.A08(interfaceC881248q, 2132031333), 0), i, i2, i2, 32, MinidumpReader.MODULE_FULL_SIZE);
    }

    private final AnonymousClass271 A07(InterfaceC881248q interfaceC881248q, boolean z) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        Context context = c41681s6AgU.A0C;
        int color = context.getColor(C01872._name_removed__res_0x7f180034);
        float fA00 = C0CS.A00(context, 2.132345E9f);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC22359AkK.A0n(num)), C0RG.A1G, C29976E3r.A01(this, 34), 2), C0RG.A0u, 0, AbstractC22358AkJ.A07());
        int i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        if (z) {
            i = 32;
        }
        C29X c29xA0Z = AbstractC22362AkN.A0Z(AbstractC22362AkN.A0d(C61692qy.A01(C61692qy.A01(AbstractC165637oT.A0I(c29xA00, i, 0), C0RG.A00, AbstractC26566Cfp.A00(fA00, color), 2), num, "android.widget.Button", 0), interfaceC881248q, 2132024238, 0), AbstractC22353AkE.A0n(0, AbstractC480029j.A03(interfaceC881248q)), 0, AbstractC480029j.A03(interfaceC881248q));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C29X c29xA002 = C61682qx.A00(C61672qw.A00(null, num, z ? 270 : 0, 2), C0RG.A0Y, 0, Double.doubleToRawLongBits(145.0d));
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C2IM c2imA05 = C2IK.A05(c2h4A0V2.A00, 0);
        c2imA05.A2r(2132024238);
        c2imA05.A2q(C01872._name_removed__res_0x7f180025);
        c2imA05.A2t(C01882._name_removed__res_0x7f19004d);
        c2imA05.A2v(Typeface.create("sans-serif-medium", 0));
        AbstractC22358AkJ.A1B(c2imA05.A2N(), c41681s6, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0Z(c41681s6AgU, c2h4A0V, c29xA0Z);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i = 0;
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(132785);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(AbstractC480329m.A00(c479229a));
        C2JG c2jgA00 = C2JB.A00(c479229a, C29567Duk.A00);
        if (this.A02) {
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
            C29Y c29y = C29X.A02;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(C0RG.A00, AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f180369)));
            Integer num = C0RG.A01;
            C29X c29xA0P = AbstractC165637oT.A0P(c29xA0d, num, 0);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V2.A00(A07(c2h4A0V2, true));
            if (!this.A03) {
                c2h4A0V2.A00(A06(fbUserSessionA0M, c2h4A0V2));
            } else if (this.A01) {
                c2h4A0V2.A00(A05(fbUserSessionA0M, c2h4A0V2, c2jgA00));
            }
            AbstractC22354AkF.A1K(c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
            return AbstractC22354AkF.A0Z(new C25152BrJ(fbUserSessionA0M, AbstractC22362AkN.A0Q(null, 8.0d, 0), false), c41681s6, c2h4A0V, c29xA0P, enumC49622Gn);
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(C0RG.A00, AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f180369)));
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        long jA06 = AbstractC165617oR.A06();
        Integer num2 = C0RG.A0G;
        c2h4A0V3.A00(new C25152BrJ(fbUserSessionA0M, C61682qx.A00(null, num2, 0, jA06), false));
        C29X c29xA002 = C61682qx.A00(null, num2, 0, AbstractC480029j.A02(c2h4A0V3));
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        boolean z = this.A03;
        if (z && this.A01) {
            c2h4A0V4.A00(A05(fbUserSessionA0M, c2h4A0V4, c2jgA00));
        }
        if (!z) {
            c2h4A0V4.A00(A06(fbUserSessionA0M, c2h4A0V4));
        }
        C272118f.A01(131140);
        int i2 = C01892.fb_ic_navicon_outline_24;
        int i3 = 24;
        c2h4A0V4.A00(new C25029BpK(AbstractC165607oQ.A0b(C29976E3r.A01(this, 36)), C61682qx.A00(AbstractC22362AkN.A0d(null, c2h4A0V4, 2132031288, 0), C0RG.A0H, 0, AbstractC165627oS.A0G()), i2, i, i3, i, 116));
        AbstractC165627oS.A1H(A07(c2h4A0V4, false), c41681s64, c2h4A0V4, c2h4A0V3, c29xA002);
        return C2H5.A0X(c41681s63, c2h4A0V3, c29xA0d2);
    }
}
