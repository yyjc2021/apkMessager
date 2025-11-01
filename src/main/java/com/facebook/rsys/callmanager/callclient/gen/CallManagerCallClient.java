package com.facebook.rsys.callmanager.callclient.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.msys.mci.Execution;
import com.facebook.rsys.callintent.gen.CallIntentCreationResult;
import com.facebook.rsys.callintent.gen.CallIntentFactoryListener;
import com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback;
import com.facebook.rsys.callmanager.callintentcommon.gen.InitCallConfig;
import com.facebook.rsys.callmanager.callintentcommon.gen.RejectCallParams;
import com.facebook.rsys.callmanager.gen.CallManagerClient;
import com.facebook.rsys.callmanager.gen.CallManagerConfig;
import com.facebook.rsys.callmanager.gen.UnregisterCallback;
import com.facebook.rsys.callmanager.gen.UserContext;
import com.facebook.rsys.devxagent.gen.DevXAgentApi;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallApi;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.filelogging.gen.LogFile;
import com.facebook.rsys.outgoingcallconfig.gen.OutgoingCallConfig;
import com.facebook.rsys.util.future.RsysFuture;
import com.facebook.simplejni.NativeHolder;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import p000X.AbstractC177318Sy;
import p000X.C187158rI;
import p000X.C191458zp;
import p000X.C20050pB;
import p000X.C8RY;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class CallManagerCallClient {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(17);

    public final class CProxy extends CallManagerCallClient {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            if (AbstractC177318Sy.A00) {
                return;
            }
            Execution.initialize();
            C20050pB.loadLibrary("jniperflogger");
            if (C8RY.A00().A01()) {
                C20050pB.loadLibrary("rsyscallmanagercallclientjniStaging");
            } else {
                C20050pB.loadLibrary("rsyscallmanagercallclientjniLatest");
            }
            AbstractC177318Sy.A00 = true;
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native CallManagerCallClient createCallManager(CallManagerConfig callManagerConfig, CallManagerClient callManagerClient, CallManagerCallClientCallbacks callManagerCallClientCallbacks, DevXAgentApi devXAgentApi);

        public static native CallManagerCallClient createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        private native void unregisterUserAsync(String str, String str2, RsysFuture rsysFuture, TaskExecutor taskExecutor);

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public native CallIntentCreationResult createCallIntent(OutgoingCallConfig outgoingCallConfig);

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public native LogFile createLogFileForCall(int i, String str);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof CallManagerCallClient)) {
                return false;
            }
            return nativeEquals(obj);
        }

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public native DevXAgentCallApi getDevXAgentCallApi();

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public native ArrayList getRecentLogFiles(int i, int i2);

        public native int hashCode();

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public native void initCall(InitCallConfig initCallConfig, InitCallCallback initCallCallback);

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public native void registerUser(UserContext userContext, CallIntentFactoryListener callIntentFactoryListener);

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public native void rejectCall(RejectCallParams rejectCallParams);

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public native void unregisterUser(String str, String str2, UnregisterCallback unregisterCallback);

        @Override // com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient
        public ListenableFuture unregisterUserAsync(String str, String str2) {
            RsysFuture rsysFuture = new RsysFuture();
            unregisterUserAsync(str, str2, rsysFuture, new C191458zp(2));
            return rsysFuture;
        }
    }

    public abstract CallIntentCreationResult createCallIntent(OutgoingCallConfig outgoingCallConfig);

    public abstract LogFile createLogFileForCall(int i, String str);

    public abstract DevXAgentCallApi getDevXAgentCallApi();

    public abstract ArrayList getRecentLogFiles(int i, int i2);

    public abstract void initCall(InitCallConfig initCallConfig, InitCallCallback initCallCallback);

    public abstract void registerUser(UserContext userContext, CallIntentFactoryListener callIntentFactoryListener);

    public abstract void rejectCall(RejectCallParams rejectCallParams);

    public abstract void unregisterUser(String str, String str2, UnregisterCallback unregisterCallback);

    public abstract ListenableFuture unregisterUserAsync(String str, String str2);
}
