package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2rS */
/* loaded from: classes2.dex */
public final class C61982rS extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f130$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61982rS(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(0);
        this.f130$t = i;
        this.A04 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A03 = obj4;
        this.A00 = obj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = this.f130$t;
        C2G0 c2g0 = (C2G0) this.A04;
        Object obj = this.A02;
        if (i != 0) {
            C42191tD c42191tD = (C42191tD) obj;
            C49482Fz c49482Fz = c2g0.A00;
            Object obj2 = c2g0.A02;
            try {
                c42191tD.A00 = c49482Fz;
                c42191tD.A01 = obj2;
                c2g0.A01.DGK(c42191tD, this.A01, obj2, this.A03, this.A00);
            } finally {
                c42191tD.A00 = null;
                c42191tD.A01 = null;
            }
        } else {
            C42191tD c42191tD2 = (C42191tD) obj;
            C49482Fz c49482Fz2 = c2g0.A00;
            Object obj3 = c2g0.A02;
            try {
                c42191tD2.A00 = c49482Fz2;
                c42191tD2.A01 = obj3;
                C4H0 c4h0 = c2g0.A01;
                ((C03G) this.A00).element = c4h0.ABe(c42191tD2, this.A01, obj3, this.A03);
            } finally {
                c42191tD2.A00 = null;
                c42191tD2.A01 = null;
            }
        }
        return C0Es.A00;
    }
}
