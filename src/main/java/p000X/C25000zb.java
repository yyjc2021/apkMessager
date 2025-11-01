package p000X;

/* renamed from: X.0zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C25000zb {
    public int A00;
    public int A01;
    public int A02;
    public C0zX[] A03;

    public synchronized void A00(C0zX c0zX) {
        C0zX[] c0zXArr = this.A03;
        int length = c0zXArr.length;
        if (length != 0) {
            int i = this.A01;
            if (i == length) {
                try {
                    if (i <= 0) {
                        throw AnonymousClass001.A0P("Underflow");
                    }
                    int i2 = this.A02;
                    c0zXArr[i2] = null;
                    this.A02 = (i2 + 1) % length;
                    i--;
                    this.A01 = i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i >= length) {
                throw AnonymousClass001.A0P("Overflow");
            }
            int i3 = this.A00;
            c0zXArr[i3] = c0zX;
            this.A00 = (i3 + 1) % length;
            this.A01 = i + 1;
        }
    }
}
