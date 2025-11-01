package p000X;

import android.os.Bundle;
import com.facebook.iabeventlogging.model.IABHistoryInteractionEvent;
import com.facebook.privacy.zone.policy.ZonePolicy;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.MzT, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48333MzT {
    public final NOT A00;
    public final InterfaceC17960lN A01;
    public final String A02;

    @NeverInline
    public C48333MzT(NOT not, String str) {
        C24750yX.A0G(str, 2);
        this.A00 = not;
        this.A02 = str;
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A01 = c17980lP;
    }

    public final void A00(Integer num) {
        C24750yX.A0G(num, 0);
        long jNow = this.A01.now();
        IABHistoryInteractionEvent iABHistoryInteractionEvent = new IABHistoryInteractionEvent(MJe.A0F, this.A02, jNow, jNow);
        iABHistoryInteractionEvent.A00 = num;
        iABHistoryInteractionEvent.A01 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        new Bundle();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("Tracking.ENABLED", true);
        this.A00.A04(new Bundle(bundleA0G), iABHistoryInteractionEvent, ZonePolicy.A03);
    }
}
