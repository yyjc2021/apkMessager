package p000X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioPlatformComponentHostImpl;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes10.dex */
public final class RLT implements Runnable {
    public static final String __redex_internal_original_name = "AudioDecoder$1";
    public final /* synthetic */ QH9 A00;

    public RLT(QH9 qh9) {
        this.A00 = qh9;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01b9 A[Catch: IOException | IllegalStateException -> 0x01cd, IOException | IllegalStateException -> 0x01cd, all -> 0x01fe, TryCatch #2 {IOException | IllegalStateException -> 0x01cd, blocks: (B:37:0x00e7, B:39:0x00eb, B:41:0x00f2, B:43:0x00f8, B:45:0x0102, B:47:0x0106, B:48:0x0109, B:48:0x0109, B:57:0x013f, B:57:0x013f, B:58:0x014a, B:58:0x014a, B:51:0x0112, B:51:0x0112, B:53:0x0125, B:53:0x0125, B:90:0x01cc, B:90:0x01cc, B:54:0x0131, B:54:0x0131, B:56:0x013e, B:56:0x013e, B:55:0x0138, B:55:0x0138, B:59:0x014c, B:59:0x014c, B:79:0x01a0, B:79:0x01a0, B:80:0x01a5, B:80:0x01a5, B:82:0x01a9, B:82:0x01a9, B:84:0x01b1, B:84:0x01b1, B:86:0x01b9, B:86:0x01b9, B:74:0x0192, B:74:0x0192, B:76:0x0196, B:76:0x0196, B:89:0x01c7, B:89:0x01c7, B:87:0x01bf, B:87:0x01bf), top: B:111:0x00e7, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f0 A[DONT_GENERATE] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IOException {
        MediaCodec mediaCodec;
        int i;
        AudioPlatformComponentHostImpl audioPlatformComponentHostImpl;
        int iDequeueInputBuffer;
        C52678PrW c52678PrW;
        MediaExtractor mediaExtractor;
        String str;
        int i2;
        AbstractC13400bm.A00(-19, 1749291839);
        QWV qwv = this.A00.A00;
        while (true) {
            LinkedList linkedList = qwv.A00;
            if (linkedList.size() < QWV.A02) {
                synchronized (qwv) {
                    c52678PrW = (C52678PrW) qwv.A01.poll();
                }
                if (c52678PrW != null) {
                    try {
                        mediaExtractor = c52678PrW.A03;
                        str = c52678PrW.A05;
                        mediaExtractor.setDataSource(str);
                    } catch (IOException | IllegalArgumentException | IllegalStateException e) {
                        C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Fail to decode audio file: %s", AbstractC10760Rg.A0x("Error decoding file ", c52678PrW.A05, ": ", e.getMessage()));
                        c52678PrW.A03.release();
                        MediaCodec mediaCodec2 = c52678PrW.A02;
                        if (mediaCodec2 != null) {
                            mediaCodec2.release();
                            c52678PrW.A02 = null;
                        }
                    }
                    for (i2 = 0; i2 < mediaExtractor.getTrackCount(); i2++) {
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i2);
                        String string = trackFormat.getString("mime");
                        Preconditions.checkNotNull(string);
                        String lowerCase = string.toLowerCase(Locale.US);
                        if (!lowerCase.startsWith("audio/alac") && lowerCase.startsWith("audio/")) {
                            mediaExtractor.selectTrack(i2);
                            mediaExtractor.seekTo(0L, 0);
                            c52678PrW.A06 = false;
                            c52678PrW.A00 = 0;
                            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(trackFormat.getString("mime"));
                            c52678PrW.A02 = mediaCodecCreateDecoderByType;
                            mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                            c52678PrW.A02.start();
                            int integer = trackFormat.getInteger("sample-rate");
                            int integer2 = trackFormat.getInteger("channel-count");
                            QIf qIf = c52678PrW.A04;
                            AudioPlatformComponentHostImpl audioPlatformComponentHostImpl2 = qIf.A01;
                            if (audioPlatformComponentHostImpl2.mIsEffectLoaded) {
                                audioPlatformComponentHostImpl2.readAudioFileStarted(qIf.A02, integer, integer2 > 1);
                            }
                            linkedList.add(c52678PrW);
                        }
                    }
                    mediaExtractor.release();
                    throw C18O.A0P("No audio track found in file ", str);
                }
            }
            if (!AbstractC50863Ofy.A1T(linkedList)) {
                return;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                C52678PrW c52678PrW2 = (C52678PrW) it.next();
                try {
                    try {
                        mediaCodec = c52678PrW2.A02;
                    } finally {
                        c52678PrW2.A03.release();
                        MediaCodec mediaCodec3 = c52678PrW2.A02;
                        if (mediaCodec3 != null) {
                            mediaCodec3.release();
                            c52678PrW2.A02 = null;
                        }
                        it.remove();
                    }
                } catch (IOException | IllegalStateException e2) {
                    C18960nH.A0B(AudioPlatformComponentHostImpl.class, "Fail to decode audio file: %s", AbstractC10760Rg.A0x("Error decoding file ", c52678PrW2.A05, ": ", e2.getMessage()));
                }
                if (mediaCodec == null) {
                    throw AnonymousClass001.A0P("Codec is null");
                }
                if (!c52678PrW2.A06 && (iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(50000L)) >= 0) {
                    ByteBuffer inputBuffer = c52678PrW2.A02.getInputBuffer(iDequeueInputBuffer);
                    MediaExtractor mediaExtractor2 = c52678PrW2.A03;
                    if (mediaExtractor2 == null) {
                        throw AnonymousClass001.A0P("Extractor is null");
                    }
                    if (c52678PrW2.A02 == null) {
                        throw AnonymousClass001.A0P("Codec is null");
                    }
                    inputBuffer.clear();
                    try {
                        int sampleData = mediaExtractor2.readSampleData(inputBuffer, 0);
                        boolean z = true;
                        if (sampleData < 0) {
                            c52678PrW2.A02.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                        } else {
                            c52678PrW2.A02.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor2.getSampleTime(), 0);
                            z = !mediaExtractor2.advance();
                        }
                        c52678PrW2.A06 = z;
                    } catch (Exception e3) {
                        throw C18O.A0P("Extraction failed: ", e3.getMessage());
                    }
                }
                MediaCodec mediaCodec4 = c52678PrW2.A02;
                MediaCodec.BufferInfo bufferInfo = c52678PrW2.A01;
                int iDequeueOutputBuffer = mediaCodec4.dequeueOutputBuffer(bufferInfo, 50000L);
                if (iDequeueOutputBuffer >= 0) {
                    try {
                        ByteBuffer outputBuffer = c52678PrW2.A02.getOutputBuffer(iDequeueOutputBuffer);
                        QIf qIf2 = c52678PrW2.A04;
                        int i3 = bufferInfo.size;
                        AudioPlatformComponentHostImpl audioPlatformComponentHostImpl3 = qIf2.A01;
                        if (audioPlatformComponentHostImpl3.mIsEffectLoaded && (i = i3 / 2) != 0) {
                            short[] sArr = qIf2.A00;
                            if (sArr == null || sArr.length < i) {
                                qIf2.A00 = new short[i * 2];
                            }
                            outputBuffer.asShortBuffer().get(qIf2.A00, 0, i);
                            audioPlatformComponentHostImpl3.readAudioFileReady(qIf2.A02, qIf2.A00, i);
                        }
                        Preconditions.checkNotNull(outputBuffer);
                        outputBuffer.clear();
                        c52678PrW2.A02.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    } catch (Throwable th) {
                        c52678PrW2.A02.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        throw th;
                    }
                } else if (iDequeueOutputBuffer == -1 && c52678PrW2.A06) {
                    int i4 = c52678PrW2.A00 + 1;
                    c52678PrW2.A00 = i4;
                    if (i4 >= 3) {
                    }
                    QIf qIf3 = c52678PrW2.A04;
                    audioPlatformComponentHostImpl = qIf3.A01;
                    if (audioPlatformComponentHostImpl.mIsEffectLoaded) {
                        audioPlatformComponentHostImpl.readAudioFileFinished(qIf3.A02);
                    }
                }
                if (c52678PrW2.A06 && (c52678PrW2.A01.flags & 4) != 0) {
                    QIf qIf32 = c52678PrW2.A04;
                    audioPlatformComponentHostImpl = qIf32.A01;
                    if (audioPlatformComponentHostImpl.mIsEffectLoaded) {
                    }
                }
            }
        }
    }
}
