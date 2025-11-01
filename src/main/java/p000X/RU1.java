package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.ffmpeg.FFMpegAVStream;
import com.facebook.ffmpeg.FFMpegBufferInfo;
import com.facebook.ffmpeg.FFMpegMediaDemuxer;
import com.facebook.ffmpeg.FFMpegMediaFormat;
import com.facebook.ffmpeg.FFMpegMediaMuxer;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RU1 implements Runnable {
    public static final String __redex_internal_original_name = "VideoTrimmer$start$resizeThread$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MVH A01;
    public final /* synthetic */ SettableFuture A02;

    public RU1(FbUserSession fbUserSession, MVH mvh, SettableFuture settableFuture) {
        this.A00 = fbUserSession;
        this.A01 = mvh;
        this.A02 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() throws C79443ma {
        FFMpegMediaDemuxer fFMpegMediaDemuxer;
        FFMpegMediaMuxer fFMpegMediaMuxer;
        File file;
        Object next;
        int sampleData;
        try {
            QK0 qk0 = (QK0) AbstractC272018e.A05(148405);
            MVH mvh = this.A01;
            C24750yX.A0G(mvh, 1);
            try {
                QEW qew = qk0.A00;
                file = mvh.A03;
                fFMpegMediaDemuxer = new FFMpegMediaDemuxer(qew.A00, file.getPath());
                fFMpegMediaDemuxer.initialize();
            } catch (Throwable th) {
                th = th;
                fFMpegMediaDemuxer = null;
            }
            try {
                C53886Qi0 c53886Qi0 = qk0.A04;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int trackCount = fFMpegMediaDemuxer.getTrackCount();
                for (int i = 0; i < trackCount; i++) {
                    FFMpegMediaFormat trackFormat = fFMpegMediaDemuxer.getTrackFormat(i);
                    String strA0c = AnonymousClass001.A0c("mime", trackFormat.mMap);
                    C24750yX.A0C(strA0c);
                    if (C24750yX.A0W("video/", 1, strA0c)) {
                        C52543PpC c52543PpC = new C52543PpC();
                        c52543PpC.A02 = strA0c;
                        c52543PpC.A01 = trackFormat;
                        c52543PpC.A00 = i;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c52543PpC);
                    }
                }
                if (arrayListA0t.isEmpty()) {
                    throw new C79443ma("No video track");
                }
                Iterator it = arrayListA0t.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (C53886Qi0.A02.contains(((C52543PpC) next).A02)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C52543PpC c52543PpC2 = (C52543PpC) next;
                if (c52543PpC2 == null) {
                    throw new C79443ma(AbstractC10760Rg.A0Z("Unsupported video format. Contained ", C53886Qi0.A00(arrayListA0t)));
                }
                if (arrayListA0t.size() > 1) {
                    C273418w.A06(c53886Qi0.A00).DBI("FFMpegBasedVideoTrackExtractor_multiple_video_tracks", C53886Qi0.A00(arrayListA0t));
                }
                C52543PpC c52543PpCA01 = !mvh.A05 ? c53886Qi0.A01(fFMpegMediaDemuxer) : null;
                InterfaceC55713RnE interfaceC55713RnE = qk0.A03;
                Uri uriFromFile = Uri.fromFile(file);
                C24750yX.A0C(uriFromFile);
                EFY efyAT6 = interfaceC55713RnE.AT6(uriFromFile);
                long j = mvh.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                long j2 = mvh.A00 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                if (j < 0) {
                    j = 0;
                }
                if (j2 < 0) {
                    j2 = efyAT6.A0D * 1000;
                }
                int i2 = c52543PpC2.A00;
                fFMpegMediaDemuxer.selectTrack(i2);
                if (c52543PpCA01 != null) {
                    fFMpegMediaDemuxer.selectTrack(c52543PpCA01.A00);
                }
                fFMpegMediaDemuxer.seekTo(i2, j, 0);
                long sampleTime = fFMpegMediaDemuxer.getSampleTime();
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
                fFMpegMediaMuxer = new FFMpegMediaMuxer(qk0.A01.A00, mvh.A04.getPath(), false, null, -1, false, null);
                fFMpegMediaMuxer.initialize();
                try {
                    FFMpegMediaFormat fFMpegMediaFormat = c52543PpC2.A01;
                    FFMpegAVStream fFMpegAVStreamA00 = fFMpegMediaMuxer.A00(fFMpegMediaFormat, -1);
                    C24750yX.A0C(fFMpegAVStreamA00);
                    FFMpegAVStream fFMpegAVStreamA002 = c52543PpCA01 != null ? fFMpegMediaMuxer.A00(c52543PpCA01.A01, -1) : null;
                    fFMpegMediaMuxer.A01();
                    fFMpegAVStreamA00.setOrientationHint(efyAT6.A0B);
                    FFMpegBufferInfo fFMpegBufferInfo = new FFMpegBufferInfo();
                    ByteBuffer byteBuffer = fFMpegMediaFormat.getByteBuffer("csd-0");
                    C24750yX.A0C(byteBuffer);
                    int iCapacity = byteBuffer.capacity();
                    fFMpegBufferInfo.offset = 0;
                    fFMpegBufferInfo.size = iCapacity;
                    fFMpegBufferInfo.presentationTimeUs = 0L;
                    fFMpegBufferInfo.flags = 2;
                    fFMpegAVStreamA00.writeFrame(fFMpegBufferInfo, byteBuffer);
                    if (c52543PpCA01 != null) {
                        ByteBuffer byteBuffer2 = c52543PpCA01.A01.getByteBuffer("csd-0");
                        C24750yX.A0C(byteBuffer2);
                        int iCapacity2 = byteBuffer2.capacity();
                        fFMpegBufferInfo.offset = 0;
                        fFMpegBufferInfo.size = iCapacity2;
                        fFMpegBufferInfo.presentationTimeUs = 0L;
                        fFMpegBufferInfo.flags = 2;
                        if (fFMpegAVStreamA002 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        fFMpegAVStreamA002.writeFrame(fFMpegBufferInfo, byteBuffer2);
                    }
                    do {
                        long sampleTime2 = fFMpegMediaDemuxer.getSampleTime();
                        int sampleTrackIndex = fFMpegMediaDemuxer.getSampleTrackIndex();
                        int sampleFlags = fFMpegMediaDemuxer.getSampleFlags();
                        if (sampleTime2 > j2 || (sampleData = fFMpegMediaDemuxer.readSampleData(byteBufferAllocateDirect, 0)) == -1) {
                            break;
                        }
                        if (sampleTrackIndex == i2) {
                            fFMpegBufferInfo.offset = 0;
                            fFMpegBufferInfo.size = sampleData;
                            fFMpegBufferInfo.presentationTimeUs = sampleTime2 - sampleTime;
                            fFMpegBufferInfo.flags = sampleFlags;
                            fFMpegAVStreamA00.writeFrame(fFMpegBufferInfo, byteBufferAllocateDirect);
                        } else if (c52543PpCA01 != null && sampleTrackIndex == c52543PpCA01.A00) {
                            fFMpegBufferInfo.offset = 0;
                            fFMpegBufferInfo.size = sampleData;
                            fFMpegBufferInfo.presentationTimeUs = sampleTime2 - sampleTime;
                            fFMpegBufferInfo.flags = sampleFlags;
                            if (fFMpegAVStreamA002 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            fFMpegAVStreamA002.writeFrame(fFMpegBufferInfo, byteBufferAllocateDirect);
                        }
                    } while (fFMpegMediaDemuxer.advance());
                    fFMpegMediaDemuxer.release();
                    fFMpegMediaMuxer.A02();
                    this.A02.set(null);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C18960nH.A06(QK0.class, "Exception", th);
                        C273418w.A06(qk0.A02).softReport("VideoTrimOperation_Exception", th);
                        mvh.A04.delete();
                        Throwables.throwIfInstanceOf(th, C52299PkD.class);
                        String strA0b = AbstractC93764aE.A0b("Failed to resize video (", th.getMessage());
                        C24750yX.A0G(strA0b, 1);
                        throw new C52299PkD(strA0b, th);
                    } catch (Throwable th3) {
                        if (fFMpegMediaDemuxer != null) {
                            fFMpegMediaDemuxer.release();
                        }
                        if (fFMpegMediaMuxer != null) {
                            fFMpegMediaMuxer.A02();
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                fFMpegMediaMuxer = null;
                C18960nH.A06(QK0.class, "Exception", th);
                C273418w.A06(qk0.A02).softReport("VideoTrimOperation_Exception", th);
                mvh.A04.delete();
                Throwables.throwIfInstanceOf(th, C52299PkD.class);
                String strA0b2 = AbstractC93764aE.A0b("Failed to resize video (", th.getMessage());
                C24750yX.A0G(strA0b2, 1);
                throw new C52299PkD(strA0b2, th);
            }
        } catch (Throwable th5) {
            this.A02.setException(th5);
        }
    }
}
