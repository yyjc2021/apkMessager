package p000X;

import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lpx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46091Lpx extends C0JW {
    public static final C46091Lpx A02;
    public ZonePolicy A00;
    public String A01;

    static {
        ZonePolicy zonePolicy = ZonePolicy.A03;
        C46091Lpx c46091Lpx = new C46091Lpx();
        c46091Lpx.A00 = zonePolicy;
        c46091Lpx.A01 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c46091Lpx;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46091Lpx) {
                C46091Lpx c46091Lpx = (C46091Lpx) obj;
                if (this.A00 != c46091Lpx.A00 || !C24750yX.areEqual(this.A01, c46091Lpx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A06(this.A00));
    }
}
