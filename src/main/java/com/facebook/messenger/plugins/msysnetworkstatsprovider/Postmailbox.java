package com.facebook.messenger.plugins.msysnetworkstatsprovider;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;

/* loaded from: classes10.dex */
public abstract class Postmailbox {
    public MessengerSessionedMCPContext mAppContext;
    public AccountSession mPluginContext;

    public Postmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        this.mPluginContext = accountSession;
        this.mAppContext = messengerSessionedMCPContext;
    }

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetConnectionSubtypeJNI */
    private int m264x230422aa() {
        return mo257x5f2756fb();
    }

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetConnectionTypeJNI */
    private int m265x9b9eb78c() {
        return mo258x9e55bd59();
    }

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetDownloadBweKbpsJNI */
    private double m266xfe570f24() {
        return mo259x29ce4cc1();
    }

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetRttAvgInMsJNI */
    private double m267xf2ed1499() {
        return mo260x17a436c();
    }

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetSignalStrengthDbmJNI */
    private float m268x2a830340() {
        return mo261x17782e25();
    }

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetSignalStrengthLevelJNI */
    private float m269x847114cb() {
        return mo262x1a97807a();
    }

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetUploadBweKbpsJNI */
    private double m270x6964859d() {
        return mo263x1acc10e8();
    }

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetConnectionSubtype */
    public abstract int mo257x5f2756fb();

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetConnectionType */
    public abstract int mo258x9e55bd59();

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetDownloadBweKbps */
    public abstract double mo259x29ce4cc1();

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetRttAvgInMs */
    public abstract double mo260x17a436c();

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetSignalStrengthDbm */
    public abstract float mo261x17782e25();

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetSignalStrengthLevel */
    public abstract float mo262x1a97807a();

    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetUploadBweKbps */
    public abstract double mo263x1acc10e8();

    public void MsysNetworkStatsProviderPluginExtensionsDestroy() {
        this.mPluginContext = null;
    }
}
