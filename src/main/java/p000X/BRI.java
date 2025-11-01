package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRI extends C0JW {
    public boolean A07 = false;
    public String A06 = null;
    public Uri A01 = null;
    public String A05 = null;
    public EnumC25990CMk A03 = null;
    public EnumC25989CMj A02 = null;
    public String A04 = null;
    public int A00 = 0;

    public BRI() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRI) {
                BRI bri = (BRI) obj;
                if (this.A07 != bri.A07 || !C24750yX.areEqual(this.A06, bri.A06) || !C24750yX.areEqual(this.A01, bri.A01) || !C24750yX.areEqual(this.A05, bri.A05) || this.A03 != bri.A03 || this.A02 != bri.A02 || !C24750yX.areEqual(this.A04, bri.A04) || this.A00 != bri.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((AbstractC93734aB.A06(this.A07) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A04(this.A04)) * 31) + this.A00;
    }
}
