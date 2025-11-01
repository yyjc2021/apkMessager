package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BSS extends C0JW {
    public ImmutableList A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public BSS() {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 3);
        this.A03 = true;
        this.A04 = false;
        this.A01 = c17700kr;
        this.A00 = null;
        this.A05 = false;
        this.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final BSS A00(ImmutableList immutableList, List list, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(list, 2);
        BSS bss = new BSS();
        bss.A03 = z;
        bss.A04 = z2;
        bss.A01 = list;
        bss.A00 = immutableList;
        bss.A05 = z3;
        bss.A02 = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bss;
    }

    public static boolean A01(BSS bss, Object obj, C0WC c0wc, boolean z, boolean z2) {
        return c0wc.AH4(obj, A00(bss.A00, bss.A01, z, z2, bss.A05, bss.A02));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BSS) {
                BSS bss = (BSS) obj;
                if (this.A03 != bss.A03 || this.A04 != bss.A04 || !C24750yX.areEqual(this.A01, bss.A01) || !C24750yX.areEqual(this.A00, bss.A00) || this.A05 != bss.A05 || this.A02 != bss.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A04)) + AnonymousClass001.A00(this.A00)) * 31, this.A05), this.A02);
    }
}
