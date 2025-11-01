package p000X;

import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeDataChannelHost;
import java.nio.ByteBuffer;

/* renamed from: X.Omu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51213Omu implements InterfaceC56071RvL {
    public final /* synthetic */ HeraMessengerPluginImplementation A00;
    public final /* synthetic */ InterfaceC56071RvL A01;

    public C51213Omu(HeraMessengerPluginImplementation heraMessengerPluginImplementation, InterfaceC56071RvL interfaceC56071RvL) {
        this.A01 = interfaceC56071RvL;
        this.A00 = heraMessengerPluginImplementation;
    }

    @Override // p000X.InterfaceC56071RvL
    public final void onCoordination(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        InterfaceC56071RvL interfaceC56071RvL = this.A01;
        if (interfaceC56071RvL != null) {
            interfaceC56071RvL.onCoordination(i, i2, byteBuffer);
        }
        NativeDataChannelHost nativeDataChannelHost = this.A00.A07;
        if (nativeDataChannelHost != null) {
            nativeDataChannelHost.onCoordinationMessage(i, i2, byteBuffer);
        }
    }
}
