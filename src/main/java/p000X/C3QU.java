package p000X;

/* renamed from: X.3QU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3QU implements InterfaceC88724Bp {
    @Override // p000X.InterfaceC88724Bp
    public int B2m(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 0) {
            return 3;
        }
        int i2 = i % 100;
        if (i2 < 2) {
            return 5;
        }
        if (i2 > 10) {
            return i2 <= 19 ? 4 : 5;
        }
        return 3;
    }
}
