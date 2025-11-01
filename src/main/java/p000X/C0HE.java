package p000X;

/* renamed from: X.0HE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HE implements InterfaceC16630ik {
    public final int A00;

    @Override // p000X.InterfaceC16630ik
    public long AWq(C0HP c0hp) {
        return (c0hp.A00 * this.A00) / 100;
    }

    public C0HE(int i) {
        if (i < 0 || i > 100) {
            throw AnonymousClass001.A0L("Percent must be between 0 and 100");
        }
        this.A00 = i;
    }
}
