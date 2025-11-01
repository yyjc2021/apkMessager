package p000X;

import android.graphics.Color;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPS extends C1H4 {
    public JR2 A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    @NeverInline
    public static final void A05(InterfaceC881248q interfaceC881248q, IPS ips, C41968Jsf c41968Jsf, String str, Function0 function0) {
        c41968Jsf.A04(AbstractC22356AkH.A08(interfaceC881248q), ips.A01, str, function0, new C22687Apn(39, function0, ips, c41968Jsf, interfaceC881248q));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A08, "reg_btn", 2);
        JR2 jr2 = this.A00;
        if (jr2 != null) {
            C2H6 c2h6 = jr2.A00;
            c29xA0V = AbstractC165607oQ.A0d(c29xA0V, c2h6 != null ? AbstractC165607oQ.A0s(C0RG.A0u, zA1b ? 1 : 0, c2h6.A00) : AbstractC165607oQ.A0q(C0RG.A01, 10.0f, zA1b ? 1 : 0));
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43513Kgg.A00);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Object objA0M = c41681s62.A0M(C41968Jsf.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object objA0M2 = c41681s62.A0M(C41870Jqq.class);
        if (objA0M2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021137);
        JR2 jr22 = this.A00;
        Integer num = jr22 != null ? jr22.A01 : C0RG.A01;
        Integer num2 = C0RG.A01;
        Integer num3 = C0RG.A00;
        boolean z = this.A04;
        S2E s2e = S2E.A0O;
        int iRgb = Color.rgb(zA1b ? 1 : 0, 100, 224);
        int iRgb2 = Color.rgb(69, 153, 254);
        C39388IoE c39388IoE = new C39388IoE();
        c39388IoE.A01 = iRgb;
        c39388IoE.A00 = iRgb2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40928JYi c40928JYi = new C40928JYi();
        c40928JYi.A01 = c39388IoE;
        c40928JYi.A00 = s2e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0b(new IQF(EnumC40080Izu.FILLED, c40928JYi, JGJ.A00(c2h4A0V, AbstractC165627oS.A1Y(c2jgA00) ? 1 : 0), strA08, num, num2, num3, new C22534AnD(36, objA0M, objA0M2, c2h4A0V, this, c2jgA00), z), c41681s6, c2h4A0V, c29xA0V);
    }
}
