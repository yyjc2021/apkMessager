package com.facebook.rtcactivity;

import com.facebook.expression.activities.effect.EffectActivity;
import com.facebook.rtcactivity.common.RtcActivityFeatureSetNative;
import com.facebook.rtcactivity.common.RtcActivityStartCallbackNative;
import com.facebook.rtcactivity.common.RtcActivityStartCode;
import com.facebook.rtcactivity.common.RtcActivityStartResponseCallback;
import com.facebook.rtcactivity.common.RtcRequestedActivitySession;
import com.facebook.rtcactivity.interfaces.RtcActivityType;
import com.facebook.rtcactivity.interfaces.Version;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Map;
import p000X.AUL;
import p000X.AUM;
import p000X.AVO;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.InterfaceC22024AeM;
import p000X.RunnableC21542AQs;
import p000X.RunnableC21595ASt;

/* loaded from: classes5.dex */
public abstract class RtcActivity {
    public final String mActivityId;
    public final Map mActivityParams;
    public final String mInitiatorUserId;
    public InterfaceC22024AeM mListener;
    public RtcActivityStartCallbackNative mNativeCallback;

    public RtcActivity(String str, String str2, Map map) {
        this.mInitiatorUserId = str;
        this.mActivityId = str2;
        this.mActivityParams = map == null ? AnonymousClass001.A0w() : map;
    }

    public abstract void finish();

    public final String getActivityId() {
        return this.mActivityId;
    }

    public final Map getActivityParams() {
        return this.mActivityParams;
    }

    public final String getInitiatorUserId() {
        return this.mInitiatorUserId;
    }

    public Map getStartResponseParams() {
        return AnonymousClass001.A0w();
    }

    public abstract Iterable getSupportedFeatures();

    public final Iterable getSupportedFeaturesInternal() {
        return new SingletonImmutableSet("SessionWithMaster");
    }

    public abstract RtcActivityType getType();

    public String getTypeInternal() {
        return "effect";
    }

    public abstract Version getVersion();

    public final Version getVersionInternal() {
        return new Version(1, 0);
    }

    public abstract void initParticipants(ImmutableMap immutableMap);

    public void onAbortTimerFiredInternal(RtcRequestedActivitySession rtcRequestedActivitySession, RtcActivityStartResponseCallback rtcActivityStartResponseCallback) {
        C18N.A14(((EffectActivity) this).A03).execute(new AUM(this, rtcActivityStartResponseCallback, rtcRequestedActivitySession));
    }

    public final void onActivityAbortedInternal() {
        C18N.A14(((EffectActivity) this).A03).execute(new RunnableC21542AQs(this));
    }

    public abstract void onParticipantsChanged(ImmutableMap immutableMap);

    public final void onReceivedActivityDataMessageFromPeerInternal(String str, byte[] bArr) {
        C18N.A14(((EffectActivity) this).A03).execute(new RunnableC21595ASt(this, bArr));
    }

    public final void onReceivedStartResponseFromPeerInternal(String str, RtcActivityStartCode rtcActivityStartCode, RtcRequestedActivitySession rtcRequestedActivitySession, RtcActivityStartResponseCallback rtcActivityStartResponseCallback, String str2) {
        C18N.A14(((EffectActivity) this).A03).execute(new AVO(this, rtcActivityStartCode, rtcActivityStartResponseCallback, rtcRequestedActivitySession, str, str2));
    }

    public final void startInternal(RtcActivityStartCallbackNative rtcActivityStartCallbackNative, RtcActivityFeatureSetNative rtcActivityFeatureSetNative) {
        this.mNativeCallback = rtcActivityStartCallbackNative;
        C18N.A14(((EffectActivity) this).A03).execute(new AUL(this, rtcActivityFeatureSetNative, rtcActivityStartCallbackNative));
    }
}
