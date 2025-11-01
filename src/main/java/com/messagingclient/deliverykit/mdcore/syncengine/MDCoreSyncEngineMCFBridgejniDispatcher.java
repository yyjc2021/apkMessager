package com.messagingclient.deliverykit.mdcore.syncengine;

import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.mcftypeholder.McfTypeHolder;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class MDCoreSyncEngineMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("MDCoreSyncEngineMCFBridgejni");
    }

    public static native void MDCoreSyncEngineAccountSessionDatabaseUploadHelperNative(AccountSession accountSession, McfTypeHolder mcfTypeHolder);

    public static native McfTypeHolder MDCoreSyncEngineCreateNative(AccountSession accountSession, McfTypeHolder mcfTypeHolder, int i, MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineRequestCallback mDCoreSyncEngineRequestCallback, MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveDeltaCallback mDCoreSyncEngineDidReceiveDeltaCallback, MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveResnapshotCallback mDCoreSyncEngineDidReceiveResnapshotCallback, MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisSubscribeCallback mDCoreSyncEngineDidIrisSubscribeCallback, MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisUnsubscribeCallback mDCoreSyncEngineDidIrisUnsubscribeCallback, MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineFatalErrorHandler mDCoreSyncEngineFatalErrorHandler, MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineShouldExecuteSyncCallback mDCoreSyncEngineShouldExecuteSyncCallback, Object obj, Object obj2, boolean z);

    public static native int MDCoreSyncEngineDatabaseUploadHelperNative(SqliteHolder sqliteHolder, McfTypeHolder mcfTypeHolder);

    public static native boolean MDCoreSyncEngineDidIrisSubscribeNative(McfTypeHolder mcfTypeHolder, int i, long j, long j2);

    public static native boolean MDCoreSyncEngineDidReceiveDeltaNative(McfTypeHolder mcfTypeHolder, int i, byte[] bArr);

    public static native boolean MDCoreSyncEngineDidReceiveResnapshotNative(McfTypeHolder mcfTypeHolder, int i, int i2, String str);

    public static native void MDCoreSyncEngineExecuteHighSignalSyncNative(McfTypeHolder mcfTypeHolder);

    public static native void MDCoreSyncEngineExecuteSyncNative(McfTypeHolder mcfTypeHolder, Number number, String str, boolean z, Number number2);

    public static native int MDCoreSyncEngineGetStateNative(McfTypeHolder mcfTypeHolder);

    public static native boolean MDCoreSyncEngineIsValidNative(McfTypeHolder mcfTypeHolder);

    public static native void MDCoreSyncEngineOpenAndConfigureNative(McfTypeHolder mcfTypeHolder, AccountSession accountSession, boolean z);

    public static native void MDCoreSyncEngineUnsubscribeNative(McfTypeHolder mcfTypeHolder);

    public static native String MDCoreSyncSubscriptionReasonCreateStringNative(int i);
}
