package p000X;

/* renamed from: X.3yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85623yn {
    public int A00 = 0;

    public synchronized boolean A00(int i) {
        boolean z;
        int i2 = this.A00;
        z = ((i | 1) & i2) == 0;
        this.A00 = i | i2;
        return z;
    }

    public synchronized boolean A01(int i) {
        if ((this.A00 & 17) != 0) {
            return false;
        }
        return A00(i);
    }
}
