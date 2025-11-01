package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AD2 implements InterfaceC21876Abv {
    public static volatile Integer A0K;
    public final int A00;
    public final InterfaceC78183kB A01;
    public final ImmutableList A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final List A09;
    public final Set A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public AD2(InterfaceC78183kB interfaceC78183kB, ImmutableList immutableList, Integer num, Integer num2, String str, String str2, String str3, String str4, List list, Set set, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C2N6.A07(immutableList, "accessoryTypes");
        this.A02 = immutableList;
        this.A03 = num;
        this.A05 = str;
        this.A0B = z;
        this.A0C = z2;
        this.A0D = z3;
        this.A0E = z4;
        this.A0F = z5;
        this.A0G = z6;
        this.A0H = z7;
        this.A0I = z8;
        this.A0J = z9;
        C2N6.A07(str2, "name");
        this.A06 = str2;
        this.A09 = list;
        C2N6.A07(str3, "participantId");
        this.A07 = str3;
        this.A00 = i;
        this.A04 = num2;
        this.A01 = interfaceC78183kB;
        this.A08 = str4;
        this.A0A = Collections.unmodifiableSet(set);
    }

    public Integer A00() {
        if (this.A0A.contains("clickBehavior")) {
            return this.A03;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    A0K = C0RG.A00;
                }
            }
        }
        return A0K;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AD2) {
                AD2 ad2 = (AD2) obj;
                if (!C24750yX.areEqual(this.A02, ad2.A02) || A00() != ad2.A00() || !C24750yX.areEqual(this.A05, ad2.A05) || this.A0B != ad2.A0B || this.A0C != ad2.A0C || this.A0D != ad2.A0D || this.A0E != ad2.A0E || this.A0F != ad2.A0F || this.A0G != ad2.A0G || this.A0H != ad2.A0H || this.A0I != ad2.A0I || this.A0J != ad2.A0J || !C24750yX.areEqual(this.A06, ad2.A06) || !C24750yX.areEqual(this.A09, ad2.A09) || !C24750yX.areEqual(this.A07, ad2.A07) || this.A00 != ad2.A00 || !C24750yX.areEqual(this.A04, ad2.A04) || !C24750yX.areEqual(this.A01, ad2.A01) || !C24750yX.areEqual(this.A08, ad2.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A01, C2N6.A04(this.A04, (C2N6.A04(this.A07, C2N6.A04(this.A09, C2N6.A04(this.A06, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, (C2N6.A03(this.A02) * 31) + AbstractC165647oU.A09(A00())), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F), this.A0G), this.A0H), this.A0I), this.A0J)))) * 31) + this.A00)));
    }
}
