package p000X;

import java.util.Arrays;

/* renamed from: X.3ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77453ij {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final int A0A;
    public final int[] A0B;

    public C77453ij(String str, String str2, String str3, String str4, int[] iArr, int i, int i2, int i3, int i4, int i5, long j, long j2) {
        this.A05 = j;
        this.A09 = str;
        this.A06 = str2;
        this.A04 = j2;
        this.A02 = i;
        this.A07 = str3;
        this.A08 = str4;
        this.A03 = i2;
        this.A00 = i3;
        this.A0A = i4;
        this.A0B = iArr;
        this.A01 = i5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C77453ij) {
                C77453ij c77453ij = (C77453ij) obj;
                if (!this.A09.equals(c77453ij.A09) || !AbstractC57752iI.A00(this.A06, c77453ij.A06) || this.A04 != c77453ij.A04 || this.A02 != c77453ij.A02 || !AbstractC57752iI.A00(this.A07, c77453ij.A07) || !AbstractC57752iI.A00(this.A08, c77453ij.A08) || this.A03 != c77453ij.A03 || this.A00 != c77453ij.A00 || this.A0A != c77453ij.A0A || !Arrays.equals(this.A0B, c77453ij.A0B) || this.A01 != c77453ij.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A09, this.A06, Long.valueOf(this.A04), Integer.valueOf(this.A02), this.A07, this.A08, Integer.valueOf(this.A03), Integer.valueOf(this.A00), Integer.valueOf(this.A0A), Integer.valueOf(Arrays.hashCode(this.A0B)), Integer.valueOf(this.A01)});
    }
}
