package p000X;

import android.os.Bundle;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABUnifiedEvent;
import com.facebook.privacy.zone.policy.ZonePolicy;

/* renamed from: X.NgT, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49097NgT implements OZQ {
    public static final Bundle A03 = C18N.A0G();
    public final NOT A00;
    public final InterfaceC17960lN A01;
    public final String A02;

    public C49097NgT(NOT not, String str) {
        C24750yX.A0G(not, 1);
        this.A00 = not;
        this.A02 = str;
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A01 = c17980lP;
    }

    @Override // p000X.OZQ
    public void Ber(IABEvent iABEvent) {
        this.A00.A04(A03, iABEvent, ZonePolicy.A03);
    }

    @Override // p000X.OZQ
    public void Bex(MJR mjr, Integer num) {
        C24750yX.A0I(mjr, num);
        long jNow = this.A01.now();
        Ber(new IABUnifiedEvent(null, mjr, num, this.A02, null, null, C17700kr.A00, jNow, jNow));
    }
}
