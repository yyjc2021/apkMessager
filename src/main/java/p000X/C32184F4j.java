package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.location.platform.api.Location;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import org.json.JSONObject;

/* renamed from: X.F4j */
/* loaded from: classes7.dex */
public final class C32184F4j extends GSH {
    public final C0M4 A01 = ECG.A0C();
    public final InterfaceC17960lN A00 = ECH.A09();

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        String str;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("recipient_id");
            if (TextUtils.isEmpty(strOptString)) {
                str = "Recipient ID is empty or null";
            } else {
                double dOptDouble = jSONObject.optDouble(Location.LATITUDE, 0.0d);
                double dOptDouble2 = jSONObject.optDouble("longitude", 0.0d);
                if (dOptDouble != 0.0d || dOptDouble2 != 0.0d) {
                    SettableFuture settableFutureA02 = ECH.A0T(fbUserSession).A02(context, strOptString);
                    return ECI.A0n(this.A01, new C35932H7w(context, fbUserSession, this, strOptString, dOptDouble, dOptDouble2), settableFutureA02);
                }
                str = "Invalid latitude/longitude coordinates";
            }
            C18960nH.A0E("ShareCurrentPinnedLocationRequestHandler", str);
        }
        return GSH.A01();
    }
}
