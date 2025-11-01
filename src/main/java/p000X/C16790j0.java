package p000X;

/* renamed from: X.0j0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16790j0 {
    public int A00;
    public long A01;
    public long A02;
    public Integer A03;
    public Integer A04;
    public String A05;

    public String toString() {
        Integer num;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(String.format("ProcessedRange{address=0x%x, size=%d, filePath='%s', originalOffset=%d", Long.valueOf(this.A01), Integer.valueOf(this.A00), this.A05, Long.valueOf(this.A02)));
        Integer num2 = this.A04;
        if (num2 != null && (num = this.A03) != null) {
            sbA0k.append(String.format(", originalFlags=0x%x, newFlags=0x%x", num2, num));
        }
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
