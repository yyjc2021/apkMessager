package com.facebook.tigon.nativeservice.authed;

import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.nativeservice.common.NativePlatformContextHolder;
import java.util.concurrent.Callable;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C16130gX;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C58792kd;

/* loaded from: classes2.dex */
public class NativeAuthedTigonServiceHolder extends TigonServiceHolder {
    public static final C58792kd Companion = new C58792kd();
    public final boolean isServiceHolderInitAuthTokenEmpty;

    static {
        C20050pB.loadLibrary("fb");
        C20050pB.loadLibrary("tigonnativeservice");
        C20050pB.loadLibrary("tigonnativeauthedservice");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAuthedTigonServiceHolder(String str, Callable callable, Callable callable2) throws Exception {
        super(null);
        C24750yX.A0G(str, 1);
        this.isServiceHolderInitAuthTokenEmpty = true;
        C16130gX c16130gX = C16130gX.A0M;
        if (c16130gX != null) {
            c16130gX.A03("InjectTigonServiceHolder", callable);
            c16130gX.A03("InjectNativePlatformContextHolder", callable2);
        }
        try {
            Object objCall = callable.call();
            if (objCall == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) objCall;
            Object objCall2 = callable2.call();
            if (objCall2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            NativePlatformContextHolder nativePlatformContextHolder = (NativePlatformContextHolder) objCall2;
            C02M.A05("NativeAuthedTigonServiceHolder.tracedInitHybrid", 2145990962);
            try {
                HybridData hybridDataInitHybrid = initHybrid(tigonServiceHolder, nativePlatformContextHolder, str);
                C02M.A00(-1999938981);
                this.mHybridData = hybridDataInitHybrid;
            } catch (Throwable th) {
                C02M.A00(-360614915);
                throw th;
            }
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    private final native HybridData initHybrid(TigonServiceHolder tigonServiceHolder, NativePlatformContextHolder nativePlatformContextHolder, String str);

    public void broadcastInvalidToken(String str, String str2, String str3) {
        C18960nH.A0F("NativeAuthedTigonServiceHolder", "Encountered invalid access token");
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public String generateBugReport() {
        return "Unsupported.";
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public boolean setInAppProxyHostAndPort(String str, int i, String str2) {
        return false;
    }

    @Override // com.facebook.tigon.iface.TigonServiceHolder
    public void setSystemProxyHostAndPort(String str, int i) {
    }
}
