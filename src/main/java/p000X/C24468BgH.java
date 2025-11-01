package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BgH */
/* loaded from: classes6.dex */
public final class C24468BgH extends C1H4 {
    public MigColorScheme A00;
    public String A01;
    public Function0 A02;
    public Function1 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A00;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        String strA08 = AbstractC480029j.A08(c479229a, 2132018290);
        String str = this.A01;
        DBB.A06(dbbA00, DRS.A00(this, 21), (str == null || str.length() == 0) ? AbstractC480029j.A08(c479229a, 2132018288) : AbstractC480029j.A09(c479229a, str, 2132018289), strA08, this.A04);
        C29Y c29y = C29X.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC22362AkN.A0f(null, num, iBHB), num, 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C25126Bqt(null, this.A00, EnumC93924aW.A02, EnumC34121dP.A02, C28261DSh.A00(this, 34), null, AbstractC480029j.A08(c2h4A0V, 2132034300), null, 0, true, true, false, true));
        return DBB.A00(c41681s6, c2h4A0V, c29xA0Q, dbbA00);
    }
}
