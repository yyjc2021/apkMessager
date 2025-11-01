package com.facebook.wearable.common.comms.rtc.hera.intf;

import kotlin.jvm.functions.Function3;
import p000X.InterfaceC55551RkK;

/* loaded from: classes10.dex */
public interface IRawVideoSink extends InterfaceC55551RkK {
    Function3 getOnSinkParamsChanged();

    IVideoSize getSinkSize();

    void notifySourceSizeChanged(int i, int i2);

    void release();

    void setOnSinkParamsChanged(Function3 function3);
}
