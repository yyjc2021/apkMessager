package com.meta.wearable.warp.core.utils.proto.snappmanager;

import java.nio.ByteBuffer;
import p000X.AbstractC061004r;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.EnumC39847Ivs;

/* loaded from: classes8.dex */
public final class SnAppManagerProtos {
    public static final int APPID_WARP_CALLING = 29;
    public static final int APPID_WARP_SDK = 32;
    public static final SnAppManagerProtos INSTANCE = new SnAppManagerProtos();
    public static final int SNAPP_START_RESPONSE_MSGTYPE = 2001;
    public static final int SNAPP_STOP_RESPONSE_MSGTYPE = 2003;

    public static final ByteBuffer createAppControlRequest(boolean z, int i) {
        ByteBuffer byteBufferNativeCreateAppControlRequest = INSTANCE.nativeCreateAppControlRequest(z, i);
        byteBufferNativeCreateAppControlRequest.position(0);
        byteBufferNativeCreateAppControlRequest.limit(byteBufferNativeCreateAppControlRequest.capacity());
        return byteBufferNativeCreateAppControlRequest;
    }

    public static final int fetchAppControlRequestMessageType(boolean z) {
        return INSTANCE.getAppControlRequestMessageType(z);
    }

    private final native ByteBuffer nativeCreateAppControlRequest(boolean z, int i);

    private final native int nativeParseAppStartResponse(ByteBuffer byteBuffer, int i, int i2);

    private final native int nativeParseAppStopResponse(ByteBuffer byteBuffer, int i, int i2);

    public static final EnumC39847Ivs parseAppStartResponse(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        if (!byteBuffer.isDirect()) {
            throw AnonymousClass001.A0L("Buffer must be direct!");
        }
        EnumC39847Ivs enumC39847Ivs = (EnumC39847Ivs) AbstractC061004r.A04(EnumC39847Ivs.values(), INSTANCE.nativeParseAppStartResponse(byteBuffer, byteBuffer.position(), byteBuffer.remaining()) + 1);
        return enumC39847Ivs == null ? EnumC39847Ivs.A0F : enumC39847Ivs;
    }

    public final native int getAppControlRequestMessageType(boolean z);

    public final EnumC39847Ivs parseAppStopResponse(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        if (!byteBuffer.isDirect()) {
            throw AnonymousClass001.A0L("Buffer must be direct!");
        }
        EnumC39847Ivs enumC39847Ivs = (EnumC39847Ivs) AbstractC061004r.A04(EnumC39847Ivs.values(), nativeParseAppStopResponse(byteBuffer, byteBuffer.position(), byteBuffer.remaining()) + 1);
        return enumC39847Ivs == null ? EnumC39847Ivs.A0F : enumC39847Ivs;
    }
}
