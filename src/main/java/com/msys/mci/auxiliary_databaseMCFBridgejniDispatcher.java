package com.msys.mci;

import com.mcftypeholder.McfTypeHolder;
import com.msys.mci.Auxiliary_databaseMCFBridgeCallbacks;
import p000X.C20050pB;

/* loaded from: classes11.dex */
public class auxiliary_databaseMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("auxiliary_databaseMCFBridgejni");
    }

    public static native McfTypeHolder MCIAuxiliaryDatabasesConfigCreateWithValuesNative(Auxiliary_databaseMCFBridgeCallbacks.MCIAuxiliaryDatabasesActivationCallback mCIAuxiliaryDatabasesActivationCallback, int i, boolean z, int i2, boolean z2, int i3, boolean z3, int i4, int i5, boolean z4, int i6, int i7, boolean z5, int i8, int i9);

    public static native void MCIAuxiliaryDatabasesConfigSetCryptoDbExecutionContextNative(McfTypeHolder mcfTypeHolder, int i);
}
