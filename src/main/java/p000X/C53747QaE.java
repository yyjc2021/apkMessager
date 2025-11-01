package p000X;

import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QaE */
/* loaded from: classes10.dex */
public final class C53747QaE {
    public static final C53747QaE A02;
    public static final C53747QaE A03;
    public static final C53747QaE A04;
    public static final List A05;
    public static final C53747QaE A06;
    public static final C53747QaE A07;
    public int A00;
    public String A01;

    static {
        C53747QaE c53747QaEA00 = A00("Success", 4096);
        A04 = c53747QaEA00;
        C53747QaE c53747QaEA002 = A00("Failure", 4097);
        A06 = c53747QaEA002;
        C53747QaE c53747QaEA003 = A00("NotSupported", 4098);
        A07 = c53747QaEA003;
        C53747QaE c53747QaEA004 = A00("InvalidIdentifier", 4160);
        A02 = c53747QaEA004;
        C53747QaE c53747QaEA005 = A00("InvalidSignature", 4161);
        A03 = c53747QaEA005;
        A05 = AbstractC16250gj.A1H(c53747QaEA00, c53747QaEA002, c53747QaEA003, c53747QaEA005, c53747QaEA004);
    }

    public static C53747QaE A00(String str, int i) {
        C53747QaE c53747QaE = new C53747QaE();
        c53747QaE.A00 = i;
        c53747QaE.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53747QaE;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53747QaE) {
                C53747QaE c53747QaE = (C53747QaE) obj;
                if (this.A00 != c53747QaE.A00 || !C24750yX.areEqual(this.A01, c53747QaE.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, this.A00 * 31);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("Error(0x", AbstractC93744aC.A0v("%04x", Arrays.copyOf(AnonymousClass001.A1Z(this.A00), 1)), ": ", this.A01, ')');
    }
}
