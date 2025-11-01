package p000X;

import java.util.Arrays;

/* renamed from: X.P0y, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51762P0y extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public String A04;
    public String A05;
    public String A06;
    public byte[] A07;
    public byte[] A08;
    public byte[] A09;
    public byte[] A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51762P0y) {
                C51762P0y c51762P0y = (C51762P0y) obj;
                if (!Arrays.equals(this.A08, c51762P0y.A08) || this.A03 != c51762P0y.A03 || this.A00 != c51762P0y.A00 || !Arrays.equals(this.A09, c51762P0y.A09) || !Arrays.equals(this.A07, c51762P0y.A07) || !C24750yX.areEqual(this.A04, c51762P0y.A04) || !Arrays.equals(this.A0A, c51762P0y.A0A) || !C24750yX.areEqual(this.A05, c51762P0y.A05) || !C24750yX.areEqual(this.A06, c51762P0y.A06) || this.A02 != c51762P0y.A02 || this.A01 != c51762P0y.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((AbstractC50865Og0.A0F(this.A0A, AnonymousClass001.A04(this.A04, AbstractC50865Og0.A0F(this.A07, AbstractC50865Og0.A0F(this.A09, ((AbstractC50865Og0.A0F(this.A08, C18O.A00(this.A03) * 31) * 31) + this.A00) * 31) * 31) * 31)) * 31) + C18P.A06(this.A05)) * 31) + AbstractC50863Ofy.A0E(this.A06)) * 31) + this.A02) * 31) + this.A01;
    }
}
