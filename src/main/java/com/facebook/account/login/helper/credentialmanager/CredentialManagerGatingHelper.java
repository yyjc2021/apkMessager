package com.facebook.account.login.helper.credentialmanager;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicLong;
import p000X.AbstractC165607oQ;
import p000X.C072509z;
import p000X.C0Js;
import p000X.C0K8;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1Ed;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C44955LEa;
import p000X.ECG;
import p000X.MJG;

/* loaded from: classes9.dex */
public final class CredentialManagerGatingHelper {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(CredentialManagerGatingHelper.class, "offlineExperimentAccessor", "getOfflineExperimentAccessor()Lcom/facebook/offlineexperiment/OfflineExperimentAccessor;"), new C072509z(CredentialManagerGatingHelper.class, "sessionlessMobileConfig", "getSessionlessMobileConfig()Lcom/facebook/mobileconfig/factory/module/SessionlessMetaConfig;"), new C072509z(CredentialManagerGatingHelper.class, "monotonicClock", "getMonotonicClock()Lcom/facebook/common/time/MonotonicClock;")};
    public final C273418w offlineExperimentAccessor$delegate = C273318u.A00(131282);
    public final C273418w sessionlessMobileConfig$delegate = ECG.A0M();
    public final C273418w monotonicClock$delegate = AbstractC165607oQ.A0P();
    public final AtomicLong lastTimeMs = new AtomicLong();

    private final C0Js getMonotonicClock() {
        return (C0Js) C273418w.A0D(this.monotonicClock$delegate);
    }

    private final C44955LEa getOfflineExperimentAccessor() {
        return (C44955LEa) C273418w.A0D(this.offlineExperimentAccessor$delegate);
    }

    private final C1Ed getSessionlessMobileConfig() {
        return (C1Ed) C273418w.A0D(this.sessionlessMobileConfig$delegate);
    }

    public final boolean isInCredentialManagerHoldoutFB4A(FbUserSession fbUserSession) {
        return getOfflineExperimentAccessor().A03(MJG.A0L, true) == 1;
    }

    @NeverInline
    public final boolean isInCredentialManagerHoldoutM4A() {
        return getOfflineExperimentAccessor().A03(MJG.A0R, true) == 1;
    }

    public final boolean isInCredentialManagerUpsellInLoginTestGroup(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (isInCredentialManagerHoldoutFB4A(fbUserSession)) {
            return false;
        }
        return C18N.A1X(C1CO.A03(), 72340636677707397L);
    }

    @NeverInline
    public final boolean shouldDebounce() {
        long jNow = getMonotonicClock().now();
        if (jNow - this.lastTimeMs.get() < 1000) {
            return true;
        }
        this.lastTimeMs.set(jNow);
        return false;
    }
}
