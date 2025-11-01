package com.facebook.common.network;

import android.content.Context;
import p000X.C24750yX;
import p000X.C272118f;

/* loaded from: classes7.dex */
public final class NetworkModule$NetworkModuleSelendroidInjector {
    public final Context A00;

    public NetworkModule$NetworkModuleSelendroidInjector(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    public final FbNetworkManager getFbNetworkManager() {
        return (FbNetworkManager) C272118f.A01(65824);
    }
}
