package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.xapp.messaging.threadview.model.attribution.AttributionApp;

/* renamed from: X.9Mp */
/* loaded from: classes5.dex */
public final class C196209Mp extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0B("OverlayPhotoAttributionComponentSpec");
    public static final C53F A03;
    public C29X A00;
    public AttributionApp A01;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A03(0);
        c53gA0E.A01(InterfaceC84623wX.A05);
        A03 = new C53F(c53gA0E);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A2T(A02);
        c53eA06.A2S(C5LL.A02(this.A01.A03, null));
        c53eA06.A2R(A03);
        c53eA06.A0a(32.0f);
        c53eA06.A0V(2.0f);
        AbstractC49322Fi.A00(c53eA06, this.A00);
        return new C2YA(AbstractC165617oR.A0E(c53eA06), null, c03rArrA1R);
    }
}
