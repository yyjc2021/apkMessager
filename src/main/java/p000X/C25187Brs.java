package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Brs */
/* loaded from: classes6.dex */
public final class C25187Brs extends C1H4 {
    public final float A00;
    public final EnumC34141dR A01;
    public final C29X A02;
    public final InterfaceC22548AnS A03;
    public final C28u A04;
    public final Integer A05;
    public final Function0 A06;
    public final Function2 A07;
    public final int A08;

    public C25187Brs(EnumC34141dR enumC34141dR, C29X c29x, InterfaceC22548AnS interfaceC22548AnS, C28u c28u, Integer num, Function0 function0, Function2 function2, float f, int i) {
        C24750yX.A0G(interfaceC22548AnS, 1);
        this.A03 = interfaceC22548AnS;
        this.A08 = i;
        this.A01 = enumC34141dR;
        this.A07 = function2;
        this.A05 = num;
        this.A00 = f;
        this.A04 = c28u;
        this.A02 = c29x;
        this.A06 = function0;
    }

    private final AnonymousClass271 A05(Drawable drawable, Drawable drawable2, InterfaceC881248q interfaceC881248q) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2GG c2ggA05 = C2GF.A05(c41681s6AgU);
        c2ggA05.A0q(74.0f);
        c2ggA05.A0Y(1.0f);
        c2ggA05.A0V(1.0f);
        c2ggA05.A2T(drawable2);
        c2ggA05.A28("android.widget.ImageView");
        c2ggA05.A17(this.A08);
        InterfaceC22548AnS.A01(c2ggA05, this.A03, C0RG.A0Q);
        c2ggA05.A2U(ImageView.ScaleType.FIT_XY);
        C2GF c2gfA0C = AbstractC165617oR.A0C(c2ggA05);
        C29Y c29y = C29X.A02;
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 74.0f, 0);
        Integer num = C0RG.A0Y;
        return C2H5.A0h(c41681s6AgU, AbstractC22360AkL.A0O(c2gfA0C, c41681s6AgU), AbstractC165627oS.A0Y(AbstractC165637oT.A0T(C61672qw.A00(c29xA0S, num, 1.0f, 1), C0RG.A00, drawable), num, new C187238rR(this, 40)), C28u.FLEX_START);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object objA05;
        C24750yX.A0G(c479229a, 0);
        InterfaceC22548AnS interfaceC22548AnS = this.A03;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C22462Am2(this, 6), new Object[]{interfaceC22548AnS});
        Object objA00 = C2J4.A00(c479229a, new C22462Am2(this, 7), new Object[]{interfaceC22548AnS});
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        Drawable drawable2 = (Drawable) C2J4.A00(c479229a, new C187438rn(38, fbUserSessionA0G, this), new Object[0]);
        Integer num = this.A05;
        if (num != null) {
            C24750yX.A0F(drawable2);
            C29Y c29y = C29X.A02;
            C29X c29xA0O = AbstractC22361AkM.A0O(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, this.A00, 0)), C0RG.A0Y, 1);
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V.A00(A05(drawable, drawable2, c2h4A0V));
            Integer num2 = C0RG.A01;
            C29X c29xA00 = C61672qw.A00(null, num2, 26.0f, 0);
            C28u c28u = C28u.FLEX_END;
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2IM c2imA05 = C2IK.A05(c41681s63, 0);
            c2imA05.A34(c41681s63.A0K(num.intValue()));
            c2imA05.A2W();
            c2imA05.A2o(interfaceC22548AnS.CsH(C0RG.A0c));
            c2imA05.A2v(C43911wQ.A01(c41681s63.A0C, num2));
            c2imA05.A2j(12.0f);
            c2imA05.A0s(4.0f);
            c2h4A0V2.A00(c2imA05.A2N());
            objA05 = AbstractC165607oQ.A0Z(C2H5.A0h(c41681s62, c2h4A0V2, c29xA00, c28u), c41681s6, c2h4A0V, c29xA0O);
        } else {
            C24750yX.A0F(drawable2);
            objA05 = A05(drawable, drawable2, c479229a);
        }
        return new C81573qV(null, new C22608AoS(38, C2J4.A00(c479229a, new C22687Apn(30, fbUserSessionA0G, this, objA00, c479229a), new Object[]{null, objA00, interfaceC22548AnS}), this, objA05));
    }
}
