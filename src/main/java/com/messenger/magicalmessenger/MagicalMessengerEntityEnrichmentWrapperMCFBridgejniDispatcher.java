package com.messenger.magicalmessenger;

import com.facebook.msys.mci.AccountSession;
import java.util.List;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class MagicalMessengerEntityEnrichmentWrapperMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("MagicalMessengerEntityEnrichmentWrapperMCFBridgejni");
    }

    public static native List CreateEntitiesNative(AccountSession accountSession, String str, List list, String str2, List list2);

    public static native void SetActiveThreadKeyNative(AccountSession accountSession, long j);
}
