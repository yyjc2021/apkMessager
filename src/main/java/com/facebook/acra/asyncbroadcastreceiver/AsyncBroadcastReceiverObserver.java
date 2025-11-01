package com.facebook.acra.asyncbroadcastreceiver;

import android.content.BroadcastReceiver;
import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class AsyncBroadcastReceiverObserver {
    public static final String ACTIVE_RECEIVERS = "active_receivers";
    public static final String ACTIVE_RECEIVERS_COUNT = "active_receivers_count";
    public static final String BROADCAST_UPTIME_MS = "broadcast_uptime_ms";
    public static final String CURRENT_UPTIME_MS = "current_uptime_ms";
    public static final String PENDING_RESULT = "pending_result";
    public static final String RECEIVER = "receiver";
    public static final String RECEIVER_CLASS = "receiver_class";
    public static final AsyncBroadcastReceiverObserver INSTANCE = new AsyncBroadcastReceiverObserver();
    public static final ConcurrentHashMap activeReceivers = new ConcurrentHashMap();

    @NeverInline
    public static final void finish(BroadcastReceiver.PendingResult pendingResult) {
        C24750yX.A0G(pendingResult, 0);
        activeReceivers.remove(pendingResult);
    }

    public static final void goAsync(BroadcastReceiver broadcastReceiver, BroadcastReceiver.PendingResult pendingResult) {
        C24750yX.A0G(broadcastReceiver, 0);
        C24750yX.A0G(pendingResult, 1);
        activeReceivers.put(pendingResult, INSTANCE.blame(broadcastReceiver, pendingResult));
    }

    private final JSONObject blame(BroadcastReceiver broadcastReceiver, BroadcastReceiver.PendingResult pendingResult) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BROADCAST_UPTIME_MS, SystemClock.uptimeMillis());
            jSONObject.put(RECEIVER_CLASS, broadcastReceiver.getClass());
            jSONObject.put(RECEIVER, broadcastReceiver.toString());
            jSONObject.put(PENDING_RESULT, pendingResult.toString());
            return jSONObject;
        } catch (JSONException e) {
            try {
                jSONObject.put("error", e.toString());
                return jSONObject;
            } catch (JSONException e2) {
                throw AnonymousClass001.A0U(e2);
            }
        }
    }

    public static final String blameActiveReceivers() throws JSONException {
        ConcurrentHashMap concurrentHashMap = activeReceivers;
        if (concurrentHashMap.isEmpty()) {
            return null;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put(CURRENT_UPTIME_MS, SystemClock.uptimeMillis());
            jSONObjectA15.put(ACTIVE_RECEIVERS_COUNT, concurrentHashMap.size());
            JSONArray jSONArray = new JSONArray();
            Iterator itA11 = AnonymousClass001.A11(concurrentHashMap);
            while (itA11.hasNext()) {
                jSONArray.put(itA11.next());
            }
            jSONObjectA15.put(ACTIVE_RECEIVERS, jSONArray);
            return jSONObjectA15.toString();
        } catch (JSONException e) {
            return e.toString();
        }
    }

    public static final void clear() {
        activeReceivers.clear();
    }
}
