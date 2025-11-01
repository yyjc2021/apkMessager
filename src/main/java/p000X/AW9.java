package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AW9 implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f837$t;
    public final Object A00;
    public final Object A01;

    public AW9(C41681s6 c41681s6, C9Q4 c9q4, int i) {
        this.f837$t = i;
        this.A01 = c41681s6;
        this.A00 = c9q4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i = this.f837$t;
        C9Q4 c9q4 = (C9Q4) this.A00;
        if (i != 0) {
            EB6 eb6 = c9q4.A0H;
            C24750yX.A0G(eb6, 1);
            eb6.CLk(false);
            eb6.C5r(false, 0);
        } else {
            EB6 eb62 = c9q4.A0H;
            C70B c70b = c9q4.A0S;
            C24750yX.A0H(eb62, 1, c70b);
            eb62.CLk(true);
            eb62.C5r(true, c70b.A00);
        }
        return C0Es.A00;
    }
}
