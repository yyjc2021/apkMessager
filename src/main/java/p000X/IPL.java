package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IPL extends C1H4 {
    public C41780JnQ A00;
    public C42857KOf A01;
    public String A02;
    public Function1 A03;
    public static final long A05 = AbstractC165617oR.A05();
    public static final long A04 = AbstractC165627oS.A0B();
    public static final Integer A06 = C0RG.A0u;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC162197iL interfaceC162197iLA01;
        C24750yX.A0G(c479229a, 0);
        float fA01 = AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A13);
        float fA012 = AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A12);
        boolean zA0E = AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0U);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43664Kj8.A00);
        C0Es c0Es = C0Es.A00;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43754Kkc.A00(c479229a, this, 34), new Object[]{c0Es});
        C40306J9b c40306J9bA00 = AbstractC40525JHs.A00(C0RG.A0Y);
        Drawable drawable = c40306J9bA00.A00;
        if (drawable != null) {
            interfaceC162197iLA01 = new C5M2(drawable);
        } else {
            interfaceC162197iLA01 = C5LL.A01(C0C4.A04(this.A01.A03), AbstractC93754aD.A0y("meta_ai_max_width", Float.valueOf(fA01), C18N.A17("meta_ai_max_height", Float.valueOf(fA012))));
        }
        Drawable drawableA002 = AbstractC41132Jch.A00(c479229a, C43762Kkk.A01(c479229a, 38), new Object[]{c0Es});
        float fA00 = AbstractC42038JuL.A00(c479229a, EnumC40024Iyo.A0I);
        float fA013 = AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A10);
        C29Y c29y = C29X.A02;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c479229a.A06, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564uA0K.A07(anonymousClass277, 1.0f);
        c1287564uA0K.A02(fA00);
        AbstractC42038JuL.A0D(c1287564uA0K, c479229a, anonymousClass277, EnumC40033Iyx.A1c, null);
        return new IPD(C61692qy.A01(null, C0RG.A01, c1287564uA0K.A01(), 1), null, new C43404Keq(drawableA002, drawableA00, interfaceC162197iLA01, c479229a, c2jgA00, this, c40306J9bA00, fA01, fA012, fA00, fA013, zA0E), AbstractC165627oS.A0H());
    }
}
