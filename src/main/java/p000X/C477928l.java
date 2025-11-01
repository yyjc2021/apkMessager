package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.28l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C477928l {
    public static volatile ImmutableList A0H;
    public static volatile ImmutableList A0I;
    public static volatile ImmutableList A0J;
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;
    public final Integer A03;
    public final Long A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final ImmutableList A0D;
    public final ImmutableList A0E;
    public final ImmutableList A0F;
    public final Set A0G;

    public C477928l(ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, Integer num, Integer num2, Integer num3, Integer num4, Long l, String str, Set set, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A00 = num;
        this.A04 = l;
        this.A0D = immutableList;
        this.A0E = immutableList2;
        this.A0F = immutableList3;
        this.A06 = z;
        this.A07 = z2;
        this.A08 = z3;
        this.A09 = z4;
        this.A0A = z5;
        if (num2 == null) {
            C2N6.A07(num2, "maxResults");
            throw C0RU.createAndThrow();
        }
        this.A01 = num2;
        this.A02 = num3;
        this.A03 = num4;
        this.A0B = z6;
        this.A0C = z7;
        this.A05 = str;
        this.A0G = Collections.unmodifiableSet(set);
    }

    public ImmutableList A00() {
        if (this.A0G.contains("contactExactTypes")) {
            return this.A0D;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = ImmutableList.m410of();
                }
            }
        }
        return A0H;
    }

    public ImmutableList A01() {
        if (this.A0G.contains("contactIdsToExclude")) {
            return this.A0E;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    A0I = ImmutableList.m410of();
                }
            }
        }
        return A0I;
    }

    public ImmutableList A02() {
        if (this.A0G.contains("contactIdsToInclude")) {
            return this.A0F;
        }
        if (A0J == null) {
            synchronized (this) {
                if (A0J == null) {
                    A0J = ImmutableList.m410of();
                }
            }
        }
        return A0J;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C477928l) {
                C477928l c477928l = (C477928l) obj;
                if (C24750yX.areEqual(this.A00, c477928l.A00) && C24750yX.areEqual(this.A04, c477928l.A04) && C24750yX.areEqual(A00(), c477928l.A00()) && C24750yX.areEqual(A01(), c477928l.A01()) && C24750yX.areEqual(A02(), c477928l.A02()) && this.A06 == c477928l.A06 && this.A07 == c477928l.A07 && this.A08 == c477928l.A08 && this.A09 == c477928l.A09 && this.A0A == c477928l.A0A && C24750yX.areEqual(this.A01, c477928l.A01) && C24750yX.areEqual(this.A02, c477928l.A02)) {
                    "".equals("");
                    if (!C24750yX.areEqual(this.A03, c477928l.A03) || this.A0B != c477928l.A0B || this.A0C != c477928l.A0C || !C24750yX.areEqual(this.A05, c477928l.A05)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C18N.A07("", C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02((((C2N6.A02(C2N6.A02((C2N6.A04(A02(), C2N6.A04(A01(), C2N6.A04(A00(), C2N6.A04(this.A04, C2N6.A03(this.A00))))) * 31) + 1237, this.A06), this.A07) * 31) + 1237) * 31) + 1237, this.A08), this.A09), this.A0A))) * 31)), this.A0B), this.A0C));
    }
}
