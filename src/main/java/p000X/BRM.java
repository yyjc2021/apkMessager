package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRM extends C0JW {
    public C22381Akh A00;
    public BTE A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    public BRM() {
        C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        this.A04 = null;
        this.A02 = null;
        this.A06 = null;
        this.A08 = null;
        this.A07 = null;
        this.A03 = null;
        this.A05 = null;
        this.A00 = c22381Akh;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRM) {
                BRM brm = (BRM) obj;
                if (!C24750yX.areEqual(this.A04, brm.A04) || !C24750yX.areEqual(this.A02, brm.A02) || !C24750yX.areEqual(this.A06, brm.A06) || !C24750yX.areEqual(this.A08, brm.A08) || !C24750yX.areEqual(this.A07, brm.A07) || !C24750yX.areEqual(this.A03, brm.A03) || !C24750yX.areEqual(this.A05, brm.A05) || !C24750yX.areEqual(this.A00, brm.A00) || !C24750yX.areEqual(this.A01, brm.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, ((((((((((((C18P.A05(this.A04) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
