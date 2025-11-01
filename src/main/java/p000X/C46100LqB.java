package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import java.util.Map;

/* renamed from: X.LqB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46100LqB extends C0JW {
    public ContactValuesModel A00;
    public BSQ A01;
    public BSQ A02;
    public BSQ A03;
    public Long A04;
    public Long A05;
    public String A06;
    public String A07;
    public Map A08;
    public Map A09;
    public boolean A0A;

    public C46100LqB() {
        String strA0e = C18O.A0e();
        C08540Fu c08540FuA0E = C05A.A0E();
        C18O.A1P(strA0e, 1, c08540FuA0E);
        C24750yX.A0G(c08540FuA0E, 10);
        this.A06 = strA0e;
        this.A07 = null;
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
        this.A00 = null;
        this.A09 = c08540FuA0E;
        this.A04 = null;
        this.A05 = null;
        this.A08 = c08540FuA0E;
        this.A0A = false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46100LqB) {
                C46100LqB c46100LqB = (C46100LqB) obj;
                if (!C24750yX.areEqual(this.A06, c46100LqB.A06) || !C24750yX.areEqual(this.A07, c46100LqB.A07) || !C24750yX.areEqual(this.A01, c46100LqB.A01) || !C24750yX.areEqual(this.A03, c46100LqB.A03) || !C24750yX.areEqual(this.A02, c46100LqB.A02) || !C24750yX.areEqual(this.A00, c46100LqB.A00) || !C24750yX.areEqual(this.A09, c46100LqB.A09) || !C24750yX.areEqual(this.A04, c46100LqB.A04) || !C24750yX.areEqual(this.A05, c46100LqB.A05) || !C24750yX.areEqual(this.A08, c46100LqB.A08) || this.A0A != c46100LqB.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A08, (((AnonymousClass002.A03(this.A09, (((((((((AbstractC93734aB.A03(this.A06) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A05)) * 31), this.A0A);
    }
}
