package p000X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class R7D implements InterfaceC56161Rx0 {
    public MediaCodec A00;
    public MediaFormat A01;
    public Surface A02;
    public final Handler A04;
    public final InterfaceC22229Ai7 A05;
    public final StringBuilder A06;
    public final int A07;
    public final C53771Qak A08;
    public final InterfaceC55865RrJ A09;
    public volatile boolean A0B;
    public volatile Integer A0A = C0RG.A0N;
    public boolean A03 = true;

    public R7D(Handler handler, InterfaceC22229Ai7 interfaceC22229Ai7, C53771Qak c53771Qak, InterfaceC55865RrJ interfaceC55865RrJ, int i) {
        this.A08 = c53771Qak;
        this.A09 = interfaceC55865RrJ;
        this.A04 = handler;
        this.A07 = i;
        this.A05 = interfaceC22229Ai7;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        this.A06 = sbA0k;
        sbA0k.append(hashCode());
        sbA0k.append(" ctor, ");
        c53771Qak.toString();
    }

    public static void A00(Handler handler, InterfaceC55800Rpu interfaceC55800Rpu, R7D r7d, String str, boolean z) {
        C51781P2m c51781P2m;
        MediaCodec mediaCodecA00;
        C53771Qak c53771Qak;
        int i;
        StringBuilder sb = r7d.A06;
        sb.append("(");
        sb.append(z);
        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sb.append(str);
        sb.append(")");
        sb.append("asyncPrepare, ");
        if (r7d.A0A != C0RG.A0N) {
            Integer num = r7d.A0A;
            c51781P2m = new C51781P2m(23102, AbstractC10760Rg.A0Z("Must only call prepare() on a stopped SurfaceVideoEncoder. Current state is: ", num != null ? Q6G.A00(num) : StrictModeDI.empty));
            c51781P2m.A04(TraceFieldType.CurrentState, Q6G.A00(r7d.A0A));
            c51781P2m.A04("method_invocation", sb.toString());
        } else if (!"video/avc".equals(str) || (i = (c53771Qak = r7d.A08).A02) == 3) {
            try {
                C53771Qak c53771Qak2 = r7d.A08;
                InterfaceC22229Ai7 interfaceC22229Ai7 = r7d.A05;
                if ("high".equalsIgnoreCase(c53771Qak2.A06)) {
                    MediaFormat mediaFormatA00 = null;
                    try {
                        mediaFormatA00 = AbstractC53612QSx.A00(c53771Qak2, str, true, c53771Qak2.A07, c53771Qak2.A08);
                        mediaCodecA00 = Q6H.A00(null, mediaFormatA00, str);
                    } catch (Exception e) {
                        C18960nH.A0I("SurfaceVideoEncoderImpl", "Error getting video encoder for high profile. Fall back to baseline", e);
                        C51781P2m c51781P2m2 = new C51781P2m(AbstractC10760Rg.A0Z("Failed to create high profile encoder, mime=", str), e, 23106);
                        interfaceC22229Ai7.DBQ("SurfaceVideoEncoderImpl", c51781P2m2);
                        HashMap mapA0w = AnonymousClass001.A0w();
                        AbstractC93744aC.A1M(c53771Qak2, "recording_video_encoder_config", mapA0w);
                        mapA0w.put("recording_video_encoder_format", mediaFormatA00 == null ? StrictModeDI.empty : mediaFormatA00.toString());
                        interfaceC22229Ai7.Bgm(c51781P2m2, "prepare_recording_video_failed", "SurfaceVideoEncoderImpl", "", "createMediaCodec", mapA0w, AbstractC165607oQ.A06(interfaceC22229Ai7));
                    }
                } else {
                    mediaCodecA00 = Q6H.A00(null, AbstractC53612QSx.A00(c53771Qak2, str, false, false, c53771Qak2.A08), str);
                }
                r7d.A00 = mediaCodecA00;
                r7d.A02 = mediaCodecA00.createInputSurface();
                r7d.A03 = true;
                r7d.A0A = C0RG.A00;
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
                    r7d.A05.DBQ("SurfaceVideoEncoderImpl", new C51781P2m("Failed to prepare, retrying", e2, 23104));
                    A00(handler, interfaceC55800Rpu, r7d, str2, !"video/avc".equals(str2));
                    return;
                }
                c51781P2m = new C51781P2m(23104, e2);
                A01(c51781P2m, r7d, e2);
            }
        } else {
            c51781P2m = new C51781P2m(23103, AbstractC10760Rg.A0C(c53771Qak.A01, i, "Trying to prepare HDR with AVC codec, which is not supported. Standard ", " transfer "));
        }
        AbstractC53611QSv.A00(handler, c51781P2m, interfaceC55800Rpu);
    }

    public static void A01(AbstractC52316PkX abstractC52316PkX, R7D r7d, Exception exc) {
        HashMap mapA00 = r7d.A08.A00();
        mapA00.put(TraceFieldType.CurrentState, Q6G.A00(r7d.A0A));
        mapA00.put("method_invocation", r7d.A06.toString());
        abstractC52316PkX.A05(mapA00);
        if (exc instanceof MediaCodec.CodecException) {
            AbstractC52316PkX.A03(abstractC52316PkX, exc);
        }
    }

    public static void A02(R7D r7d, boolean z) {
        long j = 0;
        try {
            MediaCodec mediaCodec = r7d.A00;
            C06D.A02(mediaCodec);
            ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (true) {
                if (r7d.A0A != C0RG.A01 && (r7d.A0A != C0RG.A0C || !z)) {
                    return;
                }
                int iDequeueOutputBuffer = r7d.A00.dequeueOutputBuffer(bufferInfo, 1000L);
                if (bufferInfo.size <= 0 && (bufferInfo.flags & 4) != 0) {
                    r7d.A00.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    break;
                }
                if (iDequeueOutputBuffer != -1) {
                    if (iDequeueOutputBuffer != -3) {
                        if (iDequeueOutputBuffer != -2) {
                            if (iDequeueOutputBuffer >= 0) {
                                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                                if (byteBuffer != null) {
                                    byteBuffer.position(bufferInfo.offset).limit(bufferInfo.size);
                                    int i = bufferInfo.flags;
                                    if ((i & 2) != 0) {
                                        bufferInfo.flags = 2;
                                        i = 2;
                                    }
                                    if (bufferInfo.size > 0) {
                                        if ((i & 2) == 0) {
                                            r7d.A09.BzL();
                                        }
                                        r7d.A09.BzC(bufferInfo, byteBuffer);
                                    }
                                    r7d.A00.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                    if ((bufferInfo.flags & 4) != 0) {
                                        break;
                                    } else {
                                        j++;
                                    }
                                } else {
                                    if (z) {
                                        r7d.A03 = true;
                                    }
                                    r7d.A09.C3L(AbstractC50864Ofz.A0n("encoderOutputBuffer %d was null", null, new Object[]{Integer.valueOf(iDequeueOutputBuffer)}), null);
                                    return;
                                }
                            } else {
                                if (z) {
                                    r7d.A03 = true;
                                }
                                r7d.A09.C3L(AbstractC50864Ofz.A0n("Unexpected result from encoder.dequeueOutputBuffer: %d", null, new Object[]{Integer.valueOf(iDequeueOutputBuffer)}), null);
                                return;
                            }
                        } else {
                            r7d.A01 = r7d.A00.getOutputFormat();
                        }
                    } else {
                        outputBuffers = r7d.A00.getOutputBuffers();
                    }
                }
            }
            r7d.A03 = true;
        } catch (Exception e) {
            if (z) {
                r7d.A03 = true;
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put(TraceFieldType.CurrentState, Q6G.A00(r7d.A0A));
            AbstractC44810L6p.A1O("is_end_of_stream", mapA0w, z);
            AbstractC44810L6p.A1N("frames_processed", mapA0w, 0L);
            mapA0w.put("method_invocation", r7d.A06.toString());
            if (e instanceof MediaCodec.CodecException) {
                AbstractC50865Og0.A1J((MediaCodec.CodecException) e, mapA0w);
            }
            r7d.A09.C3L(e, mapA0w);
        }
    }

    @Override // p000X.InterfaceC56161Rx0
    public Surface AtJ() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22012AeA
    public MediaFormat B3m() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56161Rx0
    public void CiZ(final Handler handler, final InterfaceC55800Rpu interfaceC55800Rpu, final String str) {
        this.A06.append("prepare, ");
        this.A04.post(new Runnable() { // from class: X.RUn
            public static final String __redex_internal_original_name = "SurfaceVideoEncoderImpl$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                R7D r7d = this;
                R7D.A00(handler, interfaceC55800Rpu, r7d, str, true);
            }
        });
    }

    @Override // p000X.InterfaceC56161Rx0
    public void DBd(final InterfaceC55800Rpu interfaceC55800Rpu, final Handler handler) {
        this.A06.append("start, ");
        this.A04.post(new Runnable() { // from class: X.RTX
            public static final String __redex_internal_original_name = "SurfaceVideoEncoderImpl$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                C51781P2m c51781P2m;
                final R7D r7d = this;
                InterfaceC55800Rpu interfaceC55800Rpu2 = interfaceC55800Rpu;
                Handler handler2 = handler;
                synchronized (r7d) {
                    StringBuilder sb = r7d.A06;
                    sb.append("asyncStart, ");
                    if (r7d.A0A != C0RG.A00) {
                        Integer num = r7d.A0A;
                        c51781P2m = new C51781P2m(23102, AbstractC10760Rg.A0Z("prepare() must be called before starting video encoding. Current state is: ", num != null ? Q6G.A00(num) : StrictModeDI.empty));
                        c51781P2m.A04(TraceFieldType.CurrentState, Q6G.A00(r7d.A0A));
                        c51781P2m.A04("method_invocation", sb.toString());
                    } else {
                        try {
                            MediaCodec mediaCodec = r7d.A00;
                            C06D.A02(mediaCodec);
                            mediaCodec.start();
                            r7d.A0A = C0RG.A01;
                            r7d.A03 = false;
                            r7d.A04.post(new Runnable() { // from class: X.RN2
                                public static final String __redex_internal_original_name = "SurfaceVideoEncoderImpl$$ExternalSyntheticLambda1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    R7D.A02(r7d, false);
                                }
                            });
                            sb.append("asyncStart end, ");
                            AbstractC53611QSv.A01(interfaceC55800Rpu2, handler2);
                        } catch (Exception e) {
                            c51781P2m = new C51781P2m(23105, e);
                            R7D.A01(c51781P2m, r7d, e);
                        }
                    }
                    AbstractC53611QSv.A00(handler2, c51781P2m, interfaceC55800Rpu2);
                }
            }
        });
    }

    @Override // p000X.InterfaceC56161Rx0
    public synchronized void DDA(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        this.A06.append("stop, ");
        this.A0B = C18O.A1W(this.A0A, C0RG.A01);
        this.A0A = C0RG.A0C;
        this.A04.post(new RunnableC54874RQz(new R5Z(handler, new C51781P2m(23303, "Timeout while stopping"), interfaceC55800Rpu, this.A07), this));
    }
}
