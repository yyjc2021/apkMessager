package p000X;

import java.util.Arrays;

/* renamed from: X.2gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C57032gx {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final long A0E;
    public final String A0F;

    public C57032gx(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, long j) {
        this.A0E = j;
        this.A0F = str;
        this.A04 = i;
        this.A05 = i2;
        this.A01 = i3;
        this.A02 = i4;
        this.A03 = i5;
        this.A0A = i6;
        this.A0B = i7;
        this.A0C = i8;
        this.A06 = i9;
        this.A07 = i10;
        this.A09 = i11;
        this.A08 = i12;
        this.A00 = i13;
        this.A0D = i14;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57032gx) {
                C57032gx c57032gx = (C57032gx) obj;
                if (!this.A0F.equals(c57032gx.A0F) || this.A04 != c57032gx.A04 || this.A05 != c57032gx.A05 || this.A01 != c57032gx.A01 || this.A02 != c57032gx.A02 || this.A03 != c57032gx.A03 || this.A0A != c57032gx.A0A || this.A0B != c57032gx.A0B || this.A0C != c57032gx.A0C || this.A06 != c57032gx.A06 || this.A07 != c57032gx.A07 || this.A09 != c57032gx.A09 || this.A08 != c57032gx.A08 || this.A00 != c57032gx.A00 || this.A0D != c57032gx.A0D) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A0F, Integer.valueOf(this.A04), Integer.valueOf(this.A05), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A0A), Integer.valueOf(this.A0B), Integer.valueOf(this.A0C), Integer.valueOf(this.A06), Integer.valueOf(this.A07), Integer.valueOf(this.A09), Integer.valueOf(this.A08), Integer.valueOf(this.A00), Integer.valueOf(this.A0D)});
    }
}
