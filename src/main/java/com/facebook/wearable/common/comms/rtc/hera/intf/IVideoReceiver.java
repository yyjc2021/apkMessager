package com.facebook.wearable.common.comms.rtc.hera.intf;

import kotlin.jvm.functions.Function0;
import p000X.InterfaceC55830RqS;

/* loaded from: classes10.dex */
public interface IVideoReceiver extends InterfaceC55830RqS {
    void connect(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8);

    void disconnect();

    void setFrameListener(Function0 function0);
}
