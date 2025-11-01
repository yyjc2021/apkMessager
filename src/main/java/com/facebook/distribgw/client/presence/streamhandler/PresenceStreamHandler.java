package com.facebook.distribgw.client.presence.streamhandler;

import com.facebook.distribgw.client.presence.stream.PresenceStream;
import com.facebook.distribgw.client.presence.stream.PresenceStreamSendCallback;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22363AkO;
import p000X.AbstractC50863Ofy;
import p000X.C24750yX;
import p000X.C32081Xy;
import p000X.C52979Pwh;
import p000X.EnumC52173Ped;
import p000X.InterfaceC55535Rk2;
import p000X.InterfaceC55536Rk3;
import p000X.Pe0;
import p000X.RQR;
import p000X.RQS;
import p000X.RTG;
import p000X.RunnableC51043Oj5;

/* loaded from: classes10.dex */
public final class PresenceStreamHandler {
    public static final C52979Pwh Companion = new C52979Pwh();
    public static final String STREAM_NAME = "presence";
    public static final String TAG = "PresenceStreamHandler";
    public final C32081Xy clientHandler;
    public final AtomicReference connectionState;
    public PresenceStream presenceStream;
    public final InterfaceC55535Rk2 streamConnectionCallbacks;
    public final InterfaceC55536Rk3 streamDataCallbacks;
    public final String streamTraceId;

    public PresenceStreamHandler(InterfaceC55536Rk3 interfaceC55536Rk3, InterfaceC55535Rk2 interfaceC55535Rk2, C32081Xy c32081Xy, String str) {
        AbstractC22363AkO.A1U(interfaceC55536Rk3, interfaceC55535Rk2, c32081Xy, str);
        this.streamDataCallbacks = interfaceC55536Rk3;
        this.streamConnectionCallbacks = interfaceC55535Rk2;
        this.clientHandler = c32081Xy;
        this.streamTraceId = str;
        this.connectionState = AbstractC50863Ofy.A19(Pe0.A04);
    }

    public static final EnumC52173Ped A00(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? EnumC52173Ped.A07 : EnumC52173Ped.A05 : EnumC52173Ped.A03 : EnumC52173Ped.A02 : EnumC52173Ped.A06 : EnumC52173Ped.A04;
    }

    public static /* synthetic */ void closeStream$default(PresenceStreamHandler presenceStreamHandler, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        presenceStreamHandler.closeStream(str, z);
    }

    private final PresenceStream getPresenceStream() {
        return this.presenceStream;
    }

    private final boolean isRetryableError(EnumC52173Ped enumC52173Ped) {
        return enumC52173Ped == EnumC52173Ped.A04 || enumC52173Ped == EnumC52173Ped.A03 || enumC52173Ped == EnumC52173Ped.A06 || enumC52173Ped == EnumC52173Ped.A05;
    }

    public final synchronized void closeStream(String str, boolean z) {
        C24750yX.A0G(str, 0);
        this.clientHandler.A02(new RTG(this, str, z));
    }

    public final String getStreamTraceId() {
        return this.streamTraceId;
    }

    public final boolean isConnected() {
        return this.connectionState.get() == Pe0.A02;
    }

    public final boolean isConnecting() {
        return this.connectionState.get() == Pe0.A03;
    }

    public final boolean isDisonnected() {
        return this.connectionState.get() == Pe0.A04;
    }

    public final void markAsConnecting() {
        this.connectionState.set(Pe0.A03);
    }

    public final void onDataPayload(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        this.clientHandler.A02(new RQR(this, bArr));
    }

    public final void onServerHasFinishedSending(int i) {
        closeStream(AbstractC10760Rg.A0Z("onServerHasFinishedSending: ", A00(i).name()), true);
    }

    public final void onStreamError(int i, String str) {
        C24750yX.A0G(str, 1);
        EnumC52173Ped enumC52173PedA00 = A00(i);
        closeStream(AbstractC10760Rg.A0Z("onStreamError: ", enumC52173PedA00.name()), isRetryableError(enumC52173PedA00));
    }

    public final void onStreamMustDrain(int i) {
        closeStream("onStreamMustDrain", true);
    }

    public final synchronized void onStreamReady(PresenceStream presenceStream) {
        C24750yX.A0G(presenceStream, 0);
        this.clientHandler.A02(new RQS(this, presenceStream));
    }

    public final synchronized void publish(String str, PresenceStreamSendCallback presenceStreamSendCallback) {
        C24750yX.A0I(str, presenceStreamSendCallback);
        this.clientHandler.A02(new RunnableC51043Oj5(presenceStreamSendCallback, this, str));
    }
}
