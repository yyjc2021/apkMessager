package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.2Da, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Da {
    public static final C2Da A02 = new C2Da(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, null);
    public final String A00;
    public final String A01;

    public C2Da(String str, String str2) {
        this.A01 = str;
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2Da) {
                C2Da c2Da = (C2Da) obj;
                if (!C24750yX.areEqual(this.A01, c2Da.A01) || !C24750yX.areEqual(this.A00, c2Da.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.A01.hashCode() * 31;
        String str = this.A00;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return this.A01;
    }
}
