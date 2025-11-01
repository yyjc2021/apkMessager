package p000X;

import java.util.Locale;

/* renamed from: X.0HO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HO {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final String A04;
    public final String A05;

    public String toString() {
        return String.format(Locale.ROOT, "MappedFileRange{address=0x%x, length=%d, offset=%d, flags=0x%x, path='%s'}", Long.valueOf(this.A01), Long.valueOf(this.A02), Long.valueOf(this.A03), Integer.valueOf(this.A00), this.A05);
    }

    public C0HO(String str, int i, long j, long j2, long j3, String str2) {
        this.A01 = j;
        this.A02 = j2;
        this.A00 = i;
        this.A03 = j3;
        this.A05 = str;
        this.A04 = str2;
    }
}
