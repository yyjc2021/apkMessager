package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.Iad, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38823Iad extends GSH {
    public final C0M4 A01 = ECG.A0C();
    public final C0M4 A02 = C271818c.A00(16431);
    public final InterfaceC17960lN A00 = ECH.A09();
    public final AbstractC40987JaH A03 = (AbstractC40987JaH) C272118f.A01(132864);

    @NeverInline
    public C38823Iad() {
    }

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        SettableFuture settableFutureA02;
        InterfaceC878647k kjd;
        String strA00;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("location_mode", "START_LIVE_LOCATION_ONE_TO_ONE");
            if ("STOP_LIVE_LOCATION_ONE_TO_ONE".equals(strOptString)) {
                String strOptString2 = jSONObject.optString("recipient_id");
                if (!TextUtils.isEmpty(strOptString2)) {
                    settableFutureA02 = ECH.A0T(fbUserSession).A02(context, strOptString2);
                    kjd = new KJC(fbUserSession, this, strOptString2, 1);
                    return ECI.A0n(this.A01, kjd, settableFutureA02);
                }
                strA00 = "Recipient ID is empty or null for STOP action";
                C18960nH.A0E("ShareLocationRequestHandler", strA00);
            } else if ("START_LIVE_LOCATION_ONE_TO_ONE".equals(strOptString)) {
                String strOptString3 = jSONObject.optString("recipient_id");
                if (!TextUtils.isEmpty(strOptString3)) {
                    int iOptInt = jSONObject.optInt("duration_minutes", 60);
                    settableFutureA02 = ECH.A0T(fbUserSession).A02(context, strOptString3);
                    kjd = new KJD(context, fbUserSession, this, strOptString3, iOptInt);
                    return ECI.A0n(this.A01, kjd, settableFutureA02);
                }
                strA00 = ECE.A00(374);
                C18960nH.A0E("ShareLocationRequestHandler", strA00);
            } else {
                C18960nH.A0N("ShareLocationRequestHandler", "Unknown location sharing mode: ", strOptString);
            }
        }
        return GSH.A01();
    }
}
