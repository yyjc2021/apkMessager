package p000X;

/* renamed from: X.3km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78493km implements InterfaceC88724Bp {
    @Override // p000X.InterfaceC88724Bp
    public int B2m(int i) {
        if (i == 1) {
            return 1;
        }
        int i2 = i % 10;
        if (i2 < 2 || i2 > 4) {
            return 4;
        }
        int i3 = i % 100;
        return (i3 < 12 || i3 > 14) ? 3 : 4;
    }
}
