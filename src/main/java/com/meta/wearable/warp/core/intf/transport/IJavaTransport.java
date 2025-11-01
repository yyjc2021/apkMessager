package com.meta.wearable.warp.core.intf.transport;

import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function3;
import p000X.InterfaceC44402Kw5;

/* loaded from: classes10.dex */
public interface IJavaTransport {
    int getMtu();

    void init(InterfaceC44402Kw5 interfaceC44402Kw5, Function3 function3);

    boolean start();

    void stop();

    void write(int i, int i2, ByteBuffer byteBuffer, int i3);
}
