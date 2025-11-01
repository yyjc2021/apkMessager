package p000X;

/* renamed from: X.3r7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81943r7 implements InterfaceC88724Bp {
    @Override // p000X.InterfaceC88724Bp
    public int B2m(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        int i2 = i % 100;
        if (i2 < 3) {
            return 5;
        }
        if (i2 > 10) {
            return i2 <= 99 ? 4 : 5;
        }
        return 3;
    }
}
