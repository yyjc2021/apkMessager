package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.internalprefs.omnistore.preference.MessengerInternalOmnistoreCollectionInfoActivity;
import com.facebook.omnistore.Omnistore;
import com.facebook.omnistore.OmnistoreIOException;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class O8H implements Runnable {
    public static final String __redex_internal_original_name = "MessengerInternalOmnistoreCollectionInfoActivity$onActivityCreate$1";
    public final /* synthetic */ MessengerInternalOmnistoreCollectionInfoActivity A00;

    public O8H(MessengerInternalOmnistoreCollectionInfoActivity messengerInternalOmnistoreCollectionInfoActivity) {
        this.A00 = messengerInternalOmnistoreCollectionInfoActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[Catch: OmnistoreIOException | JSONException -> 0x0095, OmnistoreIOException | JSONException -> 0x0095, TryCatch #1 {OmnistoreIOException | JSONException -> 0x0095, blocks: (B:3:0x0003, B:5:0x0009, B:6:0x000c, B:8:0x0010, B:9:0x0012, B:16:0x0022, B:16:0x0022, B:21:0x003a, B:21:0x003a, B:23:0x004a, B:23:0x004a, B:24:0x0088, B:24:0x0088, B:26:0x008c, B:26:0x008c, B:19:0x0035, B:19:0x0035, B:20:0x0036, B:20:0x0036), top: B:33:0x0003 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws JSONException {
        JSONArray jSONArray;
        String debugInfo;
        try {
            MessengerInternalOmnistoreCollectionInfoActivity messengerInternalOmnistoreCollectionInfoActivity = this.A00;
            C1CI c1ci = messengerInternalOmnistoreCollectionInfoActivity.A01;
            if (c1ci != null) {
                c1ci.A00();
            }
            C59742nS c59742nS = messengerInternalOmnistoreCollectionInfoActivity.A02;
            if (c59742nS != null) {
                C58632jz c58632jz = c59742nS.A00;
                synchronized (c58632jz) {
                    Omnistore omnistoreA01 = C58632jz.A01(c58632jz);
                    debugInfo = omnistoreA01 == null ? null : omnistoreA01.getDebugInfo();
                }
                jSONArray = debugInfo != null ? C18N.A18(debugInfo).getJSONObject("subscription_info").getJSONArray("subscriptions") : AbstractC44810L6p.A12();
            }
            HashMap map = new HashMap(jSONArray.length());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString(C18M.A00(78));
                map.put(string, StringFormatUtil.formatStrLocaleSafe("name: %s\ngvid: %d\nSnapshot State: %s\nQueue State: %s\nObject Count: %d", string, Long.valueOf(jSONObject.getLong("globalVersionId")), jSONObject.getString("snapshotState"), jSONObject.getString("queueState"), Integer.valueOf(jSONObject.getInt("objectCount"))));
            }
            ExecutorService executorService = messengerInternalOmnistoreCollectionInfoActivity.A04;
            if (executorService != null) {
                executorService.execute(new OBV(messengerInternalOmnistoreCollectionInfoActivity, map));
            }
        } catch (OmnistoreIOException | JSONException e) {
            C18960nH.A09(MessengerInternalOmnistoreCollectionInfoActivity.class, "Execption updating omnistore debug info", e, new Object[0]);
        }
    }
}
