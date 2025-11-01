package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GBc {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public F4E A0A;
    public ListenableFuture A0B;
    public HashMap A0C;
    public HashMap A0D;
    public HashMap A0E;

    public static final void A00(GBc gBc, String str) {
        F4E f4e = gBc.A0A;
        ReachabilitySettingsData reachabilitySettingsData = ReachabilitySettingsData.A03;
        Integer num = C0RG.A0C;
        C24750yX.A0I(reachabilitySettingsData, num);
        if (!reachabilitySettingsData.equals(reachabilitySettingsData)) {
            f4e.A04 = reachabilitySettingsData;
        }
        f4e.A05 = num;
        f4e.A1d();
        C273418w.A0G(gBc.A06);
        FbUserSession fbUserSession = gBc.A01;
        Bundle bundle = f4e.mArguments;
        C9ZN c9zn = (C9ZN) (bundle != null ? bundle.getSerializable("entry_point") : null);
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "messenger_interop_reachability_settings_client_view");
        if (c62112rgA0A.isSampled()) {
            if (str != null && str.length() != 0) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("message", str);
                c62112rgA0A.A6Z("error", mapA0w);
            }
            c62112rgA0A.A5q(c9zn, "entry_point");
            c62112rgA0A.Beo();
        }
    }

    public void A01() {
        AbstractC22356AkH.A1W(this.A0B);
        C2AH c2ahA01 = ((GJn) C273418w.A0D(this.A07)).A01(this.A00, this.A01);
        this.A0B = c2ahA01;
        C273418w.A0J(this.A09, new H8D(this, 3), c2ahA01);
    }
}
