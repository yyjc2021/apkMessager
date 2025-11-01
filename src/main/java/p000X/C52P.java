package p000X;

import kotlin.Deprecated;

/* renamed from: X.52P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C52P implements InterfaceC163557ke {
    public final int A00;
    public final int A01;
    public final int A02;

    public C52P(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = C0CV.A01(C52P.class, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        return (interfaceC163557ke instanceof C52P) && this.A02 == ((C52P) interfaceC163557ke).A02;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A02;
    }

    @Deprecated(message = "this requires styles that may be missing at runtime and prevent the loading spinner\n        from appearing\n    ")
    public C52P() {
        this(-1, -1);
    }
}
