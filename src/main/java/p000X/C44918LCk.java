package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SendMessageAttemptStats;
import com.facebook.rsys.transport.gen.SendMessageStats;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.webrtc.lite.SignalingHandler;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.concurrent.TimeUnit;

/* renamed from: X.LCk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44918LCk extends SignalingTransportCallbackExt {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C44919LCl A01;
    public final /* synthetic */ EnumC125695vq A02;
    public final /* synthetic */ Long A03;
    public final /* synthetic */ byte[] A04;

    public C44918LCk(C44919LCl c44919LCl, EnumC125695vq enumC125695vq, Long l, byte[] bArr, int i) {
        this.A03 = l;
        this.A01 = c44919LCl;
        this.A00 = i;
        this.A02 = enumC125695vq;
        this.A04 = bArr;
    }

    @Override // com.facebook.rsys.transport.gen.SignalingTransportCallbackExt
    public void sendAttemptCallbackExt(SendMessageAttemptStats sendMessageAttemptStats) {
        C24750yX.A0G(sendMessageAttemptStats, 0);
        C44919LCl c44919LCl = this.A01;
        C44919LCl c44919LCl2 = C44919LCl.$redex_init_class;
        C5v7 c5v7 = (C5v7) C273418w.A0D(c44919LCl.A06);
        Long l = this.A03;
        String strA0V = AbstractC10760Rg.A0V("siglite_send_attempt_", this.A00);
        int transportState = sendMessageAttemptStats.getTransportState();
        C06S c06s = new C06S();
        C24750yX.A0G(strA0V, 1);
        if (l != null) {
            c06s.A00("__key", transportState != 1 ? transportState != 2 ? transportState != 3 ? XplatRemoteAsset.UNKNOWN : "connected" : "connecting" : AnonymousClass000.A00(296));
            C5v7.A00(c5v7).markerPoint(538654622, (int) l.longValue(), 7, strA0V, c06s, -1L, TimeUnit.MILLISECONDS, 0);
        }
        C5v7 c5v72 = (C5v7) C273418w.A0D(c44919LCl.A06);
        int transportChannel = sendMessageAttemptStats.getTransportChannel();
        if (l != null) {
            C5v7.A00(c5v72).markerAnnotate(538654622, (int) l.longValue(), Property.SYMBOL_Z_ORDER_SOURCE, transportChannel != 4 ? transportChannel != 25 ? transportChannel != 20 ? transportChannel != 21 ? String.valueOf(transportChannel) : DGWRegionHintManager.SERVICE_KEY_CHATD : "http" : "dgw" : "mqtt");
            ((C125785w0) C273418w.A0D(c44919LCl.A07)).A01(EnumC78313kS.A1k, null, l, null, C05A.A0E());
        }
    }

    @Override // com.facebook.rsys.transport.gen.SignalingTransportCallbackExt
    public void sendCompleteCallbackExt(SendMessageStats sendMessageStats) {
        C24750yX.A0G(sendMessageStats, 0);
        Long l = this.A03;
        if (l != null) {
            boolean isSuccess = sendMessageStats.getIsSuccess();
            C44919LCl c44919LCl = this.A01;
            C44919LCl c44919LCl2 = C44919LCl.$redex_init_class;
            C5v7 c5v7 = (C5v7) C273418w.A0D(c44919LCl.A06);
            if (isSuccess) {
                c5v7.A06(null, l, "siglite_send_success");
            } else {
                String strA0V = AbstractC10760Rg.A0V("siglite_send_failure_", this.A00);
                C06S c06s = new C06S();
                c06s.A00(TraceFieldType.ErrorCode, String.valueOf(sendMessageStats.getErrorCode()));
                String errorMessage = sendMessageStats.getErrorMessage();
                if (errorMessage == null) {
                    errorMessage = "";
                }
                c06s.A00("error_message", errorMessage);
                c5v7.A06(c06s, l, strA0V);
            }
            C125785w0 c125785w0 = (C125785w0) C273418w.A0D(c44919LCl.A07);
            EnumC78313kS enumC78313kS = EnumC78313kS.A1l;
            C03R c03rA17 = C18N.A17(TraceFieldType.ErrorCode, String.valueOf(sendMessageStats.getErrorCode()));
            String errorMessage2 = sendMessageStats.getErrorMessage();
            c125785w0.A01(enumC78313kS, sendMessageStats.getIsSuccess() ? null : true, l, null, AbstractC93754aD.A0y("error_message", errorMessage2 != null ? errorMessage2 : "", c03rA17));
        }
        C44919LCl c44919LCl3 = this.A01;
        C44919LCl c44919LCl4 = C44919LCl.$redex_init_class;
        long jA0B = C18N.A0B(c44919LCl3.A0B, 72623352899962220L);
        if (C18N.A1X(AbstractC93744aC.A0L(c44919LCl3.A04), 36321121086031155L)) {
            jA0B = C18N.A0B(AbstractC93744aC.A0L(c44919LCl3.A04), 36602596065024360L);
        }
        if (!sendMessageStats.getIsSuccess()) {
            int i = this.A00;
            if (i < jA0B) {
                SignalingHandler signalingHandler = c44919LCl3.A0C;
                EnumC125695vq enumC125695vq = this.A02;
                int iA00 = AbstractC44916LCg.A00(enumC125695vq);
                MetricIdentifiers metricIdentifiersA00 = C44919LCl.A00(c44919LCl3, l);
                byte[] bArr = this.A04;
                signalingHandler.retryRingResponse(new SignalingMessage(0, iA00, metricIdentifiersA00, bArr, null, null, false, false, 0), new C44918LCk(c44919LCl3, enumC125695vq, l, bArr, i + 1));
                return;
            }
        }
        C5v7 c5v72 = (C5v7) C273418w.A0D(c44919LCl3.A06);
        boolean isSuccess2 = sendMessageStats.getIsSuccess();
        if (l != null) {
            C5v7.A00(c5v72).markerEnd(538654622, (int) l.longValue(), isSuccess2 ? (short) 2 : (short) 3);
        }
    }
}
