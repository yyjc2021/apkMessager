package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CEW extends CUs {
    public Function0 A00;
    public Function1 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public CEW() {
        C29568Dul c29568Dul = C29568Dul.A00;
        C29010Dl0 c29010Dl0 = new C29010Dl0(0, null);
        super.A03 = false;
        super.A01 = false;
        super.A02 = false;
        super.A04 = false;
        super.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = false;
        this.A05 = false;
        this.A02 = false;
        this.A03 = false;
        this.A04 = false;
        this.A00 = c29568Dul;
        this.A01 = c29010Dl0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CEW) {
                CEW cew = (CEW) obj;
                if (this.A06 != cew.A06 || this.A05 != cew.A05 || this.A02 != cew.A02 || this.A03 != cew.A03 || this.A04 != cew.A04 || !C24750yX.areEqual(this.A00, cew.A00) || !C24750yX.areEqual(this.A01, cew.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A00, AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A06), this.A05), this.A02), this.A03) + AbstractC56782gY.A00()) * 31, this.A04)));
    }
}
