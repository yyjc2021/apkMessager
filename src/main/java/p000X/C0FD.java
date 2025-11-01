package p000X;

/* renamed from: X.0FD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0FD {
    public int A00;
    public boolean A01;
    public long[] A02;

    public String A00() {
        int i;
        int i2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('[');
        if (!this.A01) {
            i2 = this.A00;
            if (i2 != 0) {
                i = 0;
            }
            return AnonymousClass001.A0g(sbA0k, ']');
        }
        i = this.A00;
        i2 = i;
        while (true) {
            long[] jArr = this.A02;
            sbA0k.append(jArr[i]);
            i++;
            if (i >= jArr.length) {
                i = 0;
            }
            if (i == i2) {
                break;
            }
            sbA0k.append(',');
        }
        return AnonymousClass001.A0g(sbA0k, ']');
    }
}
