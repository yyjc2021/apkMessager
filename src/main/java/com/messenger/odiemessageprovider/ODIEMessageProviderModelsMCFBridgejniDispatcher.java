package com.messenger.odiemessageprovider;

import com.mcftypeholder.McfTypeHolder;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class ODIEMessageProviderModelsMCFBridgejniDispatcher {
    static {
        C20050pB.loadLibrary("ODIEMessageProviderModelsMCFBridgejni");
    }

    public static native McfTypeHolder ODIEMessageCreateImplNative(int i, long j, String str, long j2, long j3, Number number, long j4, long j5, long j6, long j7, long j8, long j9, String str2, String str3);

    public static native McfTypeHolder ODIEMessageCreateNative(int i, long j, String str, long j2, long j3, Number number, long j4, long j5, long j6, long j7, long j8, long j9, String str2, String str3);

    public static native long ODIEMessageGetClientMessagePkImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetClientMessagePkNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetClientThreadPkImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetClientThreadPkNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetDisplayTsMsImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetDisplayTsMsNative(McfTypeHolder mcfTypeHolder);

    public static native int ODIEMessageGetMailboxTypeImplNative(McfTypeHolder mcfTypeHolder);

    public static native int ODIEMessageGetMailboxTypeNative(McfTypeHolder mcfTypeHolder);

    public static native String ODIEMessageGetMessageIDImplNative(McfTypeHolder mcfTypeHolder);

    public static native String ODIEMessageGetMessageIDNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetOtherUserPkImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetOtherUserPkNative(McfTypeHolder mcfTypeHolder);

    public static native String ODIEMessageGetPrivacyContextImplNative(McfTypeHolder mcfTypeHolder);

    public static native String ODIEMessageGetPrivacyContextNative(McfTypeHolder mcfTypeHolder);

    public static native String ODIEMessageGetTextImplNative(McfTypeHolder mcfTypeHolder);

    public static native String ODIEMessageGetTextNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilities2ImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilities2Native(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilities3ImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilities3Native(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilities4ImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilities4Native(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilities5ImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilities5Native(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilitiesImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadCapabilitiesNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadIDImplNative(McfTypeHolder mcfTypeHolder);

    public static native long ODIEMessageGetThreadIDNative(McfTypeHolder mcfTypeHolder);
}
