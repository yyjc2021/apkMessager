package com.facebook.rtcactivity;

import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.jni.HybridData;
import com.facebook.rtcactivity.RtcActivity;
import com.facebook.rtcactivity.RtcActivityCoordinatorImpl;
import com.facebook.rtcactivity.common.NativeActivityCoordinatorFactory;
import com.facebook.rtcactivity.common.NativeComponentFactory;
import com.facebook.rtcactivity.interfaces.DataSender;
import com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorCallback;
import com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorLogger;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AGY;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C20050pB;
import p000X.C271818c;
import p000X.C273518x;
import p000X.C4GG;
import p000X.C8MA;
import p000X.C8MC;
import p000X.EnumC198169Xw;
import p000X.HTL;
import p000X.RunnableC21597ASv;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public class RtcActivityCoordinatorImpl {
    public static final String TAG;
    public List mActivityCoordinatorEventListeners;
    public final RtcActivityCoordinatorCallback mCallback;
    public final FbUserSession mFbUserSession;
    public final HybridData mHybridData;
    public final ConcurrentHashMap mInitiatedActivities;
    public volatile ImmutableMap mParticipants;
    public final HashSet mPendingRemoteActivityIds;
    public final ConcurrentHashMap mRemoteActivities;
    public final HTL mUiThreadCallbackProvider;
    public final String mUserId;
    public final RtcActivityCoordinatorLogger mLogger = (RtcActivityCoordinatorLogger) AbstractC272018e.A05(69364);
    public final C0M4 mUiThreadExecutor = C271818c.A00(16398);

    static {
        C20050pB.loadLibrary("rtcactivity");
        TAG = "RtcActivityCoordinatorImpl";
    }

    /* JADX WARN: Finally extract failed */
    public RtcActivityCoordinatorImpl(RtcActivityCoordinatorCallback rtcActivityCoordinatorCallback, FbUserSession fbUserSession) {
        HTL htl = (HTL) AbstractC272018e.A05(669);
        this.mUiThreadCallbackProvider = htl;
        this.mFbUserSession = fbUserSession;
        this.mUserId = ((FbUserSessionImpl) fbUserSession).A02;
        AbstractC272018e.A0F(htl);
        try {
            AGY agy = new AGY();
            agy.A01 = rtcActivityCoordinatorCallback;
            agy.A00 = C273518x.A00(16398);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.mCallback = agy;
            this.mInitiatedActivities = new ConcurrentHashMap();
            this.mRemoteActivities = new ConcurrentHashMap();
            this.mPendingRemoteActivityIds = AnonymousClass001.A0x();
            this.mActivityCoordinatorEventListeners = AnonymousClass001.A0t();
            this.mHybridData = initHybrid();
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    private NativeComponentFactory getNativeCoordinatorFactory() {
        AbstractC272018e.A05(148318);
        DataSender dataSender = (DataSender) C1C7.A04(this.mFbUserSession, 67076);
        String str = this.mUserId;
        RtcActivityCoordinatorCallback rtcActivityCoordinatorCallback = this.mCallback;
        RtcActivityCoordinatorLogger rtcActivityCoordinatorLogger = this.mLogger;
        AbstractC93764aE.A13(str, rtcActivityCoordinatorCallback, dataSender);
        return new NativeActivityCoordinatorFactory(str, rtcActivityCoordinatorCallback, dataSender, rtcActivityCoordinatorLogger);
    }

    private native HybridData initHybrid();

    private void runOnUiThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            C18N.A14(this.mUiThreadExecutor).execute(runnable);
        }
    }

    public void acceptStartRequest(final RtcActivity rtcActivity, final Map map) {
        runOnUiThread(new Runnable() { // from class: X.AUN
            public static final String __redex_internal_original_name = "RtcActivityCoordinatorImpl$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                final RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl = this;
                final RtcActivity rtcActivity2 = rtcActivity;
                Map map2 = map;
                if (rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.contains(rtcActivity2.mActivityId)) {
                    rtcActivityCoordinatorImpl.mPendingRemoteActivityIds.remove(rtcActivity2.mActivityId);
                    rtcActivityCoordinatorImpl.mRemoteActivities.put(rtcActivity2.mActivityId, rtcActivity2);
                    rtcActivity2.mListener = new InterfaceC22024AeM() { // from class: X.AGT
                        @Override // p000X.InterfaceC22024AeM
                        public final void Bnt() {
                            rtcActivityCoordinatorImpl.m316x4ed33ad5(rtcActivity2);
                        }
                    };
                    rtcActivity2.initParticipants(rtcActivityCoordinatorImpl.mParticipants);
                    rtcActivityCoordinatorImpl.acceptStartRequestNative(rtcActivity2, map2);
                }
            }
        });
        runOnUiThread(new RunnableC21597ASv(EnumC198169Xw.ACCEPT_START_REQUEST, this));
    }

    public native void acceptStartRequestNative(RtcActivity rtcActivity, Map map);

    public native void declineStartRequestNative(String str, String str2);

    public native void finishActivityNative(String str);

    /* renamed from: lambda$acceptStartRequest$2$com-facebook-rtcactivity-RtcActivityCoordinatorImpl */
    public /* synthetic */ void m315xc1988954(RtcActivity rtcActivity) {
        finishActivityNative(rtcActivity.mActivityId);
        this.mRemoteActivities.remove(rtcActivity.mActivityId);
        rtcActivity.mListener = null;
        runOnUiThread(new RunnableC21597ASv(EnumC198169Xw.FINISHED, this));
    }

    /* renamed from: lambda$acceptStartRequest$3$com-facebook-rtcactivity-RtcActivityCoordinatorImpl */
    public /* synthetic */ void m316x4ed33ad5(final RtcActivity rtcActivity) {
        runOnUiThread(new Runnable() { // from class: X.ASw
            public static final String __redex_internal_original_name = "RtcActivityCoordinatorImpl$$ExternalSyntheticLambda6";

            @Override // java.lang.Runnable
            public final void run() {
                this.m315xc1988954(rtcActivity);
            }
        });
    }

    /* renamed from: lambda$requestStartActivity$0$com-facebook-rtcactivity-RtcActivityCoordinatorImpl */
    public /* synthetic */ void m317x6192b59f(RtcActivity rtcActivity) {
        finishActivityNative(rtcActivity.mActivityId);
        this.mInitiatedActivities.remove(rtcActivity.mActivityId);
        rtcActivity.mListener = null;
        runOnUiThread(new RunnableC21597ASv(EnumC198169Xw.FINISHED, this));
    }

    /* renamed from: lambda$requestStartActivity$1$com-facebook-rtcactivity-RtcActivityCoordinatorImpl */
    public /* synthetic */ void m318xeecd6720(final RtcActivity rtcActivity) {
        runOnUiThread(new Runnable() { // from class: X.ASu
            public static final String __redex_internal_original_name = "RtcActivityCoordinatorImpl$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                this.m317x6192b59f(rtcActivity);
            }
        });
    }

    public void onCallEnded() {
        runOnUiThread(new Runnable() { // from class: X.AQt
            public static final String __redex_internal_original_name = "RtcActivityCoordinatorImpl$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl = this.A00;
                Iterator itA11 = AnonymousClass001.A11(rtcActivityCoordinatorImpl.mInitiatedActivities);
                while (itA11.hasNext()) {
                    itA11.next();
                }
                rtcActivityCoordinatorImpl.mInitiatedActivities.clear();
                Iterator itA112 = AnonymousClass001.A11(rtcActivityCoordinatorImpl.mRemoteActivities);
                while (itA112.hasNext()) {
                    itA112.next();
                }
                rtcActivityCoordinatorImpl.mRemoteActivities.clear();
            }
        });
    }

    public native void onRawDataReceived(byte[] bArr);

    public native void requestCancelActivityStartNative(String str, String str2);

    public native void requestStartActivityNative(RtcActivity rtcActivity, Iterable iterable, int i);

    public void updateParticipants(ImmutableList immutableList) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C8MA c8ma = ((C8MC) it.next()).A03;
            builderA0O.put(c8ma.A03, c8ma);
        }
        final ImmutableMap immutableMapBuild = builderA0O.build();
        C4GG it2 = immutableMapBuild.values().iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        runOnUiThread(new Runnable() { // from class: X.919
            public static final String __redex_internal_original_name = "RtcActivityCoordinatorImpl$$ExternalSyntheticLambda7";

            @Override // java.lang.Runnable
            public final void run() {
                RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl = this.A00;
                ImmutableMap immutableMap = immutableMapBuild;
                rtcActivityCoordinatorImpl.mParticipants = immutableMap;
                Iterator itA11 = AnonymousClass001.A11(rtcActivityCoordinatorImpl.mInitiatedActivities);
                while (itA11.hasNext()) {
                    ((RtcActivity) itA11.next()).onParticipantsChanged(immutableMap);
                }
                Iterator itA112 = AnonymousClass001.A11(rtcActivityCoordinatorImpl.mRemoteActivities);
                while (itA112.hasNext()) {
                    ((RtcActivity) itA112.next()).onParticipantsChanged(immutableMap);
                }
            }
        });
    }
}
