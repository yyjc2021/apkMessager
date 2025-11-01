package com.facebook.wearable.common.comms.hera.host.mwarelay;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.intf.HeraCallingCoordinationType;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import org.json.JSONObject;
import p000X.AbstractC165617oR;
import p000X.AnonymousClass001;
import p000X.AnonymousClass466;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30383EKq;
import p000X.C32759Fb1;
import p000X.GSH;
import p000X.InterfaceC56071RvL;
import p000X.InterfaceC56183RxX;
import p000X.InterfaceC90234Iy;

/* loaded from: classes10.dex */
public final class MwaRelayConnection extends GSH implements IRemoteRtcEndpoint, InterfaceC56183RxX {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MwaRelayConnection.class, "viewerContextManager", "getViewerContextManager()Lcom/facebook/auth/viewercontext/ViewerContextManager;"), new C072509z(MwaRelayConnection.class, "stellaIntentLauncher", "getStellaIntentLauncher()Lcom/facebook/messaging/stella/intents/StellaIntentLauncher;"), new C072509z(MwaRelayConnection.class, "pairedAccountUtils", "getPairedAccountUtils()Lcom/facebook/messaging/stella/utils/pairedaccount/PairedAccountUtils;")};
    public InterfaceC56071RvL onCoordinationCallback;
    public final C273418w viewerContextManager$delegate = C273318u.A00(65552);
    public final Context appContext = C18N.A0D();
    public final C273418w stellaIntentLauncher$delegate = C273318u.A00(100746);
    public final C273418w pairedAccountUtils$delegate = C273318u.A01(C18N.A0D(), 67062);

    private final AnonymousClass466 getPairedAccountUtils() {
        return (AnonymousClass466) C273418w.A0D(this.pairedAccountUtils$delegate);
    }

    private final C30383EKq getStellaIntentLauncher() {
        return (C30383EKq) this.stellaIntentLauncher$delegate.A00.get();
    }

    private final InterfaceC90234Iy getViewerContextManager() {
        return (InterfaceC90234Iy) this.viewerContextManager$delegate.A00.get();
    }

    public InterfaceC56071RvL getOnCoordinationCallback() {
        return this.onCoordinationCallback;
    }

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        if (jSONObject == null) {
            C18960nH.A0E(MwaRelayConnectionKt.TAG, "Received empty call dispatch payload");
            return AbstractC165617oR.A0h(AnonymousClass001.A0L("Empty payload"));
        }
        byte[] bArrDecode = Base64.decode(jSONObject.getString("encoded_stream"), 0);
        InterfaceC56071RvL interfaceC56071RvL = this.onCoordinationCallback;
        if (interfaceC56071RvL != null) {
            int iOrdinal = HeraCallingCoordinationType.CALL_ENGINE.ordinal();
            C24750yX.A0F(bArrDecode);
            C24750yX.A0G(bArrDecode, 0);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrDecode.length);
            byteBufferAllocateDirect.put(bArrDecode);
            byteBufferAllocateDirect.flip();
            interfaceC56071RvL.onCoordination(0, iOrdinal, byteBufferAllocateDirect);
        }
        return C1E6.A09(GSH.success(""));
    }

    public final boolean isConnected() {
        return getPairedAccountUtils().A01();
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void sendCoordinationUpdate(int i, int i2, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        Intent intent = new Intent("com.facebook.stella.ipc.messenger.ACTION_CALL_ENGINE_STATE");
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        byteBuffer.flip();
        intent.putExtra("android.intent.extra.STREAM", bArr);
        intent.putExtra(TraceFieldType.RequestID, String.valueOf(SystemClock.elapsedRealtimeNanos()));
        FbUserSession fbUserSession = C19p.A07;
        getStellaIntentLauncher().A01(this.appContext, intent, C1BN.A06(getViewerContextManager()), "MANAGE_CALLING");
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRemoteRtcEndpoint
    public void setOnCoordinationCallback(InterfaceC56071RvL interfaceC56071RvL) {
        this.onCoordinationCallback = interfaceC56071RvL;
    }
}
