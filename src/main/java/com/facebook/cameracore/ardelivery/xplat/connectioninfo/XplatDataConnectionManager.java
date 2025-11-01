package com.facebook.cameracore.ardelivery.xplat.connectioninfo;

import com.facebook.common.connectionstatus.FbDataConnectionManager;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.Ni5;
import p000X.ORY;

/* loaded from: classes9.dex */
public final class XplatDataConnectionManager {
    public final ORY assetManagerDataConnectionManager;

    public XplatDataConnectionManager(ORY ory) {
        C24750yX.A0G(ory, 1);
        this.assetManagerDataConnectionManager = ory;
    }

    public final String getBandwidthConnectionQuality() {
        return ((FbDataConnectionManager) C273418w.A0D(((Ni5) this.assetManagerDataConnectionManager).A00)).A04().name();
    }

    public final String getConnectionName() {
        return ((FbDataConnectionManager) C273418w.A0D(((Ni5) this.assetManagerDataConnectionManager).A00)).A07();
    }
}
