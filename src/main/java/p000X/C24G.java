package p000X;

/* renamed from: X.24G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C24G {
    public final int A00;
    public final boolean A01;
    public final C24I[] A02;

    public C24G(long j, int i, int i2, float f) {
        this.A00 = i2;
        C24I[] c24iArr = new C24I[3];
        int i3 = 0;
        do {
            c24iArr[i3] = new C24I(i, f, this.A00);
            i3++;
        } while (i3 < 3);
        this.A02 = c24iArr;
        this.A01 = j == 1;
    }
}
