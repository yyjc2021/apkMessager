package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bb9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24150Bb9 extends C1H4 {
    public long A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29524Du1.A00);
        Float fA0o = AbstractC22355AkG.A0o();
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, fA0o);
        C2JI.A00(c479229a, C22472AmC.A09(c45441zCA01, this, c1075453gA00, 34), AbstractC22352AkD.A1a());
        C41681s6 c41681s6 = c479229a.A06;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
        c22594AoDA05.A2V(C01882._name_removed__res_0x7f19001f);
        MigColorScheme migColorScheme = this.A01;
        c22594AoDA05.A2S(migColorScheme.AwF());
        c22594AoDA05.A2P();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22357AkI.A0c());
        int iAwF = migColorScheme.AwF();
        Integer num = C0RG.A00;
        C29X c29xA0e = AbstractC22362AkN.A0e(AbstractC22361AkM.A0N(AbstractC22362AkN.A0f(c29xA0d, num, iAwF), c479229a, num, C01882._name_removed__res_0x7f190029, 0), c479229a, C01882._name_removed__res_0x7f19005b, 0);
        C03R c03rA17 = C18N.A17(fA0o, Float.valueOf(50.0f));
        C29523Du0 c29523Du0 = C29523Du0.A00;
        C29X c29xA00 = c29xA0e.A00(AbstractC165607oQ.A0d(null, new C3RC(C0RG.A01, AbstractC49422Fs.A00(new DVK(c03rA17, 0), new Object[]{c03rA17}, c29523Du0))));
        return C22594AoD.A06(c22594AoDA05, C2H5.A0q(c41681s6, AbstractC165607oQ.A0d(c29xA00 != c29y ? c29xA00 : null, new C120675mV(c45441zCA01, C0RG.A1G))));
    }
}
