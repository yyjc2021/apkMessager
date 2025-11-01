package p000X;

import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeLinkMultiplexer;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import java.nio.ByteBuffer;

/* renamed from: X.OqC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51311OqC implements IRemoteRtcEndpoint {
    public InterfaceC56071RvL A00;
    public final /* synthetic */ HeraMessengerPluginImplementation A01;

    public C51311OqC(HeraMessengerPluginImplementation heraMessengerPluginImplementation) {
        this.A01 = heraMessengerPluginImplementation;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void sendCoordinationUpdate(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        NativeLinkMultiplexer nativeLinkMultiplexer = this.A01.A08;
        if (nativeLinkMultiplexer == null) {
            C24750yX.A0O("linkMux");
            throw C0RU.createAndThrow();
        }
        nativeLinkMultiplexer.sendCoordinationUpdate(i, i2, byteBuffer);
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void setOnCoordinationCallback(InterfaceC56071RvL interfaceC56071RvL) {
        this.A00 = interfaceC56071RvL;
    }
}
