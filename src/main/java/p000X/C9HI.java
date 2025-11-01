package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* renamed from: X.9HI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HI extends C0JW {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public Typeface A0F;
    public Typeface A0G;
    public Typeface A0H;
    public Drawable A0I;
    public C1GB A0J;
    public boolean A0K;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HI) {
                C9HI c9hi = (C9HI) obj;
                if (this.A0K != c9hi.A0K || this.A01 != c9hi.A01 || !C24750yX.areEqual(this.A0I, c9hi.A0I) || this.A06 != c9hi.A06 || this.A0E != c9hi.A0E || !C24750yX.areEqual(this.A0H, c9hi.A0H) || this.A03 != c9hi.A03 || this.A0C != c9hi.A0C || !C24750yX.areEqual(this.A0G, c9hi.A0G) || this.A09 != c9hi.A09 || this.A0A != c9hi.A0A || this.A02 != c9hi.A02 || this.A07 != c9hi.A07 || !C24750yX.areEqual(this.A0F, c9hi.A0F) || !C24750yX.areEqual(this.A0J, c9hi.A0J) || this.A04 != c9hi.A04 || this.A05 != c9hi.A05 || this.A0D != c9hi.A0D || this.A08 != c9hi.A08 || this.A0B != c9hi.A0B || Float.compare(this.A00, c9hi.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A0B, AnonymousClass002.A01(this.A08, AnonymousClass002.A01(this.A0D, (((AnonymousClass002.A03(this.A0J, AnonymousClass002.A03(this.A0F, AnonymousClass002.A01(this.A07, (AnonymousClass002.A01(this.A0A, AnonymousClass002.A01(this.A09, AnonymousClass002.A03(this.A0G, AnonymousClass002.A01(this.A0C, (AnonymousClass002.A03(this.A0H, AnonymousClass002.A01(this.A0E, (((((AbstractC93734aB.A06(this.A0K) + this.A01) * 31) + AnonymousClass001.A00(this.A0I)) * 31) + this.A06) * 31)) + this.A03) * 31)))) + this.A02) * 31))) + this.A04) * 31) + this.A05) * 31))) + Float.floatToIntBits(this.A00);
    }
}
