package com.facebook.messenger.plugins.msysnetworkstatsprovider;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC36436HSr;
import p000X.C05A;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C53183Q5x;
import p000X.C86033zW;
import p000X.InterfaceC76443fK;

/* loaded from: classes10.dex */
public final class MsysNetworkStatsProviderPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties;
    public static final int CONNECTION_SUBTYPE_EDGE = 5;
    public static final int CONNECTION_SUBTYPE_HSPA = 4;
    public static final int CONNECTION_SUBTYPE_HSPA_PLUS = 2;
    public static final int CONNECTION_SUBTYPE_HSUPA = 7;
    public static final int CONNECTION_SUBTYPE_LTE = 1;
    public static final int CONNECTION_SUBTYPE_NR = 3;
    public static final int CONNECTION_SUBTYPE_UMTS = 6;
    public static final int CONNECTION_TYPE_BLUETOOTH_TETHERING = 3;
    public static final int CONNECTION_TYPE_MOBILE = 2;
    public static final int CONNECTION_TYPE_WIFI = 1;
    public static final C53183Q5x Companion;
    public static final Map connectionSubtypeMap;
    public static final Map connectionTypeMap;
    public final C273418w fbNetworkManager$delegate;
    public final C273418w networkInfoCollector$delegate;
    public final MessengerSessionedMCPContext sessionedAppContext;

    static {
        Integer numA0s = AbstractC22354AkF.A0s();
        C072509z c072509z = new C072509z(MsysNetworkStatsProviderPluginPostmailbox.class, "networkInfoCollector", "getNetworkInfoCollector()Lcom/facebook/http/observer/NetworkInfoCollector;");
        C072509z c072509z2 = new C072509z(MsysNetworkStatsProviderPluginPostmailbox.class, "fbNetworkManager", "getFbNetworkManager()Lcom/facebook/common/network/FbNetworkManager;");
        Integer numA0m = AbstractC36436HSr.A0m();
        $$delegatedProperties = new C0K8[]{c072509z, c072509z2};
        Companion = new C53183Q5x();
        Integer numA11 = AbstractC165607oQ.A11();
        connectionTypeMap = C05A.A0D(C18N.A17("wifi", numA0m), C18N.A17("mobile", numA0s), C18N.A17("bluetooth tethering", numA11));
        connectionSubtypeMap = C05A.A0D(C18N.A17("lte", numA0m), C18N.A17("hspa+", numA0s), C18N.A17("nr", numA11), C18N.A17("hspa", 4), C18N.A17("edge", 5), C18N.A17("umts", 6), C18O.A0y("hsupa", 7));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysNetworkStatsProviderPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.sessionedAppContext = messengerSessionedMCPContext;
        this.networkInfoCollector$delegate = C273518x.A00(65950);
        this.fbNetworkManager$delegate = C273518x.A00(65824);
    }

    private final FbNetworkManager getFbNetworkManager() {
        return (FbNetworkManager) C273418w.A0D(this.fbNetworkManager$delegate);
    }

    private final InterfaceC76443fK getNetworkInfoCollector() {
        return (InterfaceC76443fK) C273418w.A0D(this.networkInfoCollector$delegate);
    }

    @Override // com.facebook.messenger.plugins.msysnetworkstatsprovider.Postmailbox
    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetConnectionSubtype */
    public int mo257x5f2756fb() {
        Number numberA0m = C18N.A0m(getFbNetworkManager().A0I(), connectionSubtypeMap);
        if (numberA0m != null) {
            return numberA0m.intValue();
        }
        return 0;
    }

    @Override // com.facebook.messenger.plugins.msysnetworkstatsprovider.Postmailbox
    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetConnectionType */
    public int mo258x9e55bd59() {
        Number numberA0m = C18N.A0m(getFbNetworkManager().A0J(), connectionTypeMap);
        if (numberA0m != null) {
            return numberA0m.intValue();
        }
        return 0;
    }

    @Override // com.facebook.messenger.plugins.msysnetworkstatsprovider.Postmailbox
    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetDownloadBweKbps */
    public double mo259x29ce4cc1() {
        Double d;
        C86033zW c86033zWB1j = getNetworkInfoCollector().B1j();
        if (c86033zWB1j == null || (d = c86033zWB1j.A04) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    @Override // com.facebook.messenger.plugins.msysnetworkstatsprovider.Postmailbox
    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetRttAvgInMs */
    public double mo260x17a436c() {
        Long l;
        C86033zW c86033zWB1j = getNetworkInfoCollector().B1j();
        if (c86033zWB1j == null || (l = c86033zWB1j.A0J) == null) {
            return 0.0d;
        }
        return l.longValue();
    }

    @Override // com.facebook.messenger.plugins.msysnetworkstatsprovider.Postmailbox
    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetSignalStrengthDbm */
    public float mo261x17782e25() {
        Integer num;
        C86033zW c86033zWB1j = getNetworkInfoCollector().B1j();
        if (c86033zWB1j == null || (num = c86033zWB1j.A0C) == null) {
            return 0.0f;
        }
        return num.intValue();
    }

    @Override // com.facebook.messenger.plugins.msysnetworkstatsprovider.Postmailbox
    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetSignalStrengthLevel */
    public float mo262x1a97807a() {
        Integer num;
        C86033zW c86033zWB1j = getNetworkInfoCollector().B1j();
        if (c86033zWB1j == null || (num = c86033zWB1j.A0D) == null) {
            return 0.0f;
        }
        return num.intValue();
    }

    @Override // com.facebook.messenger.plugins.msysnetworkstatsprovider.Postmailbox
    /* renamed from: MCINetworkStatsProviderPostmailboxImpl_MCINetworkStatsProviderGetUploadBweKbps */
    public double mo263x1acc10e8() {
        Double d;
        C86033zW c86033zWB1j = getNetworkInfoCollector().B1j();
        if (c86033zWB1j == null || (d = c86033zWB1j.A08) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }
}
