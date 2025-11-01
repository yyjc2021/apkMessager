package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bio, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24625Bio extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public ImmutableMap A02;
    public String A03;
    public Function0 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA09;
        COA coa;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273318u.A00(99091);
        C45661za c45661za = (C45661za) C272118f.A01(16709);
        C41681s6 c41681s6 = c479229a.A06;
        String strA01 = AbstractC65092x8.A01(c41681s6.A0C, c45661za);
        C24750yX.A0C(strA01);
        String str = (String) this.A02.get("qr_code_hash");
        if (str == null) {
            str = "";
        }
        if (this.A05) {
            strA09 = AbstractC480029j.A08(c479229a, 2132026322);
            coa = COA.A0J;
        } else {
            strA09 = AbstractC480029j.A09(c479229a, strA01, 2132026319);
            coa = COA.A0y;
        }
        CAZ cazA00 = CAZ.A00(coa, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1c;
        String strA08 = AbstractC480029j.A08(c479229a, 2132026316);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BW5 bw5A00 = BW5.A00(new BT7(new ViewOnClickListenerC27916DEp(c273418wA00, this, str, 4), null, AbstractC480029j.A08(c479229a, 2132026315), null), cazA00, strA09, AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA08), BSR.A00(EnumC34131dQ.A2V, c29v, c29t, AbstractC480029j.A09(c479229a, strA01, 2132026317)), BSR.A00(EnumC34131dQ.A6h, c29v, c29t, AbstractC480029j.A08(c479229a, 2132026318))));
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A01;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0J(AbstractC165637oT.A0Q(null, num, iBHB, 2), 44.0d, 0), num, new HK8(c273418wA00, this, str, 14));
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, bw5A00, null, migColorScheme, false), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0Y);
    }
}
