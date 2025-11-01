package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.text.FDSText;
import com.facebook.orca.R$color.C01872;
import com.google.common.collect.ImmutableList;
import java.util.Locale;

/* renamed from: X.IPs */
/* loaded from: classes8.dex */
public final class C38551IPs extends C1H4 {
    public static final CallerContext A06 = CallerContext.A0B(C38551IPs.class.toString());
    public FbUserSession A00;
    public C27257CrV A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C53E c53eA06 = C53C.A06(c41681s6A0N);
        AbstractC22354AkF.A1E(c53eA06, this.A04);
        c53eA06.A0a(70.0f);
        c53eA06.A0V(1.0f);
        C53C c53cA0E = AbstractC165617oR.A0E(c53eA06);
        C29Y c29y = C29X.A02;
        long jA0B = AbstractC165627oS.A0B();
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, jA0B), 0, jA0F);
        C28u c28u = C28u.FLEX_START;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0L, num, c28u, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        String str = this.A05;
        Locale locale = Locale.ROOT;
        C24750yX.A0D(locale);
        String upperCase = str.toUpperCase(locale);
        C24750yX.A0C(upperCase);
        EnumC39850Ivv enumC39850Ivv = EnumC39850Ivv.A0J;
        EnumC41571rt enumC41571rt = EnumC41571rt.A07;
        I1H i1h = HTO.A00;
        c2h4A0V.A00(new FDSText(enumC41571rt, (HTO) HTO.A00(i1h, AbstractC22352AkD.A0f(jA0F)).A0O(), enumC39850Ivv, null, null, upperCase));
        ImmutableList immutableList = this.A02;
        if (!immutableList.isEmpty()) {
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                String strA0h = AnonymousClass001.A0h(c4ggA0e);
                C24750yX.A0F(strA0h);
                c2h4A0V2.A00(new FDSText(enumC41571rt, HTO.A00(i1h, AbstractC22352AkD.A0f(jA0F)), EnumC39850Ivv.A06, null, null, strA0h));
            }
            c2h4A0V.A00(C2H5.A03(c41681s6, c2h4A0V2));
        }
        ImmutableList immutableList2 = this.A03;
        if (!immutableList2.isEmpty()) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C37912I0f c37912I0f = new C37912I0f(c41681s62);
            c37912I0f.A0e(AnonymousClass277.VERTICAL, 4.0f);
            C2H4 c2h4A0P = AbstractC22360AkL.A0P(c37912I0f.A0T(A06), c41681s62, c2h4A0V);
            C4GG c4ggA0e2 = C18N.A0e(immutableList2);
            while (c4ggA0e2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(c4ggA0e2);
                C24750yX.A0F(strA0h2);
                c2h4A0P.A00(new FDSText(enumC41571rt, HTO.A00(i1h, AbstractC22352AkD.A0f(jA0F)), EnumC39850Ivv.A06, null, null, strA0h2));
            }
            c2h4A0V.A00(C2H5.A03(c41681s62, c2h4A0P));
        }
        C26T c26tA0J = C2H5.A0J(c41681s6A0N, c2h4A0V, c29xA01, c28u, null);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA0L2 = AbstractC22362AkN.A0L(AbstractC22362AkN.A0P(C61692qy.A01(null, num2, c2gd, 1), 2.0d, 0), 10.0d, 0);
        Integer num3 = C0RG.A0N;
        AnonymousClass271 anonymousClass271A0J = AbstractC165617oR.A0J(c26tA0J, c41681s6A0N, AbstractC22360AkL.A0O(c53cA0E, c41681s6A0N), AbstractC165627oS.A0Y(AbstractC165637oT.A0Q(C61672qw.A00(c29xA0L2, num3, 85.0f, 0), num, AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f18000c), 2), num, new C29976E3r(this, 39)));
        return C2H5.A0Y(c41681s6A0N, AbstractC22360AkL.A0O(anonymousClass271A0J, c41681s6A0N), AbstractC165637oT.A0O(C61692qy.A01(null, num2, c2gd, 1), num3, 50.0d, 1));
    }
}
