package p000X;

import java.io.File;

/* renamed from: X.5eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C116825eJ implements Comparable {
    public int A00;
    public long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final File A05;
    public final String A06;
    public final boolean A07;
    public volatile long A08;

    public C116825eJ(File file, String str, long j, long j2, long j3) {
        this.A06 = str;
        this.A04 = j;
        this.A03 = j2;
        this.A07 = file != null;
        this.A05 = file;
        this.A02 = j3;
    }

    @Override // java.lang.Comparable
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public int compareTo(C116825eJ c116825eJ) {
        String str = this.A06;
        String str2 = c116825eJ.A06;
        if (!str.equals(str2)) {
            return str.compareTo(str2);
        }
        long j = this.A04 - c116825eJ.A04;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CacheSpan{");
        sbA0k.append(this.A06);
        sbA0k.append(" lat:");
        sbA0k.append(this.A02);
        sbA0k.append(" pos: ");
        sbA0k.append(this.A04);
        sbA0k.append(" size: ");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C116825eJ(File file, String str, long j, long j2, long j3, boolean z) {
        this.A06 = str;
        this.A04 = j;
        this.A03 = j2;
        this.A07 = z;
        this.A05 = file;
        this.A02 = j3;
        this.A01 = -1L;
        this.A08 = -1L;
    }
}
