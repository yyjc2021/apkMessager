package com.facebook.wearable.common.comms.rtc.hera.intf;

import java.nio.ByteBuffer;
import p000X.InterfaceC56071RvL;

/* loaded from: classes10.dex */
public interface IRemoteRtcEndpoint {
    void sendCoordinationUpdate(int i, int i2, ByteBuffer byteBuffer);

    void setOnCoordinationCallback(InterfaceC56071RvL interfaceC56071RvL);
}
