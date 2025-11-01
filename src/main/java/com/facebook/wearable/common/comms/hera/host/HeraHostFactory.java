package com.facebook.wearable.common.comms.hera.host;

import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl;
import com.facebook.wearable.common.comms.hera.shared.host.config.HeraHostConfig;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class HeraHostFactory {
    public static final HeraHostFactory INSTANCE = new HeraHostFactory();

    public final IHeraHost createSharedNativeInstance(HeraHostConfig heraHostConfig) {
        C24750yX.A0G(heraHostConfig, 0);
        return new HeraHostSharedImpl(heraHostConfig);
    }
}
