package p000X;

/* renamed from: X.3QO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3QO implements InterfaceC88724Bp {
    @Override // p000X.InterfaceC88724Bp
    public int B2m(int i) {
        int i2 = 1;
        if (i != 1 && i != 11) {
            i2 = 2;
            if (i != 2 && i != 12) {
                i2 = 3;
                if (i < 3) {
                    return 5;
                }
                if (i > 10 && (i < 13 || i > 19)) {
                    return 5;
                }
            }
        }
        return i2;
    }
}
