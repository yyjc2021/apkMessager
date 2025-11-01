package com.facebook.messenger.plugins.msysdbmetricsexperimentplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.AccountSession;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18N;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4A5;
import p000X.InterfaceC90164Io;

/* loaded from: classes2.dex */
public final class MsysDBMetricsExperimentPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MsysDBMetricsExperimentPluginPostmailbox.class, "sessionedMobileConfig", "getSessionedMobileConfig()Lcom/facebook/mobileconfig/factory/module/UserIdMetaConfig;"), new C072509z(MsysDBMetricsExperimentPluginPostmailbox.class, "adminIdMC", "getAdminIdMC()Lcom/facebook/mobileconfig/factory/module/ActingAccountIdMetaConfig;")};
    public final C273418w adminIdMC$delegate;
    public final C273418w sessionedMobileConfig$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysDBMetricsExperimentPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C24750yX.A0G(accountSession, 1);
        C24750yX.A0G(messengerSessionedMCPContext, 2);
        this.sessionedMobileConfig$delegate = C273518x.A00(131091);
        this.adminIdMC$delegate = C273518x.A00(131089);
    }

    private final C4A5 getAdminIdMC() {
        return (C4A5) C273418w.A0D(this.adminIdMC$delegate);
    }

    private final InterfaceC90164Io getSessionedMobileConfig() {
        return (InterfaceC90164Io) this.sessionedMobileConfig$delegate.A00.get();
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    /* renamed from: MsysDBMetricsLoggerExperimentExtensionsImpl_MsysDBMetricsLoggerExperimentGetDBMetricSamplingRate */
    public int mo179x100d5052(int i) {
        return 1;
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    /* renamed from: MsysDBMetricsLoggerExperimentExtensionsImpl_MsysDBMetricsLoggerExperimentGetTableMetricSamplingRate */
    public int mo180xbc33fa68(int i) {
        long jAxJ = ((MobileConfigUnsafeContext) getSessionedMobileConfig()).AxJ(36600109273781458L, i);
        if (jAxJ > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jAxJ;
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentAvoidStaledSyncThresholdMinutes */
    public int mo181x858bc52(int i) {
        return C18N.A08(getAdminIdMC(), 72621153876771230L);
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    public boolean MsysMCAExtensionsImpl_MsysExperimentAvoidStalledSyncEnabled(boolean z, boolean z2) {
        return z;
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentDelayNonCriticalTasksProcessing */
    public int mo182x6efefdbb(int i, boolean z) {
        return (int) C18N.A0A(z ? C1DO.A09 : C1DO.A0A, getSessionedMobileConfig(), 36602213807888534L);
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentDisableNonCriticalTasksProcessing */
    public boolean mo183x449cde20(boolean z, boolean z2) {
        return C18N.A1V(z2 ? C1DO.A09 : C1DO.A0A, getSessionedMobileConfig(), 36320738831123210L);
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentMCAMailboxDatabaseDropSamplingRate */
    public int mo184x96870b7(int i) {
        long jAxJ = ((MobileConfigUnsafeContext) getSessionedMobileConfig()).AxJ(36600109273912531L, i);
        if (jAxJ > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jAxJ;
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentMCATrafficShouldEnableMailboxApiExecutionMonitoring */
    public boolean mo185xb7e057d5(boolean z, boolean z2) {
        return C18N.A1V(z2 ? C1DO.A09 : C1DO.A0A, getSessionedMobileConfig(), 36319123923876805L);
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    public boolean MsysMCAExtensionsImpl_MsysExperimentSkipSyncAppForegrounded(boolean z, boolean z2) {
        return C18N.A1V(z2 ? C1DO.A09 : C1DO.A0A, getSessionedMobileConfig(), 36322383803468635L);
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    public boolean MsysMCAExtensionsImpl_MsysExperimentSyncPerfOptimization(boolean z, boolean z2) {
        return true;
    }

    @Override // com.facebook.messenger.plugins.msysdbmetricsexperimentplugin.Postmailbox
    public boolean MsysMCAExtensionsImpl_MsysExperimentUseInMemoryAllowlist(boolean z, boolean z2) {
        return z;
    }
}
