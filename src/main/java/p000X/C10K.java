package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.10K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C10K implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f21$t;
    public final Object A00;

    public C10K(Object obj, int i) {
        this.f21$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f21$t) {
            case 0:
                return C11000Sk.A0K((C11000Sk) this.A00);
            case 1:
                float[] fArr = (float[]) this.A00;
                C24750yX.A0G(fArr, 0);
                C253210s c253210s = new C253210s();
                c253210s.A01 = fArr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c253210s;
            case 2:
                return C09T.A00((Object[]) this.A00);
            default:
                return ((Iterable) this.A00).iterator();
        }
    }
}
