package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BaH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24096BaH extends C1H4 {
    public BTE A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 82246);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        BTE bte = this.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        String str = bte.A03;
        MigColorScheme migColorScheme = this.A01;
        Object obj = bte.A01;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2T(migColorScheme);
        C28261DSh.A03(c93934aXA0X, obj, 0);
        c93934aXA0X.A2X(str);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        DBB dbbA00 = ((C27464CvY) C273418w.A0D(c273418wA01)).A00(c41681s62, migColorScheme);
        String str2 = bte.A02;
        CharSequence charSequence = (CharSequence) bte.A00;
        boolean z = bte.A04;
        C24750yX.A0G(str2, 0);
        DBB.A06(dbbA00, new DRE(0, obj, z), "", str2, z);
        int iA03 = AbstractC22355AkG.A03(charSequence, 0);
        int iA01 = AbstractC22353AkE.A01();
        C24750yX.A0G(migColorScheme, 0);
        DBB.A07(dbbA00, migColorScheme, charSequence, iA03, iA01);
        return AbstractC165617oR.A0H(dbbA00.A0A(), c41681s6, c2h4A0V);
    }
}
