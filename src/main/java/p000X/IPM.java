package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IPM extends C1H4 {
    public C41780JnQ A00;
    public C42863KOl A01;
    public String A02;
    public Function1 A03;
    public static final long A05 = AbstractC165617oR.A05();
    public static final long A04 = AbstractC165627oS.A0B();
    public static final Integer A06 = C0RG.A0u;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        InterfaceC162197iL interfaceC162197iLA01;
        C24750yX.A0G(c479229a, 0);
        float fA01 = AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A17);
        float fA012 = AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A16);
        boolean zA0E = AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0U);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43665Kj9.A00);
        C0Es c0Es = C0Es.A00;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43754Kkc.A00(c479229a, this, 35), new Object[]{c0Es});
        C40306J9b c40306J9bA00 = AbstractC40525JHs.A00(C0RG.A0Y);
        Drawable drawable = c40306J9bA00.A00;
        if (drawable != null) {
            interfaceC162197iLA01 = new C5M2(drawable);
        } else {
            interfaceC162197iLA01 = C5LL.A01(C0C4.A04(this.A01.A03), AbstractC93754aD.A0y("meta_ai_max_width", Float.valueOf(fA01), C18N.A17("meta_ai_max_height", Float.valueOf(fA012))));
        }
        return new IPD(C29X.A02, null, new C43406Kes(AbstractC41132Jch.A00(c479229a, C43762Kkk.A01(c479229a, 39), new Object[]{c0Es}), drawableA00, AbstractC41132Jch.A00(c479229a, C43754Kkc.A00(c479229a, this, 36), new Object[]{c0Es}), interfaceC162197iLA01, c479229a, c2jgA00, this, c40306J9bA00, fA01, fA012, AbstractC42038JuL.A00(c479229a, EnumC40024Iyo.A0J), AbstractC42038JuL.A02(c479229a, EnumC40030Iyu.A1L), AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A15), AbstractC42038JuL.A01(c479229a, EnumC40029Iyt.A18), zA0E), AbstractC165627oS.A0H());
    }
}
