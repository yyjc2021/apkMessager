package com.facebook.messenger.plugins.msysdbmetricsexperimentplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes2.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: MsysDBMetricsLoggerExperimentExtensionsImpl_MsysDBMetricsLoggerExperimentGetDBMetricSamplingRateJNI */
    private int m186xfd5715f3(int i) {
        return 1;
    }

    /* renamed from: MsysDBMetricsLoggerExperimentExtensionsImpl_MsysDBMetricsLoggerExperimentGetTableMetricSamplingRateJNI */
    private int m187x64c22c1d(int i) {
        return mo180xbc33fa68(i);
    }

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentAvoidStaledSyncThresholdMinutesJNI */
    private int m188x4e4429f3(int i) {
        return mo181x858bc52(i);
    }

    private boolean MsysMCAExtensionsImpl_MsysExperimentAvoidStalledSyncEnabledJNI(boolean z, boolean z2) {
        return z;
    }

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentDelayNonCriticalTasksProcessingJNI */
    private int m189xbb9a03ea(int i, boolean z) {
        return mo182x6efefdbb(i, z);
    }

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentDisableNonCriticalTasksProcessingJNI */
    private boolean m190x8ade0d65(boolean z, boolean z2) {
        return mo183x449cde20(z, z2);
    }

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentMCAMailboxDatabaseDropSamplingRateJNI */
    private int m191xd0d5df6e(int i) {
        return mo184x96870b7(i);
    }

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentMCATrafficShouldEnableMailboxApiExecutionMonitoringJNI */
    private boolean m192xe40e3b90(boolean z, boolean z2) {
        return mo185xb7e057d5(z, z2);
    }

    private boolean MsysMCAExtensionsImpl_MsysExperimentSkipSyncAppForegroundedJNI(boolean z, boolean z2) {
        return MsysMCAExtensionsImpl_MsysExperimentSkipSyncAppForegrounded(z, z2);
    }

    private boolean MsysMCAExtensionsImpl_MsysExperimentSyncPerfOptimizationJNI(boolean z, boolean z2) {
        return true;
    }

    private boolean MsysMCAExtensionsImpl_MsysExperimentUseInMemoryAllowlistJNI(boolean z, boolean z2) {
        return z;
    }

    public void MsysDBMetricsExperimentPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }

    /* renamed from: MsysDBMetricsLoggerExperimentExtensionsImpl_MsysDBMetricsLoggerExperimentGetDBMetricSamplingRate */
    public abstract int mo179x100d5052(int i);

    /* renamed from: MsysDBMetricsLoggerExperimentExtensionsImpl_MsysDBMetricsLoggerExperimentGetTableMetricSamplingRate */
    public abstract int mo180xbc33fa68(int i);

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentAvoidStaledSyncThresholdMinutes */
    public abstract int mo181x858bc52(int i);

    public abstract boolean MsysMCAExtensionsImpl_MsysExperimentAvoidStalledSyncEnabled(boolean z, boolean z2);

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentDelayNonCriticalTasksProcessing */
    public abstract int mo182x6efefdbb(int i, boolean z);

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentDisableNonCriticalTasksProcessing */
    public abstract boolean mo183x449cde20(boolean z, boolean z2);

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentMCAMailboxDatabaseDropSamplingRate */
    public abstract int mo184x96870b7(int i);

    /* renamed from: MsysMCAExtensionsImpl_MsysExperimentMCATrafficShouldEnableMailboxApiExecutionMonitoring */
    public abstract boolean mo185xb7e057d5(boolean z, boolean z2);

    public abstract boolean MsysMCAExtensionsImpl_MsysExperimentSkipSyncAppForegrounded(boolean z, boolean z2);

    public abstract boolean MsysMCAExtensionsImpl_MsysExperimentSyncPerfOptimization(boolean z, boolean z2);

    public abstract boolean MsysMCAExtensionsImpl_MsysExperimentUseInMemoryAllowlist(boolean z, boolean z2);
}
