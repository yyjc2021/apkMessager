package p000X;

import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRC extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public String A04;
    public ArrayList A05;

    public BRC() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A02 = -1;
        this.A01 = -1;
        this.A00 = -1;
        this.A03 = -1;
        this.A05 = arrayListA0t;
        this.A04 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRC) {
                BRC brc = (BRC) obj;
                if (this.A02 != brc.A02 || this.A01 != brc.A01 || this.A00 != brc.A00 || this.A03 != brc.A03 || !C24750yX.areEqual(this.A05, brc.A05) || !C24750yX.areEqual(this.A04, brc.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A04, AnonymousClass002.A03(this.A05, ((((((this.A02 * 31) + this.A01) * 31) + this.A00) * 31) + this.A03) * 31));
    }
}
