package p000X;

/* renamed from: X.3z8 */
/* loaded from: classes3.dex */
public final class C85813z8 {
    public int A00;
    public final int A01;
    public final byte[] A02;

    public C85813z8(byte[] bArr, int i) {
        this.A02 = bArr;
        this.A01 = i;
    }

    public final byte A00() {
        int i = this.A00;
        if (i >= this.A01) {
            throw C18N.A0k();
        }
        byte[] bArr = this.A02;
        this.A00 = i + 1;
        return bArr[i];
    }
}
