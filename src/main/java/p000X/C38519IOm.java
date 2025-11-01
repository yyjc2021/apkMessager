package p000X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.orca.R$color.C01872;
import java.util.List;

/* renamed from: X.IOm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38519IOm extends C1H4 {
    public ColorStateList A00;
    public EnumC39872IwH A01;
    public List A02;

    private final C2IK A05(C45441zC c45441zC, C45441zC c45441zC2, InterfaceC881248q interfaceC881248q, String str) {
        long jA0A = AbstractC165637oT.A0A(16.0f);
        ColorStateList colorStateList = this.A00;
        int defaultColor = colorStateList != null ? colorStateList.getDefaultColor() : interfaceC881248q.BAl().A03(C01872._name_removed__res_0x7f18004c);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        C29Y c29y = C29X.A02;
        C29X c29xA0O = AbstractC22359AkK.A0O(c45441zC2, AbstractC22359AkK.A0O(c45441zC, AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A03), C0RG.A00);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(interfaceC881248q.AgU(), str, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(defaultColor);
        AbstractC165627oS.A1M(c2imA0h, interfaceC881248q.BAl(), 0, jA0A);
        AbstractC165647oU.A0s(typeface, c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A16(c2imA0h, 1, false);
        AbstractC165637oT.A1H(c2imA0h, interfaceC881248q, jA04);
        c2imA0h.A2S();
        c2imA0h.A39(true);
        c2imA0h.A35(false);
        c2imA0h.A38(false);
        c2imA0h.A36(true);
        c2imA0h.A2x(truncateAt);
        c2imA0h.A1m(null);
        c2imA0h.A2y(null);
        AbstractC49322Fi.A00(c2imA0h, c29xA0O);
        return c2imA0h.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, this.A01.multiplier * (-1.0f));
        Float fA0o = AbstractC22355AkG.A0o();
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, fA0o);
        C45441zC c45441zCA012 = AbstractC120625mK.A01(c479229a, fA0o);
        C45441zC c45441zCA0J2 = AbstractC22355AkG.A0J(c479229a, 1.0f);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C43489KgI.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C43486KgF.A00);
        C1075453g c1075453gA003 = C5EN.A00(c479229a, C43487KgG.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43485KgE.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43488KgH.A00);
        List list = this.A02;
        C2IK c2ikA05 = A05(c45441zCA0J, c45441zCA012, c479229a, C18N.A0w(list, AbstractC165627oS.A08(c2jgA002)));
        C2IK c2ikA052 = A05(c45441zCA01, c45441zCA0J2, c479229a, C18N.A0w(list, AbstractC165627oS.A08(c2jgA00)));
        int iA00 = AbstractC22359AkK.A00(c479229a, new C187348rc(16, c479229a, c2ikA05, this), new Object[0]);
        Handler handlerA09 = AnonymousClass001.A09();
        Hh5 hh5 = new Hh5(6, c45441zCA01, this, c2jgA00);
        C2JI.A00(c479229a, new C43403Kep(hh5, handlerA09, c45441zCA0J2, c45441zCA012, c45441zCA0J, c45441zCA01, c1075453gA00, c1075453gA002, c1075453gA003, c2jgA002, this, iA00), new Object[]{c2jgA00.A00()});
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c2ikA05, c41681s6);
        c2h4A0O.A00(c2ikA052);
        return C2H5.A04(c41681s6, c2h4A0O);
    }
}
