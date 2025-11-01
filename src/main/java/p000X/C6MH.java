package p000X;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseBooleanArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.6MH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MH implements InterfaceC55964RtM, InterfaceC164407m7 {
    public int A00;
    public int A03;
    public int A04;
    public PlaybackMetrics.Builder A05;
    public C132756Mc A06;
    public C132756Mc A07;
    public C132756Mc A08;
    public C52294Pk8 A09;
    public C6PF A0A;
    public C6PF A0B;
    public C6PF A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public String A0G;
    public final Context A0I;
    public final InterfaceC55928Rse A0J;
    public final PlaybackSession A0L;
    public final Executor A0K = C6N6.A00();
    public final C6LW A0N = new C6LW();
    public final C6LS A0M = new C6LS();
    public final HashMap A0O = new HashMap();
    public final HashMap A0P = new HashMap();
    public final long A0H = SystemClock.elapsedRealtime();
    public int A02 = 0;
    public int A01 = 0;

    public C6MH(Context context, PlaybackSession playbackSession) {
        this.A0I = context.getApplicationContext();
        this.A0L = playbackSession;
        C6N9 c6n9 = new C6N9();
        this.A0J = c6n9;
        c6n9.A02 = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7Ph A00(Context context, C52294Pk8 c52294Pk8, boolean z) throws NumberFormatException {
        int i;
        boolean zA1P;
        int i2;
        int errorCode;
        C7Ph c7Ph;
        int iA04 = 0;
        if (c52294Pk8.errorCode != 1001) {
            if (c52294Pk8 instanceof Ot0) {
                Ot0 ot0 = (Ot0) c52294Pk8;
                zA1P = AnonymousClass001.A1P(ot0.type, 1);
                i = ot0.rendererFormatSupport;
            } else {
                i = 0;
                zA1P = false;
            }
            Throwable cause = c52294Pk8.getCause();
            AbstractC116205dI.A01(cause);
            i2 = 23;
            if (cause instanceof IOException) {
                if (cause instanceof C127345zI) {
                    iA04 = ((C127345zI) cause).responseCode;
                    i2 = 5;
                } else if (cause instanceof C152217Ae) {
                    i2 = 11;
                    if (z) {
                        i2 = 10;
                    }
                } else {
                    boolean z2 = cause instanceof OlL;
                    if (z2 || (cause instanceof C51431OtE)) {
                        if (C6NO.A00(context).A04() == 1) {
                            c7Ph = new C7Ph();
                            c7Ph.A00 = 3;
                            c7Ph.A01 = iA04;
                        } else {
                            Throwable cause2 = cause.getCause();
                            if (cause2 instanceof UnknownHostException) {
                                i2 = 6;
                            } else if (cause2 instanceof SocketTimeoutException) {
                                i2 = 7;
                            } else if (z2) {
                                i2 = 4;
                                if (((OlL) cause).type != 1) {
                                    i2 = 8;
                                }
                            }
                        }
                    } else if (c52294Pk8.errorCode == 1002) {
                        i2 = 21;
                    } else if (cause instanceof C155117Mh) {
                        Throwable cause3 = cause.getCause();
                        AbstractC116205dI.A01(cause3);
                        if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                            errorCode = Util.A04(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                            switch (Util.A02(errorCode)) {
                                case 6002:
                                    i2 = 24;
                                    break;
                                case 6003:
                                    i2 = 28;
                                    break;
                                case 6004:
                                    i2 = 25;
                                    break;
                                case 6005:
                                    i2 = 26;
                                    break;
                                default:
                                    i2 = 27;
                                    break;
                            }
                            c7Ph = new C7Ph();
                            c7Ph.A00 = i2;
                            c7Ph.A01 = errorCode;
                        } else if (cause3 instanceof MediaDrmResetException) {
                            i2 = 27;
                        } else if (cause3 instanceof NotProvisionedException) {
                            i2 = 24;
                        } else if (cause3 instanceof DeniedByServerException) {
                            i2 = 29;
                        } else if (!(cause3 instanceof C52304PkI)) {
                            i2 = 30;
                            if (cause3 instanceof C52279Pjm) {
                                i2 = 28;
                            }
                        }
                    } else if ((cause instanceof C7C7) && (cause.getCause() instanceof FileNotFoundException)) {
                        Throwable cause4 = cause.getCause();
                        AbstractC116205dI.A01(cause4);
                        Throwable cause5 = cause4.getCause();
                        if (cause5 instanceof ErrnoException) {
                            i2 = 32;
                            if (((ErrnoException) cause5).errno != OsConstants.EACCES) {
                                i2 = 31;
                            }
                        }
                    } else {
                        i2 = 9;
                    }
                }
            } else if (zA1P) {
                if (i == 0 || i == 1) {
                    i2 = 35;
                } else if (i == 3) {
                    i2 = 15;
                } else if (i != 2) {
                }
            } else if (cause instanceof C52314PkU) {
                iA04 = Util.A04(((C52314PkU) cause).diagnosticInfo);
                i2 = 13;
            } else {
                i2 = 14;
                if (cause instanceof C51436OtJ) {
                    errorCode = ((C51436OtJ) cause).errorCode;
                    c7Ph = new C7Ph();
                    c7Ph.A00 = i2;
                    c7Ph.A01 = errorCode;
                } else if (!(cause instanceof OutOfMemoryError)) {
                    if (cause instanceof C52310PkP) {
                        iA04 = ((C52310PkP) cause).audioTrackState;
                        i2 = 17;
                    } else if (cause instanceof C155227Mv) {
                        iA04 = ((C155227Mv) cause).errorCode;
                        i2 = 18;
                    } else if (cause instanceof MediaCodec.CryptoException) {
                        errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                        switch (Util.A02(errorCode)) {
                        }
                        c7Ph = new C7Ph();
                        c7Ph.A00 = i2;
                        c7Ph.A01 = errorCode;
                    } else {
                        i2 = 22;
                    }
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c7Ph;
        }
        i2 = 20;
        c7Ph = new C7Ph();
        c7Ph.A00 = i2;
        c7Ph.A01 = iA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7Ph;
    }

    public static C6MH A01(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new C6MH(context, mediaMetricsManager.createPlaybackSession());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02() {
        PlaybackMetrics.Builder builder = this.A05;
        if (builder != null && this.A0F) {
            builder.setAudioUnderrunCount(this.A00);
            this.A05.setVideoFramesDropped(0);
            this.A05.setVideoFramesPlayed(0);
            Number number = (Number) this.A0P.get(this.A0G);
            this.A05.setNetworkTransferDurationMillis(number == null ? 0L : number.longValue());
            Number number2 = (Number) this.A0O.get(this.A0G);
            this.A05.setNetworkBytesRead(number2 == null ? 0L : number2.longValue());
            PlaybackMetrics.Builder builder2 = this.A05;
            if (number2 != null) {
                int i = number2.longValue() <= 0 ? 0 : 1;
                builder2.setStreamSource(i);
                final PlaybackMetrics playbackMetricsBuild = this.A05.build();
                this.A0K.execute(new Runnable() { // from class: X.RPU
                    public static final String __redex_internal_original_name = "MediaMetricsListener$$ExternalSyntheticLambda3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A09(playbackMetricsBuild);
                    }
                });
            }
        }
        this.A05 = null;
        this.A0G = null;
        this.A00 = 0;
        this.A08 = null;
        this.A06 = null;
        this.A07 = null;
        this.A0F = false;
    }

    private void A03(C132756Mc c132756Mc, int i, int i2, long j) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.A0H);
        if (c132756Mc != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i2 != 1 ? i2 != 2 ? i2 != 3 ? 1 : 4 : 3 : 2);
            String str = c132756Mc.A0X;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c132756Mc.A0b;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c132756Mc.A0W;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = c132756Mc.A05;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = c132756Mc.A0Q;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = c132756Mc.A0D;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = c132756Mc.A06;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = c132756Mc.A0L;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = c132756Mc.A0a;
            if (str4 != null) {
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = c132756Mc.A01;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.A0F = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.A0K.execute(new Runnable() { // from class: X.6PH
            public static final String __redex_internal_original_name = "MediaMetricsListener$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                this.A0B(trackChangeEventBuild);
            }
        });
    }

    private void A04(Timeline timeline, C132726Lz c132726Lz) {
        int iA06;
        int i;
        PlaybackMetrics.Builder builder = this.A05;
        if (c132726Lz == null || (iA06 = timeline.A06(c132726Lz.A04)) == -1) {
            return;
        }
        C6LS c6ls = this.A0M;
        timeline.A0E(c6ls, iA06, false);
        int i2 = c6ls.A00;
        C6LW c6lw = this.A0N;
        timeline.A0F(c6lw, i2, 0L);
        C132496Lc c132496Lc = c6lw.A09.A03;
        if (c132496Lc == null) {
            i = 0;
        } else {
            int iA03 = Util.A03(c132496Lc.A01, c132496Lc.A06);
            i = 3;
            if (iA03 != 0) {
                i = 1;
                if (iA03 == 1) {
                    i = 5;
                } else if (iA03 == 2) {
                    i = 4;
                }
            }
        }
        builder.setStreamType(i);
        long j = c6lw.A03;
        if (j != -9223372036854775807L && !c6lw.A0E && !c6lw.A0D && c6lw.A08 == null) {
            builder.setMediaDurationMillis(Util.A0C(j));
        }
        builder.setPlaybackType(c6lw.A08 != null ? 2 : 1);
        this.A0F = true;
    }

    private boolean A05(C6PF c6pf) {
        String str;
        if (c6pf == null) {
            return false;
        }
        String str2 = c6pf.A02;
        C6N9 c6n9 = (C6N9) this.A0J;
        synchronized (c6n9) {
            str = c6n9.A03;
        }
        return str2.equals(str);
    }

    public LogSessionId A06() {
        return this.A0L.getSessionId();
    }

    public /* synthetic */ void A07(NetworkEvent networkEvent) {
        this.A0L.reportNetworkEvent(networkEvent);
    }

    public /* synthetic */ void A08(PlaybackErrorEvent playbackErrorEvent) {
        this.A0L.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public /* synthetic */ void A09(PlaybackMetrics playbackMetrics) {
        this.A0L.reportPlaybackMetrics(playbackMetrics);
    }

    public /* synthetic */ void A0A(PlaybackStateEvent playbackStateEvent) {
        this.A0L.reportPlaybackStateEvent(playbackStateEvent);
    }

    public /* synthetic */ void A0B(TrackChangeEvent trackChangeEvent) {
        this.A0L.reportTrackChangeEvent(trackChangeEvent);
    }

    @Override // p000X.InterfaceC164407m7
    public void BoE(String str) {
    }

    @Override // p000X.InterfaceC55964RtM
    public void Br2(C6NK c6nk, int i, long j) {
        String str;
        C132726Lz c132726Lz = c6nk.A09;
        if (c132726Lz != null) {
            InterfaceC55928Rse interfaceC55928Rse = this.A0J;
            Timeline timeline = c6nk.A07;
            C6N9 c6n9 = (C6N9) interfaceC55928Rse;
            synchronized (c6n9) {
                str = C6N9.A00(c6n9, c132726Lz, timeline.A0B(c6n9.A04, c132726Lz.A04).A00).A05;
            }
            HashMap map = this.A0O;
            Number number = (Number) map.get(str);
            HashMap map2 = this.A0P;
            Number number2 = (Number) map2.get(str);
            AbstractC93734aB.A1T(str, map, (number == null ? 0L : number.longValue()) + j);
            AbstractC93734aB.A1T(str, map2, (number2 != null ? number2.longValue() : 0L) + i);
        }
    }

    @Override // p000X.InterfaceC55964RtM
    public void C1o(C6NK c6nk, C6O3 c6o3) {
        String str;
        C132726Lz c132726Lz = c6nk.A09;
        if (c132726Lz != null) {
            C132756Mc c132756Mc = c6o3.A05;
            AbstractC116205dI.A01(c132756Mc);
            int i = c6o3.A01;
            InterfaceC55928Rse interfaceC55928Rse = this.A0J;
            Timeline timeline = c6nk.A07;
            C6N9 c6n9 = (C6N9) interfaceC55928Rse;
            synchronized (c6n9) {
                str = C6N9.A00(c6n9, c132726Lz, timeline.A0B(c6n9.A04, c132726Lz.A04).A00).A05;
            }
            C6PF c6pf = new C6PF(c132756Mc, str, i);
            int i2 = c6o3.A02;
            if (i2 != 0) {
                if (i2 == 1) {
                    this.A0A = c6pf;
                    return;
                } else if (i2 != 2) {
                    if (i2 == 3) {
                        this.A0B = c6pf;
                        return;
                    }
                    return;
                }
            }
            this.A0C = c6pf;
        }
    }

    @Override // p000X.InterfaceC55964RtM
    public /* synthetic */ void C2F(Exception exc) {
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c8  */
    @Override // p000X.InterfaceC55964RtM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C3i(InterfaceC165017nC interfaceC165017nC, C6NM c6nm) throws NumberFormatException {
        int i;
        int i2;
        DrmInitData drmInitData;
        int i3;
        SparseBooleanArray sparseBooleanArray = c6nm.A00.A00;
        if (sparseBooleanArray.size() != 0) {
            for (int i4 = 0; i4 < sparseBooleanArray.size(); i4++) {
                int size = sparseBooleanArray.size();
                if (i4 < 0 || i4 >= size) {
                    AbstractC116205dI.A00(i4, size);
                }
                int iKeyAt = sparseBooleanArray.keyAt(i4);
                C6NK c6nkA00 = c6nm.A00(iKeyAt);
                if (iKeyAt == 0) {
                    this.A0J.DJC(c6nkA00);
                } else {
                    InterfaceC55928Rse interfaceC55928Rse = this.A0J;
                    if (iKeyAt == 11) {
                        interfaceC55928Rse.DJB(c6nkA00, this.A03);
                    } else {
                        interfaceC55928Rse.DJ9(c6nkA00);
                    }
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (sparseBooleanArray.get(0)) {
                C6NK c6nkA002 = c6nm.A00(0);
                if (this.A05 != null) {
                    A04(c6nkA002.A07, c6nkA002.A09);
                }
            }
            if (sparseBooleanArray.get(2) && this.A05 != null) {
                C132586Ll c132586Ll = (C132586Ll) interfaceC165017nC;
                C132586Ll.A0E(c132586Ll);
                C4GG it = c132586Ll.A0G.A0A.A01.A00.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C6P0 c6p0 = (C6P0) it.next();
                    for (int i5 = 0; i5 < c6p0.A00; i5++) {
                        if (c6p0.A02[i5] && (drmInitData = c6p0.A01.A04[i5].A0T) != null) {
                            PlaybackMetrics.Builder builder = this.A05;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= drmInitData.A00) {
                                    i3 = 1;
                                    break;
                                }
                                UUID uuid = drmInitData.A02[i6].A02;
                                if (uuid.equals(AbstractC51151Ol2.A04)) {
                                    i3 = 3;
                                    break;
                                } else if (uuid.equals(AbstractC51151Ol2.A02)) {
                                    i3 = 2;
                                    break;
                                } else {
                                    if (uuid.equals(AbstractC51151Ol2.A00)) {
                                        i3 = 6;
                                        break;
                                    }
                                    i6++;
                                }
                            }
                            builder.setDrmType(i3);
                        }
                    }
                }
            }
            if (sparseBooleanArray.get(1011)) {
                this.A00++;
            }
            C52294Pk8 c52294Pk8 = this.A09;
            if (c52294Pk8 != null) {
                C7Ph c7PhA00 = A00(this.A0I, c52294Pk8, AnonymousClass001.A1P(this.A04, 4));
                final PlaybackErrorEvent playbackErrorEventBuild = new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.A0H).setErrorCode(c7PhA00.A00).setSubErrorCode(c7PhA00.A01).setException(c52294Pk8).build();
                this.A0K.execute(new Runnable() { // from class: X.RPT
                    public static final String __redex_internal_original_name = "MediaMetricsListener$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A08(playbackErrorEventBuild);
                    }
                });
                this.A0F = true;
                this.A09 = null;
            }
            if (sparseBooleanArray.get(2)) {
                C132586Ll c132586Ll2 = (C132586Ll) interfaceC165017nC;
                C132586Ll.A0E(c132586Ll2);
                C132656Ls c132656Ls = c132586Ll2.A0G.A0A.A01;
                boolean zA00 = c132656Ls.A00(2);
                boolean zA002 = c132656Ls.A00(1);
                boolean zA003 = c132656Ls.A00(3);
                if (zA00) {
                    if (!zA002 && !AbstractC57752iI.A00(this.A06, null)) {
                        int i7 = this.A06 == null ? 1 : 0;
                        this.A06 = null;
                        A03(null, 0, i7, jElapsedRealtime);
                    }
                    if (!zA003 && !AbstractC57752iI.A00(this.A07, null)) {
                        boolean zA1T = AnonymousClass001.A1T(this.A07);
                        this.A07 = null;
                        A03(null, 2, zA1T ? 1 : 0, jElapsedRealtime);
                    }
                } else if (zA002 || zA003) {
                    if (!AbstractC57752iI.A00(this.A08, null)) {
                        boolean zA1T2 = AnonymousClass001.A1T(this.A08);
                        this.A08 = null;
                        A03(null, 1, zA1T2 ? 1 : 0, jElapsedRealtime);
                    }
                    if (!zA002) {
                        if (this.A06 == null) {
                        }
                        this.A06 = null;
                        A03(null, 0, i7, jElapsedRealtime);
                    }
                    if (!zA003) {
                        boolean zA1T3 = AnonymousClass001.A1T(this.A07);
                        this.A07 = null;
                        A03(null, 2, zA1T3 ? 1 : 0, jElapsedRealtime);
                    }
                }
            }
            if (A05(this.A0C)) {
                C6PF c6pf = this.A0C;
                C132756Mc c132756Mc = c6pf.A01;
                if (c132756Mc.A0D != -1) {
                    int i8 = c6pf.A00;
                    if (!AbstractC57752iI.A00(this.A08, c132756Mc)) {
                        if (this.A08 == null) {
                            int i9 = i8 != 0 ? i8 : 1;
                            this.A08 = c132756Mc;
                            A03(c132756Mc, 1, i9, jElapsedRealtime);
                        }
                    }
                    this.A0C = null;
                }
            }
            if (A05(this.A0A)) {
                C6PF c6pf2 = this.A0A;
                C132756Mc c132756Mc2 = c6pf2.A01;
                int i10 = c6pf2.A00;
                if (!AbstractC57752iI.A00(this.A06, c132756Mc2)) {
                    if (this.A06 == null) {
                        int i11 = i10 != 0 ? i10 : 1;
                        this.A06 = c132756Mc2;
                        A03(c132756Mc2, 0, i11, jElapsedRealtime);
                    }
                }
                this.A0A = null;
            }
            if (A05(this.A0B)) {
                C6PF c6pf3 = this.A0B;
                C132756Mc c132756Mc3 = c6pf3.A01;
                int i12 = c6pf3.A00;
                if (!AbstractC57752iI.A00(this.A07, c132756Mc3)) {
                    if (this.A07 == null) {
                        int i13 = i12 != 0 ? i12 : 1;
                        this.A07 = c132756Mc3;
                        A03(c132756Mc3, 2, i13, jElapsedRealtime);
                    }
                }
                this.A0B = null;
            }
            switch (C6NO.A00(this.A0I).A04()) {
                case 0:
                    i = 0;
                    break;
                case 1:
                    i = 9;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 5;
                    break;
                case 5:
                    i = 6;
                    break;
                case 6:
                case 8:
                default:
                    i = 1;
                    break;
                case 7:
                    i = 3;
                    break;
                case 9:
                    i = 8;
                    break;
                case 10:
                    i = 7;
                    break;
            }
            if (i != this.A01) {
                this.A01 = i;
                final NetworkEvent networkEventBuild = new NetworkEvent.Builder().setNetworkType(i).setTimeSinceCreatedMillis(jElapsedRealtime - this.A0H).build();
                this.A0K.execute(new Runnable() { // from class: X.6O5
                    public static final String __redex_internal_original_name = "MediaMetricsListener$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A07(networkEventBuild);
                    }
                });
            }
            if (interfaceC165017nC.B67() != 2) {
                this.A0E = false;
            }
            C132586Ll c132586Ll3 = (C132586Ll) interfaceC165017nC;
            C132586Ll.A0E(c132586Ll3);
            if (c132586Ll3.A0G.A06 == null) {
                this.A0D = false;
            } else if (sparseBooleanArray.get(10)) {
                this.A0D = true;
            }
            int iB67 = interfaceC165017nC.B67();
            if (this.A0E) {
                i2 = 5;
            } else if (this.A0D) {
                i2 = 13;
            } else {
                i2 = 11;
                if (iB67 != 4) {
                    i2 = 12;
                    int i14 = 2;
                    if (iB67 == 2) {
                        int i15 = this.A02;
                        if (i15 == 0 || i15 == 2 || i15 == 12) {
                            i2 = i14;
                        } else if (interfaceC165017nC.B5x()) {
                            i2 = 6;
                            if (interfaceC165017nC.B68() != 0) {
                                i2 = 10;
                            }
                        } else {
                            i2 = 7;
                        }
                    } else {
                        i14 = 3;
                        if (iB67 == 3) {
                            if (interfaceC165017nC.B5x()) {
                                if (interfaceC165017nC.B68() != 0) {
                                    i14 = 9;
                                }
                                i2 = i14;
                            } else {
                                i2 = 4;
                            }
                        } else if (iB67 != 1 || this.A02 == 0) {
                            i2 = this.A02;
                        }
                    }
                }
            }
            if (this.A02 != i2) {
                this.A02 = i2;
                this.A0F = true;
                final PlaybackStateEvent playbackStateEventBuild = new PlaybackStateEvent.Builder().setState(this.A02).setTimeSinceCreatedMillis(jElapsedRealtime - this.A0H).build();
                this.A0K.execute(new Runnable() { // from class: X.6O8
                    public static final String __redex_internal_original_name = "MediaMetricsListener$$ExternalSyntheticLambda4";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A0A(playbackStateEventBuild);
                    }
                });
            }
            if (sparseBooleanArray.get(1028)) {
                this.A0J.AUe(c6nm.A00(1028));
            }
        }
    }

    @Override // p000X.InterfaceC55964RtM
    public void CCH(C6O3 c6o3, IOException iOException) {
        this.A04 = c6o3.A00;
    }

    @Override // p000X.InterfaceC55964RtM
    public void CKx(C52294Pk8 c52294Pk8) {
        this.A09 = c52294Pk8;
    }

    @Override // p000X.InterfaceC55964RtM
    public void CLG(C7TR c7tr, int i) {
        if (i == 1) {
            this.A0E = true;
        }
        this.A03 = i;
    }

    @Override // p000X.InterfaceC164407m7
    public void CTf(C6NK c6nk, String str) {
        C132726Lz c132726Lz = c6nk.A09;
        if (c132726Lz == null || !c132726Lz.A00()) {
            A02();
            this.A0G = str;
            this.A05 = new PlaybackMetrics.Builder().setPlayerName("ExoPlayer").setPlayerVersion("2.8.1");
            A04(c6nk.A07, c132726Lz);
        }
    }

    @Override // p000X.InterfaceC164407m7
    public void CTh(C6NK c6nk, String str) {
    }

    @Override // p000X.InterfaceC164407m7
    public void CTk(C6NK c6nk, String str, boolean z) {
        C132726Lz c132726Lz = c6nk.A09;
        if ((c132726Lz == null || !c132726Lz.A00()) && str.equals(this.A0G)) {
            A02();
        }
        this.A0P.remove(str);
        this.A0O.remove(str);
    }
}
