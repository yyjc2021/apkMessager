package p000X;

import android.graphics.drawable.RippleDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195899Lk extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public C29X A03;
    public MigColorScheme A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        int iA00 = C0CS.A00(AbstractC480329m.A00(c479229a), 22.0f);
        C29Y c29y = C29X.A02;
        float f = iA00;
        MigColorScheme migColorScheme = this.A04;
        int i = this.A00;
        boolean z = this.A05;
        RippleDrawable rippleDrawableA03 = !z ? AbstractC50172Iv.A03(f, i, migColorScheme.AbE()) : null;
        C2H9 c2h9A2N = null;
        C29X c29xA00 = C61692qy.A01(AbstractC165637oT.A0U(C61692qy.A01(C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, rippleDrawableA03, 2)), C0RG.A0C, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19005b)), C0RG.A1G, new C22611AoV(this, 32), 2), AbstractC480029j.A08(c479229a, 2132032847), 0), C0RG.A01, "android.widget.Button", 0).A00(this.A03);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!z) {
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            c2heA0p.A2h(2132032847);
            c2heA0p.A2d();
            c2heA0p.A2n(EnumC44601xd.A04);
            c2heA0p.A2p(migColorScheme);
            c2heA0p.A2Q();
            c2heA0p.A0G();
            c2heA0p.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f19000e);
            c2heA0p.A21(AnonymousClass277.END, C01882._name_removed__res_0x7f190004);
            c2h9A2N = c2heA0p.A2N();
        }
        c2h4A0V.A00(c2h9A2N);
        C2GG c2ggA05 = C2GF.A05(c2h4A0V.A00);
        c2ggA05.A2T(c45761zkA0O.A0A(EnumC34131dQ.A6g, 0));
        c2ggA05.A2P(migColorScheme.CsG(EnumC44601xd.A04));
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        int i2 = C01882._name_removed__res_0x7f190004;
        if (z) {
            i2 = 2132344837;
        }
        c2ggA05.A21(anonymousClass277, i2);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
