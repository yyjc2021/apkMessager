package com.facebook.realtime.requeststream.network;

import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes4.dex */
public final class NetworkDetailedStateGetter implements com.facebook.realtime.common.network.NetworkDetailedStateGetter {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(NetworkDetailedStateGetter.class, "fbDataConnectionManager", "getFbDataConnectionManager()Lcom/facebook/common/connectionstatus/FbDataConnectionManager;"), new C072509z(NetworkDetailedStateGetter.class, "fbNetworkManager", "getFbNetworkManager()Lcom/facebook/common/network/FbNetworkManager;")};
    public final C273418w fbDataConnectionManager$delegate = C273518x.A00(16831);
    public final C273418w fbNetworkManager$delegate = C273518x.A00(65824);

    private final FbDataConnectionManager getFbDataConnectionManager() {
        return (FbDataConnectionManager) C273418w.A0D(this.fbDataConnectionManager$delegate);
    }

    private final FbNetworkManager getFbNetworkManager() {
        return (FbNetworkManager) C273418w.A0D(this.fbNetworkManager$delegate);
    }

    @Override // com.facebook.realtime.common.network.NetworkDetailedStateGetter
    public String getNetworkSubType() {
        return getFbNetworkManager().A0I();
    }

    @Override // com.facebook.realtime.common.network.NetworkDetailedStateGetter
    public String getNetworkType() {
        return getFbNetworkManager().A0J();
    }

    @Override // com.facebook.realtime.common.network.NetworkDetailedStateGetter
    public String getSignalStrength() {
        return getFbDataConnectionManager().A06().name();
    }
}
