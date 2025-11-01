package com.facebook.messenger.plugins.mciappexperimentsplugin;

import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;

/* loaded from: classes2.dex */
public abstract class Sessionless {
    public MessengerSessionlessMCPContext mSessionlessAppContext;

    public Sessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        this.mSessionlessAppContext = messengerSessionlessMCPContext;
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForEchoInitializationJNI */
    private boolean m142xdc450f57() {
        return mo123x33cc716e();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForMailboxThreadThemeLoadJNI */
    private boolean m143xd27bce6b() {
        return mo124xa1002ada();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForPinnedMessagesJNI */
    private boolean m144xd085d358() {
        return mo125xd5ed150d();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowThreadViewDataOnlyMediaMessagesReadOnlyJNI */
    private boolean m145xdef3c09d() {
        return mo126xaafeb5e8();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowThreadViewReadOnlyConnectionUsageJNI */
    private boolean m146xe37bb1d8() {
        return false;
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsEnableMccErrorLoggingOnArmadilloMediaS2sQPLJNI */
    private boolean m147x65ec3a11() {
        return mo128xf771d0f4();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsEnablePlatformTTCTrackingJNI */
    private boolean m148x78746845() {
        return mo129x6dbf6f40();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableBoxedAllocForDasmJNI */
    private boolean m149xf5775225() {
        return false;
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableReadOnlyForAllReadOnlyFunctionsJNI */
    private boolean m150x4e80b79b() {
        return false;
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableTraceIDGenerationV2JNI */
    private boolean m151xcf7cb566() {
        return false;
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableVMStackCachingInDasmJNI */
    private boolean m152x82b76c46() {
        return mo133x4305d2df();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetPlatformTTOTimeoutJNI */
    private long m153x46a8f06e() {
        return mo134x55d6ffb7();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsIsOnUpgradeOrInstallJNI */
    private boolean m154x6683e89c() {
        return mo135xac94a649();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsShouldSetPlatformTTOTimeoutJNI */
    private boolean m155x291e20b5() {
        return mo136xb0f60cd0();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsTTOShouldUseUpdatedTrackingJNI */
    private boolean m156xfb80c33c() {
        return mo137x926cfa9();
    }

    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionForceDisableCHAJNI */
    private boolean m157xfc07c439() {
        return false;
    }

    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionIsCHAFeatureEnabledJNI */
    private boolean m158xd7c4bcbb(int i) {
        return mo139x97765e8a(i);
    }

    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionUseCustomQPLCrashResilianceJNI */
    private boolean m159x32ef9c31() {
        return mo140xcf56a2d4();
    }

    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionUseNativeQPLJNI */
    private boolean m160x2db5da43() {
        return mo141xd92d6e02();
    }

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForEchoInitialization */
    public abstract boolean mo123x33cc716e();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForMailboxThreadThemeLoad */
    public abstract boolean mo124xa1002ada();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForPinnedMessages */
    public abstract boolean mo125xd5ed150d();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowThreadViewDataOnlyMediaMessagesReadOnly */
    public abstract boolean mo126xaafeb5e8();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowThreadViewReadOnlyConnectionUsage */
    public abstract boolean mo127xa967c68d();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsEnableMccErrorLoggingOnArmadilloMediaS2sQPL */
    public abstract boolean mo128xf771d0f4();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsEnablePlatformTTCTracking */
    public abstract boolean mo129x6dbf6f40();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableBoxedAllocForDasm */
    public abstract boolean mo130x3657d160();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableReadOnlyForAllReadOnlyFunctions */
    public abstract boolean mo131x22574faa();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableTraceIDGenerationV2 */
    public abstract boolean mo132x71ca1dbf();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableVMStackCachingInDasm */
    public abstract boolean mo133x4305d2df();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetPlatformTTOTimeout */
    public abstract long mo134x55d6ffb7();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsIsOnUpgradeOrInstall */
    public abstract boolean mo135xac94a649();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsShouldSetPlatformTTOTimeout */
    public abstract boolean mo136xb0f60cd0();

    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsTTOShouldUseUpdatedTracking */
    public abstract boolean mo137x926cfa9();

    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionForceDisableCHA */
    public abstract boolean mo138xb9c6b7cc();

    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionIsCHAFeatureEnabled */
    public abstract boolean mo139x97765e8a(int i);

    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionUseCustomQPLCrashResiliance */
    public abstract boolean mo140xcf56a2d4();

    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionUseNativeQPL */
    public abstract boolean mo141xd92d6e02();
}
