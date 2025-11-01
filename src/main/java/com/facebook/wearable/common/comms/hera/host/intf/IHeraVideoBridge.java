package com.facebook.wearable.common.comms.hera.host.intf;

import p000X.InterfaceC09350Kg;

/* loaded from: classes10.dex */
public interface IHeraVideoBridge {
    Object deinitForwardVideoProxy(InterfaceC09350Kg interfaceC09350Kg);

    Object deinitPeerVideoProxy(InterfaceC09350Kg interfaceC09350Kg);

    void forwardVideoFrame(Object obj);

    Object getSharedEglContext();

    Object maybeInitForwardVideoProxy(Object obj, InterfaceC09350Kg interfaceC09350Kg);

    Object maybeInitPeerVideoProxy(Object obj, InterfaceC09350Kg interfaceC09350Kg);

    Object release(InterfaceC09350Kg interfaceC09350Kg);
}
