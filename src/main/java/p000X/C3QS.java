package p000X;

/* renamed from: X.3QS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3QS implements InterfaceC88724Bp {
    @Override // p000X.InterfaceC88724Bp
    public int B2m(int i) {
        int i2;
        int i3 = i % 10;
        int i4 = 1;
        if (i3 != 1 || i % 100 == 11) {
            i4 = 4;
            if (i3 >= 2 && i3 <= 4 && ((i2 = i % 100) < 12 || i2 > 14)) {
                return 3;
            }
        }
        return i4;
    }
}
