package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.sync.analytics.FullRefreshReason;

/* loaded from: classes7.dex */
public final class GCI {
    public final C96544ff A00;
    public final InterfaceC12750aj A01;

    public GCI() {
        C96544ff c96544ff = (C96544ff) C272118f.A01(49570);
        EGU eguA00 = EGU.A00(this, 25);
        this.A00 = c96544ff;
        this.A01 = eguA00;
    }

    public Bundle A00(FbUserSession fbUserSession, FullRefreshReason fullRefreshReason) {
        GE5 ge5 = (GE5) C1C7.A04(fbUserSession, 100363);
        C96544ff c96544ff = this.A00;
        String strA01 = ge5.A01(AbstractC101554oX.A08);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("fullRefreshReason", fullRefreshReason);
        bundleA0G.putString("syncTokenToReplace", strA01);
        bundleA0G.putLong(AbstractC93724aA.A00(436), c96544ff.A00.incrementAndGet());
        return bundleA0G;
    }

    public Long A01(C35846H4k c35846H4k) {
        Long l = c35846H4k.queueEntityId;
        return l == null ? C18O.A0c(((ViewerContext) this.A01.get()).mUserId) : l;
    }
}
