package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.KlE */
/* loaded from: classes8.dex */
public final class C43792KlE extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2597$t;
    public final float A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43792KlE(C2JG c2jg, C2JG c2jg2, IRM irm, float f, float f2, float f3, int i, int i2) {
        super(1);
        this.f2597$t = i2;
        this.A00 = f;
        this.A02 = f2;
        this.A01 = f3;
        this.A03 = i;
        this.A06 = irm;
        this.A04 = c2jg;
        this.A05 = c2jg2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i = this.f2597$t;
        float fA00 = C18N.A00(obj);
        C2JG c2jg = (C2JG) this.A04;
        AbstractC41456Jhw.A00(c2jg, Float.valueOf(((fA00 - this.A00) - this.A02) + this.A01));
        float fA01 = AbstractC066207a.A01((AbstractC36440HSv.A0d(c2jg).floatValue() + AbstractC36440HSv.A0d((C2JG) this.A05).intValue()) / this.A03, 0.0f, 1.0f);
        IRM irm = (IRM) this.A06;
        AbstractC22354AkF.A1Y(Float.valueOf(fA01), i != 0 ? irm.A09 : irm.A0A, true);
        return C0Es.A00;
    }
}
