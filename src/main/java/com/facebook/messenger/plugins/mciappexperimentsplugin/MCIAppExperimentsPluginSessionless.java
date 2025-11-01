package com.facebook.messenger.plugins.mciappexperimentsplugin;

import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1GO;
import p000X.C271818c;
import p000X.C273518x;
import p000X.InterfaceC88924Cq;

/* loaded from: classes2.dex */
public class MCIAppExperimentsPluginSessionless extends Sessionless {
    public final C0M4 mAppStateManager;
    public final C0M4 mMobileConfig;
    public final C0M4 mSessionlesMobileConfig;

    public MCIAppExperimentsPluginSessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        super(messengerSessionlessMCPContext);
        this.mMobileConfig = C273518x.A00(131091);
        this.mSessionlesMobileConfig = C273518x.A00(131090);
        this.mAppStateManager = new C271818c(65725);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForEchoInitialization */
    public boolean mo123x33cc716e() {
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac4(36321696611518481L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForMailboxThreadThemeLoad */
    public boolean mo124xa1002ada() {
        return C18N.A1X(C18N.A0N(this.mMobileConfig), 36321696611452944L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowROConnectionForPinnedMessages */
    public boolean mo125xd5ed150d() {
        return C18N.A1X(C18N.A0N(this.mMobileConfig), 36321696610994189L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowThreadViewDataOnlyMediaMessagesReadOnly */
    public boolean mo126xaafeb5e8() {
        return C18N.A1X(C18N.A0N(this.mMobileConfig), 36321696611059726L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsAllowThreadViewReadOnlyConnectionUsage */
    public boolean mo127xa967c68d() {
        return false;
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsEnableMccErrorLoggingOnArmadilloMediaS2sQPL */
    public boolean mo128xf771d0f4() {
        return C18N.A1X(C18N.A0N(this.mMobileConfig), 36317543375647396L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsEnablePlatformTTCTracking */
    public boolean mo129x6dbf6f40() {
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac4(2342157709322035892L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableBoxedAllocForDasm */
    public boolean mo130x3657d160() {
        return false;
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableReadOnlyForAllReadOnlyFunctions */
    public boolean mo131x22574faa() {
        return false;
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableTraceIDGenerationV2 */
    public boolean mo132x71ca1dbf() {
        return false;
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetEnableVMStackCachingInDasm */
    public boolean mo133x4305d2df() {
        return C18N.A1X(C18N.A0N(this.mSessionlesMobileConfig), 18307916574509883L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsGetPlatformTTOTimeout */
    public long mo134x55d6ffb7() {
        return C18N.A0B(C18N.A0N(this.mMobileConfig), 36596175085374479L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsIsOnUpgradeOrInstall */
    public boolean mo135xac94a649() {
        this.mAppStateManager.get();
        if (C1GO.A05()) {
            return true;
        }
        this.mAppStateManager.get();
        return C1GO.A04();
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsShouldSetPlatformTTOTimeout */
    public boolean mo136xb0f60cd0() {
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac4(36314700108735157L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIAppExperimentsPluginImpl_MCIAppExperimentsTTOShouldUseUpdatedTracking */
    public boolean mo137x926cfa9() {
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac4(36314700109062840L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionForceDisableCHA */
    public boolean mo138xb9c6b7cc() {
        return false;
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionIsCHAFeatureEnabled */
    public boolean mo139x97765e8a(int i) {
        if (i == 1) {
            return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342169533365640333L);
        }
        return true;
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionUseCustomQPLCrashResiliance */
    public boolean mo140xcf56a2d4() {
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac4(36324174805292398L);
    }

    @Override // com.facebook.messenger.plugins.mciappexperimentsplugin.Sessionless
    /* renamed from: MCIExperimentsConfigPluginImpl_MCIExperimentsConfigExtensionUseNativeQPL */
    public boolean mo141xd92d6e02() {
        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.mMobileConfig.get())).Ac4(36324174804833640L);
    }
}
