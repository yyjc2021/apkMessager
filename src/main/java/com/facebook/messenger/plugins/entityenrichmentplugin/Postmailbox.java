package com.facebook.messenger.plugins.entityenrichmentplugin;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyCreateDbFilePathJNI */
    private String m117x97c3d334() {
        return mo113x91e682b1();
    }

    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyCreateRemoteDbFilePathJNI */
    private String m118x1bc1220e() {
        return mo114x94e53217();
    }

    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyInitializeMantleJNI */
    private void m119x9adaa9ac() {
        mo115x514bff39();
    }

    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyOnTaskFinishedJNI */
    private void m120xafbd37b9(List list, boolean z, List list2, List list3) {
    }

    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyCreateDbFilePath */
    public abstract String mo113x91e682b1();

    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyCreateRemoteDbFilePath */
    public abstract String mo114x94e53217();

    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyInitializeMantle */
    public abstract void mo115x514bff39();

    /* renamed from: EntityEnrichmentAppProxyAndroidImpl_EntityEnrichmentAppProxyOnTaskFinished */
    public abstract void mo116x15b1f44c(List list, boolean z, List list2, List list3);

    public void EntityEnrichmentPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }
}
