package com.facebook.wearable.common.comms.hera.host.applinks;

import com.facebook.wearable.datax.TypedBuffer;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AppLinksDevice$startDataXChannel$channel$1$2 extends C0RQ implements Function1 {
    public final /* synthetic */ AppLinksDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksDevice$startDataXChannel$channel$1$2(AppLinksDevice appLinksDevice) {
        super(1);
        this.this$0 = appLinksDevice;
    }

    public final void invoke(TypedBuffer typedBuffer) {
        AppLinksDevice appLinksDevice;
        String strA0V;
        C24750yX.A0G(typedBuffer, 0);
        int i = typedBuffer.type;
        if (i != 0) {
            appLinksDevice = this.this$0;
            if (i == 52986) {
                appLinksDevice.handleRegistrationResponse(typedBuffer);
                return;
            }
            strA0V = AbstractC10760Rg.A0V("Unhandled DataX message type: ", i);
        } else {
            ByteBuffer byteBuffer = typedBuffer.bytes;
            if (byteBuffer == null) {
                return;
            }
            appLinksDevice = this.this$0;
            Integer num = appLinksDevice.remoteNodeId;
            if (num != null) {
                IManagedBufferPool.IManagedBuffer iManagedBufferConvertBuffer = appLinksDevice.convertBuffer(byteBuffer);
                if (iManagedBufferConvertBuffer != null) {
                    appLinksDevice.inQueue.send(0, iManagedBufferConvertBuffer, typedBuffer.getSize(), num.intValue(), 0);
                    return;
                }
                return;
            }
            strA0V = "Dropped incoming message due to missing remoteNodeId. Incomplete handshake?";
        }
        appLinksDevice.logWarning(strA0V);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TypedBuffer) obj);
        return C0Es.A00;
    }
}
