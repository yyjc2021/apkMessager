package p000X;

/* renamed from: X.3QX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3QX implements InterfaceC88724Bp {
    @Override // p000X.InterfaceC88724Bp
    public int B2m(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i < 3) {
            return 5;
        }
        if (i > 6) {
            return i <= 10 ? 4 : 5;
        }
        return 3;
    }
}
