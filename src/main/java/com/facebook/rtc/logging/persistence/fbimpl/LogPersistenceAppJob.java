package com.facebook.rtc.logging.persistence.fbimpl;

import com.facebook.rsys.log.gen.CallSummaryInfo;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC09800Mt;

/* loaded from: classes4.dex */
public final class LogPersistenceAppJob {
    public final C273418w A00 = C273518x.A00(65725);
    public final C273418w A02 = C273518x.A00(65752);
    public final C273418w A01 = C273518x.A00(65663);

    public static final CallSummaryInfo.Builder A00(String str) {
        JSONObject jSONObjectA18 = C18N.A18(str);
        CallSummaryInfo.Builder builder = new CallSummaryInfo.Builder();
        builder.localCallId = jSONObjectA18.getString("localCallId");
        builder.sharedCallId = (String) A01("sharedCallId", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.systemTime = jSONObjectA18.getLong("systemTime");
        builder.steadyTime = jSONObjectA18.getLong("steadyTime");
        builder.callCreatedTime = jSONObjectA18.getLong("callCreatedTime");
        Class cls = Long.TYPE;
        builder.engineCreatedTime = (Long) A01("engineCreatedTime", AbstractC93734aB.A1G(cls), jSONObjectA18);
        builder.callAnsweredTime = jSONObjectA18.getLong("callAnsweredTime");
        builder.callConnectedTime = jSONObjectA18.getLong("callConnectedTime");
        builder.callEndedTime = jSONObjectA18.getLong("callEndedTime");
        builder.joinableCompleteTime = (Long) A01("joinableCompleteTime", AbstractC93734aB.A1G(cls), jSONObjectA18);
        builder.lastUpdatedTime = jSONObjectA18.getLong("lastUpdatedTime");
        builder.callTrigger = jSONObjectA18.getString("callTrigger");
        builder.isCaller = jSONObjectA18.getBoolean("isCaller");
        builder.peerId = (String) A01("peerId", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.endCallReason = (String) A01("endCallReason", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        Class cls2 = Boolean.TYPE;
        builder.remoteEnded = (Boolean) A01("remoteEnded", AbstractC93734aB.A1G(cls2), jSONObjectA18);
        builder.inviteRequestedVideo = (Boolean) A01("inviteRequestedVideo", AbstractC93734aB.A1G(cls2), jSONObjectA18);
        Class cls3 = Long.TYPE;
        builder.mediaGateBlockedFrameCount = (Long) A01("mediaGateBlockedFrameCount", AbstractC93734aB.A1G(cls3), jSONObjectA18);
        builder.videoEscalationStatus = (String) A01("videoEscalationStatus", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.localVideoDuration = (Long) A01("localVideoDuration", AbstractC93734aB.A1G(cls3), jSONObjectA18);
        builder.remoteVideoDuration = (Long) A01("remoteVideoDuration", AbstractC93734aB.A1G(cls3), jSONObjectA18);
        builder.batteryStartLevel = (Long) A01("batteryStartLevel", AbstractC93734aB.A1G(cls3), jSONObjectA18);
        builder.batteryEndLevel = (Long) A01("batteryEndLevel", AbstractC93734aB.A1G(cls3), jSONObjectA18);
        Class cls4 = Boolean.TYPE;
        builder.wasDeviceCharged = (Boolean) A01("wasDeviceCharged", AbstractC93734aB.A1G(cls4), jSONObjectA18);
        builder.joiningContext = (String) A01("joiningContext", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.webDeviceId = (String) A01("webDeviceId", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.endCallSubreason = (String) A01("endCallSubreason", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.coldStartReason = (String) A01("coldStartReason", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.isConnectedEnd = (Boolean) A01("isConnectedEnd", AbstractC93734aB.A1G(cls4), jSONObjectA18);
        Class cls5 = Long.TYPE;
        builder.deviceShutdownTime = (Long) A01("deviceShutdownTime", AbstractC93734aB.A1G(cls5), jSONObjectA18);
        builder.maxConcurrentConnectedParticipant = (Long) A01("maxConcurrentConnectedParticipant", AbstractC93734aB.A1G(cls5), jSONObjectA18);
        builder.rtcActorId = (Long) A01("rtcActorId", AbstractC93734aB.A1G(cls5), jSONObjectA18);
        builder.autoRejoinCount = (Long) A01("autoRejoinCount", AbstractC93734aB.A1G(cls5), jSONObjectA18);
        builder.joinMode = (String) A01("joinMode", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.autoRejoinSuccessfulCount = (Long) A01("autoRejoinSuccessfulCount", AbstractC93734aB.A1G(cls5), jSONObjectA18);
        builder.webrtcVersion = (String) A01("webrtcVersion", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.clientSessionId = (String) A01("clientSessionId", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.endCallAppState = (String) A01("endCallAppState", AbstractC93734aB.A1G(String.class), jSONObjectA18);
        builder.isAutomation = (Boolean) A01("isAutomation", AbstractC93734aB.A1G(cls4), jSONObjectA18);
        builder.signalingProtocol = (Long) A01("signalingProtocol", AbstractC93734aB.A1G(cls5), jSONObjectA18);
        builder.wearableAudioEnabled = (Boolean) A01("wearableAudioEnabled", AbstractC93734aB.A1G(cls4), jSONObjectA18);
        builder.wearableVideoEnabled = (Boolean) A01("wearableVideoEnabled", AbstractC93734aB.A1G(cls4), jSONObjectA18);
        return builder;
    }

    public static final Object A01(String str, InterfaceC09800Mt interfaceC09800Mt, JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(str)) {
            return null;
        }
        if (AbstractC93744aC.A1U(Long.TYPE, interfaceC09800Mt)) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        if (!AbstractC93744aC.A1U(ArrayList.class, interfaceC09800Mt)) {
            return jSONObject.get(str);
        }
        JSONArray jSONArray = jSONObject.getJSONArray(str);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayListA0t.add(jSONArray.getString(i));
        }
        return arrayListA0t;
    }
}
