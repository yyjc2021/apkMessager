package p000X;

/* renamed from: X.Sjp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57257Sjp {
    public int A00;
    public int A01;
    public byte[][] A02;

    public String toString() {
        int i = this.A01;
        int i2 = this.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l((i * 2 * i2) + 2);
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr = this.A02[i3];
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr[i4];
                sbA0l.append(b != 0 ? b != 1 ? "  " : " 1" : " 0");
            }
            sbA0l.append('\n');
        }
        return sbA0l.toString();
    }
}
