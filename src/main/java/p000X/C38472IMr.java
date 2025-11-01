package p000X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IMr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38472IMr extends C1H4 {
    public Fragment A00;
    public JGO A01;
    public AnonymousClass473 A02;
    public Function1 A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43617KiN.A00);
        C2JI.A00(c479229a, C43752Kka.A00(c2jgA00, this, 17), new Object[]{c2jgA00.A00()});
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA0d, num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA0D = AbstractC165627oS.A0D();
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0r(0, jA0D), 0, jA06);
        Integer num2 = C0RG.A03;
        C29X c29xA00 = C61682qx.A00(c29xA0W, num2, 0, jA06);
        Integer num3 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA00, num3, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        AnonymousClass473 anonymousClass473 = this.A02;
        C24750yX.A0G(anonymousClass473, 0);
        C1BN.A0A();
        String strA09 = AbstractC480029j.A09(c2h4A0V2, Integer.valueOf(C18N.A08(C1CO.A08(), 36605546703101641L)), 2132025590);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
        long jA0H = AbstractC165627oS.A0H();
        C39688ItG c39688ItGA00 = C39688ItG.A00(jA0H);
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        long jA0B = AbstractC165627oS.A0B();
        c2h4A0V2.A00(new IQY(null, C61682qx.A00(null, num2, 0, jA0B), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39688ItGA00, strA09, null, null, null, 0, 0, false));
        CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(AbstractC480029j.A08(c2h4A0V2, 2132025588), JGP.A00(c2h4A0V2, C43987Koe.A00(c2h4A0V2, this, 17)));
        C24750yX.A0F(charSequenceExpandTemplate);
        AbstractC165627oS.A1I(new IQY(null, C61682qx.A00(null, C0RG.A0A, 0, jA0B), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A02, C39688ItG.A00(jA0H), charSequenceExpandTemplate, null, null, null, 0, 0, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        C43989Kok c43989KokA01 = C43989Kok.A01(c2jgA00, 35);
        C1BN.A0A();
        int iA08 = C18N.A08(C1CO.A08(), 36605546703101641L);
        Fragment fragment = this.A00;
        if (fragment == null) {
            throw AnonymousClass001.A0O();
        }
        c2h4A0V.A00(new C25054Bpj(fragment, this.A01, EnumC39780Iun.A03, anonymousClass473, c43989KokA01, iA08, false));
        List list = (List) c2jgA00.A00();
        if (!list.isEmpty()) {
            C43752Kka c43752KkaA00 = C43752Kka.A00(list, this, 19);
            C29X c29xA0f = AbstractC22362AkN.A0f(C61672qw.A00(AbstractC22362AkN.A0a(AbstractC165637oT.A0I(AbstractC22361AkM.A0L(null, 1), 0.0d, 1), AbstractC165607oQ.A0s(num2, 0, jA0B), num, 0), num3, 0.0f, 1), num, AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A2r, null));
            C38445ILq c38445ILq = new C38445ILq();
            c38445ILq.A01 = list;
            c38445ILq.A02 = c43752KkaA00;
            c38445ILq.A00 = c29xA0f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c38445ILq);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0P);
    }
}
