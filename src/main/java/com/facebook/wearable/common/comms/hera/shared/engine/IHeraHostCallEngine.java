package com.facebook.wearable.common.comms.hera.shared.engine;

import android.content.Context;
import com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraApi;
import kotlin.jvm.functions.Function2;
import p000X.C0Es;
import p000X.C0WF;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12090Wz;

/* loaded from: classes10.dex */
public interface IHeraHostCallEngine extends IHeraCallEngine {

    public abstract class DefaultImpls {
        public static Function2 getImmediateStateFlowChangeCallback(IHeraHostCallEngine iHeraHostCallEngine) {
            return null;
        }

        public static C0WF getStateFlowOpt(IHeraHostCallEngine iHeraHostCallEngine) {
            return iHeraHostCallEngine.getStateFlow();
        }

        public static InterfaceC12090Wz getStateFlowOptNonConflated(IHeraHostCallEngine iHeraHostCallEngine) {
            return iHeraHostCallEngine.getStateFlowOpt();
        }

        public static Object init(IHeraHostCallEngine iHeraHostCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
            return C0Es.A00;
        }

        public static Object reset(IHeraHostCallEngine iHeraHostCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
            return C0Es.A00;
        }

        public static void setImmediateStateFlowChangeCallback(IHeraHostCallEngine iHeraHostCallEngine, Function2 function2) {
        }
    }

    Context getActivityContext();

    ILifecycleObserver.LifecycleListener getAppLifecycleListener();

    FeatureCameraApi getCameraApi();

    IRemoteRtcEndpoint getConnection();

    String getCurrentCallId();

    void setActivityContext(Context context);
}
