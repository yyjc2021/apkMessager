package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.867 */
/* loaded from: classes5.dex */
public final class AnonymousClass867 extends C1H4 {
    public final float A00;

    public AnonymousClass867(float f) {
        this.A00 = f;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, Float.valueOf(0.0f));
        C1075453g c1075453gA00 = C5EN.A00(c479229a, new C22462Am2(c45441zCA01, 11));
        C2JI.A00(c479229a, new C187348rc(31, c45441zCA01, c1075453gA00, this), new Object[]{Float.valueOf(this.A00)});
        C24750yX.A0G(c45441zCA01, 1);
        C196639Oi c196639Oi = new C196639Oi();
        c196639Oi.A00 = c45441zCA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c196639Oi;
    }
}
