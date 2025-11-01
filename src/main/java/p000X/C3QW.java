package p000X;

/* renamed from: X.3QW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3QW implements InterfaceC88724Bp {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0013 A[RETURN] */
    @Override // p000X.InterfaceC88724Bp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int B2m(int i) {
        int i2;
        int i3;
        int i4 = i % 10;
        int i5 = 1;
        if (i4 == 1) {
            i2 = i % 100;
            if (i2 != 11 && i2 != 71) {
                i3 = 91;
                if (i2 != i3) {
                    return i5;
                }
            }
        } else {
            i5 = 2;
            if (i4 == 2 && (i2 = i % 100) != 12 && i2 != 72) {
                i3 = 92;
                if (i2 != i3) {
                }
            }
        }
        if (i4 >= 3 && (i4 <= 4 || i4 == 9)) {
            int i6 = i % 100;
            if (i6 < 10) {
                return 3;
            }
            if (i6 > 19) {
                if (i6 < 70) {
                    return 3;
                }
                if (i6 > 79 && (i6 < 90 || i6 > 99)) {
                    return 3;
                }
            }
        }
        return (i == 0 || i % 1000000 != 0) ? 5 : 4;
    }
}
