package com.facebook.quicklog.dataproviders.xplat;

import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes3.dex */
public final class NetworkStatsNativeMetadataProvider {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(NetworkStatsNativeMetadataProvider.class, "fbDataConnectionManager", "getFbDataConnectionManager()Lcom/facebook/common/connectionstatus/FbDataConnectionManager;"), new C072509z(NetworkStatsNativeMetadataProvider.class, "fbNetworkManager", "getFbNetworkManager()Lcom/facebook/common/network/FbNetworkManager;")};
    public static final NetworkStatsNativeMetadataProvider INSTANCE = new NetworkStatsNativeMetadataProvider();
    public static final C273418w fbDataConnectionManager$delegate = C273518x.A00(16831);
    public static final C273418w fbNetworkManager$delegate = C273518x.A00(65824);

    private final FbDataConnectionManager getFbDataConnectionManager() {
        return (FbDataConnectionManager) C273418w.A0D(fbDataConnectionManager$delegate);
    }

    private final FbNetworkManager getFbNetworkManager() {
        return (FbNetworkManager) C273418w.A0D(fbNetworkManager$delegate);
    }

    public static final String[] getNetworkResults() {
        String string = ((FbDataConnectionManager) C273418w.A0D(fbDataConnectionManager$delegate)).A06().toString();
        C273418w c273418w = fbNetworkManager$delegate;
        return new String[]{string, ((FbNetworkManager) C273418w.A0D(c273418w)).A0J(), ((FbNetworkManager) C273418w.A0D(c273418w)).A0I()};
    }
}
