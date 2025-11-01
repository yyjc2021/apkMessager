package p000X;

import java.util.Collections;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GLB {
    public static volatile Integer A0B;
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public Set A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public GLB(Integer num, String str, String str2, String str3, String str4, Set set, boolean z, boolean z2, boolean z3) {
        C2N6.A07(str, "blockedDate");
        this.A01 = str;
        this.A00 = num;
        this.A02 = str2;
        this.A07 = z;
        this.A08 = z2;
        this.A09 = z3;
        this.A0A = false;
        ECF.A1X(str3);
        this.A03 = str3;
        this.A04 = null;
        this.A05 = str4;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private Integer A00() {
        if (this.A06.contains("blockedType")) {
            return this.A00;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = C0RG.A00;
                }
            }
        }
        return A0B;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GLB) {
                GLB glb = (GLB) obj;
                if (!C24750yX.areEqual(this.A01, glb.A01) || A00() != glb.A00() || !C24750yX.areEqual(this.A02, glb.A02) || this.A07 != glb.A07 || this.A08 != glb.A08 || this.A09 != glb.A09 || this.A0A != glb.A0A || !C24750yX.areEqual(this.A03, glb.A03) || !C24750yX.areEqual(this.A04, glb.A04) || !C24750yX.areEqual(this.A05, glb.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + AbstractC165647oU.A09(A00())), this.A07), this.A08), this.A09), this.A0A)) * 31));
    }
}
