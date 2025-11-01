package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R7C implements InterfaceC56161Rx0 {
    public int A00;
    public MediaCodec.Callback A01;
    public MediaCodec A02;
    public MediaFormat A03;
    public Handler A04;
    public Handler A05;
    public InterfaceC55800Rpu A06;
    public InterfaceC22331Ajs A07;
    public InterfaceC22229Ai7 A08;
    public C53771Qak A09;
    public InterfaceC55865RrJ A0A;
    public StringBuilder A0B;
    public boolean A0C;
    public Surface A0D;
    public volatile Integer A0E;

    public static void A00(Handler handler, InterfaceC55800Rpu interfaceC55800Rpu, R7C r7c) {
        MediaCodec mediaCodec;
        StringBuilder sb = r7c.A0B;
        sb.append("handleFinishedEncoding, ");
        r7c.A06 = null;
        r7c.A05 = null;
        if (interfaceC55800Rpu == null || handler == null) {
            return;
        }
        try {
            Surface surface = r7c.A0D;
            if (surface != null) {
                surface.release();
            }
            MediaCodec mediaCodec2 = r7c.A02;
            if (mediaCodec2 != null) {
                if (r7c.A0C) {
                    Exception excA01 = QTC.A01(mediaCodec2);
                    Exception excA00 = QTC.A00(mediaCodec2);
                    if (excA01 != null) {
                        throw excA01;
                    }
                    if (excA00 != null) {
                        throw excA00;
                    }
                } else {
                    mediaCodec2.stop();
                    r7c.A02.release();
                }
            }
            r7c.A0E = C0RG.A0N;
            r7c.A02 = null;
            r7c.A0D = null;
            r7c.A03 = null;
            sb.append("asyncStop end, ");
            AbstractC53611QSv.A01(interfaceC55800Rpu, handler);
        } catch (Exception e) {
            C51781P2m c51781P2m = new C51781P2m(23303, e);
            A02(c51781P2m, r7c, e);
            if (!r7c.A0C && (mediaCodec = r7c.A02) != null) {
                try {
                    mediaCodec.release();
                } catch (Exception unused) {
                }
            }
            r7c.A0E = C0RG.A0N;
            r7c.A02 = null;
            r7c.A0D = null;
            r7c.A03 = null;
            AbstractC53611QSv.A00(handler, c51781P2m, interfaceC55800Rpu);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.media.MediaFormat] */
    public static void A01(Handler handler, InterfaceC55800Rpu interfaceC55800Rpu, R7C r7c, String str, boolean z) {
        C51781P2m c51781P2m;
        MediaFormat mediaFormatA00;
        C53771Qak c53771Qak;
        int i;
        StringBuilder sb = r7c.A0B;
        sb.append("(");
        sb.append(z);
        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sb.append(str);
        sb.append(")");
        sb.append("asyncPrepare, ");
        if (r7c.A0E != C0RG.A0N) {
            Integer num = r7c.A0E;
            c51781P2m = new C51781P2m(23102, AbstractC10760Rg.A0Z("Must only call prepare() on a stopped SurfaceVideoEncoder. Current state is: ", num != null ? Q6G.A00(num) : StrictModeDI.empty));
            c51781P2m.A04(TraceFieldType.CurrentState, Q6G.A00(r7c.A0E));
            c51781P2m.A04("method_invocation", sb.toString());
        } else if (!"video/avc".equals(str) || (i = (c53771Qak = r7c.A09).A02) == 3) {
            boolean z2 = false;
            ?? A00 = 0;
            try {
                C53771Qak c53771Qak2 = r7c.A09;
                InterfaceC22229Ai7 interfaceC22229Ai7 = r7c.A08;
                if ("high".equalsIgnoreCase(c53771Qak2.A06)) {
                    try {
                        A00 = AbstractC53612QSx.A00(c53771Qak2, str, true, c53771Qak2.A07, c53771Qak2.A08);
                        mediaFormatA00 = A00;
                    } catch (Exception e) {
                        C18960nH.A0I("AsyncSurfaceVideoEncoderImpl", "Error getting video encoder for high profile. Fall back to baseline", e);
                        C51781P2m c51781P2m2 = new C51781P2m(AbstractC10760Rg.A0Z("Failed to create high profile encoder, mime=", str), e, 23106);
                        interfaceC22229Ai7.DBQ("AsyncSurfaceVideoEncoderImpl", c51781P2m2);
                        HashMap mapA0w = AnonymousClass001.A0w();
                        AbstractC93744aC.A1M(c53771Qak2, "recording_video_encoder_config", mapA0w);
                        mapA0w.put("recording_video_encoder_format", StrictModeDI.empty);
                        interfaceC22229Ai7.Bgm(c51781P2m2, "prepare_recording_video_failed", "AsyncSurfaceVideoEncoderImpl", "", "createMediaCodec", mapA0w, AbstractC165607oQ.A06(interfaceC22229Ai7));
                        z2 = A00;
                    }
                } else {
                    mediaFormatA00 = AbstractC53612QSx.A00(c53771Qak2, str, z2, z2, c53771Qak2.A08);
                }
                MediaCodec mediaCodecA00 = Q6H.A00(r7c.A01, mediaFormatA00, str);
                r7c.A02 = mediaCodecA00;
                Map mapA3s = interfaceC22229Ai7.Any().A3s();
                mapA3s.putAll(c53771Qak2.A00());
                AbstractC53612QSx.A01(mediaFormatA00, "requested_output", mapA3s);
                try {
                    AbstractC53612QSx.A01(mediaCodecA00.getOutputFormat(), "output", mapA3s);
                } catch (Exception unused) {
                }
                long jA06 = AbstractC165607oQ.A06(interfaceC22229Ai7);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("");
                interfaceC22229Ai7.Bgm(null, "prepare_recording_video_create_codec", "AsyncSurfaceVideoEncoderImpl", AnonymousClass001.A0b(mediaCodecA00.getMetrics(), sbA0k), null, mapA3s, jA06);
                r7c.A0D = r7c.A02.createInputSurface();
                r7c.A0E = C0RG.A00;
                sb.append("asyncPrepare end, ");
                AbstractC53611QSv.A01(interfaceC55800Rpu, handler);
                return;
            } catch (Exception e2) {
                if (z) {
                    String str2 = str;
                    if ("video/av01".equals(str)) {
                        str2 = "video/hevc";
                    }
                    if ("video/hevc".equals(str)) {
                        str2 = "video/avc";
                    }
                    r7c.A08.DBQ("AsyncSurfaceVideoEncoderImpl", new C51781P2m("Failed to prepare, retrying", e2, 23104));
                    A01(handler, interfaceC55800Rpu, r7c, str2, !"video/avc".equals(str2));
                    return;
                }
                c51781P2m = new C51781P2m(23104, e2);
                A02(c51781P2m, r7c, e2);
            }
        } else {
            c51781P2m = new C51781P2m(23103, AbstractC10760Rg.A0C(c53771Qak.A01, i, "Trying to prepare HDR with AVC codec, which is not supported. Standard ", " transfer "));
        }
        AbstractC53611QSv.A00(handler, c51781P2m, interfaceC55800Rpu);
    }

    public static void A02(AbstractC52316PkX abstractC52316PkX, R7C r7c, Exception exc) {
        HashMap mapA00 = r7c.A09.A00();
        mapA00.put(TraceFieldType.CurrentState, Q6G.A00(r7c.A0E));
        mapA00.put("method_invocation", r7c.A0B.toString());
        abstractC52316PkX.A05(mapA00);
        if (exc instanceof MediaCodec.CodecException) {
            AbstractC52316PkX.A03(abstractC52316PkX, exc);
        }
    }

    @Override // p000X.InterfaceC56161Rx0
    public Surface AtJ() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC22012AeA
    public MediaFormat B3m() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56161Rx0
    public void CiZ(final Handler handler, final InterfaceC55800Rpu interfaceC55800Rpu, final String str) {
        this.A0B.append("prepare, ");
        this.A04.post(new Runnable() { // from class: X.RUm
            public static final String __redex_internal_original_name = "AsyncSurfaceVideoEncoderImpl$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                R7C r7c = this;
                R7C.A01(handler, interfaceC55800Rpu, r7c, str, true);
            }
        });
    }

    @Override // p000X.InterfaceC56161Rx0
    public void DBd(final InterfaceC55800Rpu interfaceC55800Rpu, final Handler handler) {
        this.A0B.append("start, ");
        this.A04.post(new Runnable() { // from class: X.RTW
            public static final String __redex_internal_original_name = "AsyncSurfaceVideoEncoderImpl$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C51781P2m c51781P2m;
                R7C r7c = this;
                InterfaceC55800Rpu interfaceC55800Rpu2 = interfaceC55800Rpu;
                Handler handler2 = handler;
                synchronized (r7c) {
                    StringBuilder sb = r7c.A0B;
                    sb.append("asyncStart, ");
                    if (r7c.A0E != C0RG.A00) {
                        Integer num = r7c.A0E;
                        c51781P2m = new C51781P2m(23102, AbstractC10760Rg.A0Z("prepare() must be called before starting video encoding. Current state is: ", num != null ? Q6G.A00(num) : StrictModeDI.empty));
                        c51781P2m.A04(TraceFieldType.CurrentState, Q6G.A00(r7c.A0E));
                        c51781P2m.A04("method_invocation", sb.toString());
                    } else {
                        try {
                            MediaCodec mediaCodec = r7c.A02;
                            C06D.A02(mediaCodec);
                            mediaCodec.start();
                            r7c.A0E = C0RG.A01;
                            sb.append("asyncStart end, ");
                            AbstractC53611QSv.A01(interfaceC55800Rpu2, handler2);
                        } catch (Exception e) {
                            c51781P2m = new C51781P2m(23105, e);
                            R7C.A02(c51781P2m, r7c, e);
                        }
                    }
                    AbstractC53611QSv.A00(handler2, c51781P2m, interfaceC55800Rpu2);
                }
            }
        });
    }

    @Override // p000X.InterfaceC56161Rx0
    public synchronized void DDA(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        this.A0B.append("stop, ");
        Integer num = this.A0E;
        Integer num2 = C0RG.A0C;
        if (num == num2 || this.A0E == C0RG.A0N) {
            AbstractC53611QSv.A01(interfaceC55800Rpu, handler);
        } else if (this.A0E == C0RG.A00) {
            A00(handler, interfaceC55800Rpu, this);
        } else {
            this.A0E = num2;
            this.A04.post(new RunnableC54873RQy(new R5Z(handler, new C51781P2m(23303, "Timeout while stopping"), interfaceC55800Rpu, this.A00), this));
        }
    }
}
