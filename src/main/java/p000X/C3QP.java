package p000X;

/* renamed from: X.3QP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3QP implements InterfaceC88724Bp {
    @Override // p000X.InterfaceC88724Bp
    public int B2m(int i) {
        int i2 = i % 100;
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                i3 = 3;
                if (i2 < 3 || i2 > 4) {
                    return 5;
                }
            }
        }
        return i3;
    }
}
