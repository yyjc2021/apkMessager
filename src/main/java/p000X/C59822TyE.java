package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.TyE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59822TyE implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3435$t;
    public final int A00;
    public final int A01;
    public final Object A02;

    public C59822TyE(TUX tux, int i, int i2, int i3) {
        this.f3435$t = i3;
        this.A02 = tux;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((AbstractC58758TcA) obj).A06((TUX) this.A02, 0.0f, this.A00, this.A01);
        return C0Es.A00;
    }
}
