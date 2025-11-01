package p000X;

import android.media.AudioAttributes;
import android.media.MediaRecorder;
import android.net.Uri;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.endtoend.EndToEnd;
import com.facebook.ffmpeg.FFMpegAVStream;
import com.facebook.ffmpeg.FFMpegBadDataException;
import com.facebook.ffmpeg.FFMpegBufferInfo;
import com.facebook.ffmpeg.FFMpegMediaDemuxer;
import com.facebook.ffmpeg.FFMpegMediaFormat;
import com.facebook.ffmpeg.FFMpegMediaMuxer;
import com.meta.p132vm.OpusRecorder;
import com.meta.p132vm.OpusRecorderConfig;
import com.meta.p132vm.VoiceMessageEncoderConfig;
import com.meta.p132vm.VoiceMessageRecorder;
import com.meta.p132vm.VoiceMessageRecorderConfig;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oge, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50900Oge {
    public double A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public FbUserSession A06;
    public C1Ae A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C137926d9 A0F;
    public C54118Qpf A0G;
    public InterfaceC55945Rsy A0H;
    public File A0I;
    public File A0J;
    public File A0K;
    public Integer A0L;
    public Throwable A0M;
    public boolean A0N;
    public boolean A0O;
    public C125335vC A0P;
    public boolean A0Q;

    public static long A00(C50900Oge c50900Oge, File file) {
        long length = file.length() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
        c50900Oge.A02().A05("vmrecording_filesize", String.valueOf(length));
        return length;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Uri A01(FbUserSession fbUserSession, C50900Oge c50900Oge, Integer num) {
        boolean z;
        Uri uriFromFile;
        File fileA01;
        FFMpegMediaDemuxer fFMpegMediaDemuxer;
        long j;
        c50900Oge.A02().A02("finish_recording");
        InterfaceC55945Rsy interfaceC55945Rsy = c50900Oge.A0H;
        Uri uri = null;
        if (interfaceC55945Rsy == null) {
            c50900Oge.A02().A02("finish_recording_null_error");
            return null;
        }
        try {
            try {
                if (c50900Oge.A0O) {
                    interfaceC55945Rsy.stop();
                    c50900Oge.A04 += c50900Oge.A05 != 0 ? C273418w.A00(c50900Oge.A0A) - c50900Oge.A05 : 0L;
                    c50900Oge.A05 = 0L;
                }
                Integer num2 = C0RG.A01;
                if (num != num2) {
                    boolean z2 = num == C0RG.A0C;
                    if (!z2 || c50900Oge.A0Q) {
                        uriFromFile = null;
                    } else {
                        if (c50900Oge.A0J == null) {
                            fileA01 = c50900Oge.A0I;
                            c50900Oge.A0J = fileA01;
                            if (c50900Oge.A0L == num2) {
                                c50900Oge.A0K = fileA01;
                            }
                        } else {
                            fileA01 = c50900Oge.A0K;
                            if (fileA01 != null) {
                                c50900Oge.A0J = fileA01;
                            } else {
                                if (c50900Oge.A0I == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                fileA01 = ((N22) AbstractC93754aD.A0m(c50900Oge.A07, fbUserSession, 114893)).A01("audio-temp-", ".mp4");
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                File file = c50900Oge.A0J;
                                if (file != null) {
                                    arrayListA0t.add(file);
                                }
                                File file2 = c50900Oge.A0I;
                                if (file2 != null) {
                                    arrayListA0t.add(file2);
                                }
                                File file3 = null;
                                try {
                                    try {
                                        try {
                                            File fileCreateTempFile = File.createTempFile("ffconcat", null);
                                            StringBuilder sbA0o = AnonymousClass001.A0o("ffconcat version 1.0\n");
                                            Iterator it = arrayListA0t.iterator();
                                            while (it.hasNext()) {
                                                String canonicalPath = ((File) it.next()).getCanonicalPath();
                                                C117345fP c117345fP = QC9.A00;
                                                if (c117345fP == null) {
                                                    c117345fP = new C117345fP();
                                                    QC9.A00 = c117345fP;
                                                }
                                                FFMpegMediaDemuxer fFMpegMediaDemuxer2 = new FFMpegMediaDemuxer(c117345fP, canonicalPath);
                                                fFMpegMediaDemuxer2.initialize();
                                                try {
                                                    int trackCount = fFMpegMediaDemuxer2.getTrackCount();
                                                    long jMin = Long.MAX_VALUE;
                                                    for (int i = 0; i < trackCount; i++) {
                                                        try {
                                                            j = fFMpegMediaDemuxer2.getTrackFormat(i).getLong("durationUs");
                                                        } catch (ClassCastException | NullPointerException unused) {
                                                            j = Long.MAX_VALUE;
                                                        }
                                                        jMin = Math.min(jMin, j);
                                                    }
                                                    C24750yX.A0F(canonicalPath);
                                                    sbA0o.append("file '");
                                                    sbA0o.append(canonicalPath);
                                                    sbA0o.append("'\noutpoint ");
                                                    sbA0o.append(jMin / 1000000);
                                                    sbA0o.append(".");
                                                    sbA0o.append(StringFormatUtil.formatStrLocaleSafe("%06d", Long.valueOf(jMin % 1000000)));
                                                    sbA0o.append("\n");
                                                    fFMpegMediaDemuxer2.release();
                                                } catch (Throwable th) {
                                                    fFMpegMediaDemuxer2.release();
                                                    throw th;
                                                }
                                            }
                                            String strA03 = C24750yX.A03(sbA0o);
                                            Charset charsetDefaultCharset = StandardCharsets.ISO_8859_1;
                                            OutputStream outputStreamA00 = NPj.A00(fileCreateTempFile);
                                            try {
                                                ThreadLocal threadLocal = QD3.A00;
                                                WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(outputStreamA00);
                                                Charset charset = AbstractC53358QDq.A00;
                                                if (charsetDefaultCharset == null) {
                                                    charsetDefaultCharset = Charset.defaultCharset();
                                                }
                                                writableByteChannelNewChannel.write(charsetDefaultCharset.encode(strA03));
                                                if (outputStreamA00 != null) {
                                                    outputStreamA00.close();
                                                }
                                                C24750yX.A0F(fileCreateTempFile);
                                                file3 = fileCreateTempFile;
                                                FFMpegMediaDemuxer.Options options = new FFMpegMediaDemuxer.Options();
                                                C24750yX.A0G(fileCreateTempFile, 0);
                                                fileA01.getCanonicalPath();
                                                C117345fP c117345fP2 = QC9.A00;
                                                if (c117345fP2 == null) {
                                                    c117345fP2 = new C117345fP();
                                                    QC9.A00 = c117345fP2;
                                                }
                                                fFMpegMediaDemuxer = new FFMpegMediaDemuxer(c117345fP2, fileCreateTempFile.getCanonicalPath(), options);
                                                fFMpegMediaDemuxer.initialize();
                                            } catch (Throwable th2) {
                                                if (outputStreamA00 == null) {
                                                    throw th2;
                                                }
                                                try {
                                                    outputStreamA00.close();
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                                    throw th2;
                                                }
                                            }
                                        } catch (IOException e) {
                                            C18960nH.A08(C53249Q9a.class, "Failed to stitch movies.", e, new Object[0]);
                                        }
                                    } catch (FFMpegBadDataException e2) {
                                        C18960nH.A08(C53249Q9a.class, "Failed to stitch movies.", e2, new Object[0]);
                                    }
                                    try {
                                        C117345fP c117345fP3 = QC9.A00;
                                        if (c117345fP3 == null) {
                                            c117345fP3 = new C117345fP();
                                            QC9.A00 = c117345fP3;
                                        }
                                        FFMpegMediaMuxer fFMpegMediaMuxer = new FFMpegMediaMuxer(c117345fP3, fileA01.getCanonicalPath(), false);
                                        fFMpegMediaMuxer.initialize();
                                        int trackCount2 = fFMpegMediaDemuxer.getTrackCount();
                                        FFMpegMediaFormat[] fFMpegMediaFormatArr = new FFMpegMediaFormat[trackCount2];
                                        int trackCount3 = fFMpegMediaDemuxer.getTrackCount();
                                        FFMpegAVStream[] fFMpegAVStreamArr = new FFMpegAVStream[trackCount3];
                                        long[] jArr = new long[fFMpegMediaDemuxer.getTrackCount()];
                                        for (int i2 = 0; i2 < trackCount3; i2++) {
                                            FFMpegMediaFormat trackFormat = fFMpegMediaDemuxer.getTrackFormat(i2);
                                            fFMpegMediaFormatArr[i2] = trackFormat;
                                            fFMpegAVStreamArr[i2] = fFMpegMediaMuxer.A00(trackFormat, -1);
                                            jArr[i2] = Long.MIN_VALUE;
                                            fFMpegMediaDemuxer.selectTrack(i2);
                                        }
                                        fFMpegMediaMuxer.A01();
                                        for (int i3 = 0; i3 < trackCount2; i3++) {
                                            try {
                                                FFMpegMediaFormat fFMpegMediaFormat = fFMpegMediaFormatArr[i3];
                                                C24750yX.A0F(fFMpegMediaFormat);
                                                ByteBuffer byteBuffer = fFMpegMediaFormat.getByteBuffer("csd-0");
                                                C24750yX.A0C(byteBuffer);
                                                FFMpegBufferInfo fFMpegBufferInfo = new FFMpegBufferInfo();
                                                int iCapacity = byteBuffer.capacity();
                                                fFMpegBufferInfo.offset = 0;
                                                fFMpegBufferInfo.size = iCapacity;
                                                fFMpegBufferInfo.presentationTimeUs = 0L;
                                                fFMpegBufferInfo.flags = 2;
                                                QC9.A00(fFMpegAVStreamArr[i3], fFMpegBufferInfo, byteBuffer);
                                            } finally {
                                                fFMpegMediaMuxer.A02();
                                            }
                                        }
                                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
                                        do {
                                            int sampleData = fFMpegMediaDemuxer.readSampleData(byteBufferAllocateDirect, 0);
                                            if (sampleData == -1) {
                                                break;
                                            }
                                            int sampleTrackIndex = fFMpegMediaDemuxer.getSampleTrackIndex();
                                            int sampleFlags = fFMpegMediaDemuxer.getSampleFlags();
                                            long sampleTime = fFMpegMediaDemuxer.getSampleTime();
                                            fFMpegMediaDemuxer.getSampleDuration();
                                            if (sampleTime == jArr[sampleTrackIndex]) {
                                                C18960nH.A0N("FFMpegUtil", "ffmpeg_muxer_invalid_sample_time: Number of tracks: %d, Track index: %d, Track media format: %s, Sample time: %d", Integer.valueOf(trackCount2), Integer.valueOf(sampleTrackIndex), String.valueOf(fFMpegMediaFormatArr[sampleTrackIndex]), Long.valueOf(sampleTime));
                                            } else {
                                                jArr[sampleTrackIndex] = sampleTime;
                                                FFMpegBufferInfo fFMpegBufferInfo2 = new FFMpegBufferInfo();
                                                fFMpegBufferInfo2.offset = 0;
                                                fFMpegBufferInfo2.size = sampleData;
                                                fFMpegBufferInfo2.presentationTimeUs = sampleTime;
                                                fFMpegBufferInfo2.flags = sampleFlags;
                                                C24750yX.A0F(byteBufferAllocateDirect);
                                                QC9.A00(fFMpegAVStreamArr[sampleTrackIndex], fFMpegBufferInfo2, byteBufferAllocateDirect);
                                            }
                                        } while (fFMpegMediaDemuxer.advance());
                                        File file4 = c50900Oge.A0J;
                                        if (file4 != null) {
                                            ((C48222MwI) C273418w.A0D(c50900Oge.A0C)).A00(file4);
                                        }
                                        c50900Oge.A0J = fileA01;
                                    } finally {
                                        fFMpegMediaDemuxer.release();
                                    }
                                } finally {
                                    if (0 != 0) {
                                        file3.delete();
                                    }
                                }
                            }
                        }
                        c50900Oge.A0I = null;
                        if (fileA01 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        uriFromFile = Uri.fromFile(fileA01);
                    }
                    c50900Oge.A02 = (c50900Oge.A02 * 100) / 32767;
                    File file5 = c50900Oge.A0J;
                    if (file5 != null) {
                        long jA00 = A00(c50900Oge, file5);
                        if (jA00 > 0) {
                            long j2 = c50900Oge.A04;
                            if (j2 > 0) {
                                double dRint = Math.rint(j2 / 1000.0d);
                                if (dRint > 0.0d) {
                                    c50900Oge.A02().A05("vmrecording_bitrate", String.valueOf((long) ((jA00 * 8.0d) / dRint)));
                                }
                            }
                        }
                    }
                    HashMap mapA03 = A03(c50900Oge);
                    if (mapA03 != null) {
                        Iterator itA10 = AnonymousClass001.A10(mapA03);
                        while (itA10.hasNext()) {
                            A04(c50900Oge, itA10);
                        }
                    }
                    z = false;
                    c50900Oge.A02 = 0;
                    c50900Oge.A02().A02("recorder_finish_recording_ok");
                    c50900Oge.A0O = false;
                    InterfaceC55945Rsy interfaceC55945Rsy2 = c50900Oge.A0H;
                    if (interfaceC55945Rsy2 instanceof O14) {
                        if (interfaceC55945Rsy2 != null) {
                            interfaceC55945Rsy2.release();
                        }
                        c50900Oge.A0H = null;
                    }
                    C125335vC c125335vC = c50900Oge.A0P;
                    if (c125335vC != null) {
                        ((C82513sD) C273418w.A0D(c50900Oge.A09)).A00(c125335vC);
                        c50900Oge.A0P = null;
                    }
                    uri = uriFromFile;
                }
            } catch (RuntimeException e3) {
                c50900Oge.A02().A02("recorder_finish_recording_error");
                c50900Oge.A02().A05("recorder_finish_recording_error", e3.getMessage());
                C18960nH.A06(C50900Oge.class, "", e3);
                c50900Oge.A02 = (c50900Oge.A02 * 100) / 32767;
                File file6 = c50900Oge.A0J;
                if (file6 != null) {
                    long jA002 = A00(c50900Oge, file6);
                    if (jA002 > 0) {
                        long j3 = c50900Oge.A04;
                        if (j3 > 0) {
                            double dRint2 = Math.rint(j3 / 1000.0d);
                            if (dRint2 > 0.0d) {
                                c50900Oge.A02().A05("vmrecording_bitrate", String.valueOf((long) ((jA002 * 8.0d) / dRint2)));
                            }
                        }
                    }
                }
                HashMap mapA032 = A03(c50900Oge);
                if (mapA032 != null) {
                    Iterator itA102 = AnonymousClass001.A10(mapA032);
                    while (itA102.hasNext()) {
                        A04(c50900Oge, itA102);
                    }
                }
                z = false;
                c50900Oge.A02 = 0;
                c50900Oge.A02().A02("recorder_finish_recording_ok");
                c50900Oge.A0O = false;
                InterfaceC55945Rsy interfaceC55945Rsy3 = c50900Oge.A0H;
                if (interfaceC55945Rsy3 instanceof O14) {
                    if (interfaceC55945Rsy3 != null) {
                        interfaceC55945Rsy3.release();
                    }
                    c50900Oge.A0H = null;
                }
                C125335vC c125335vC2 = c50900Oge.A0P;
                if (c125335vC2 != null) {
                    ((C82513sD) C273418w.A0D(c50900Oge.A09)).A00(c125335vC2);
                    c50900Oge.A0P = null;
                }
            }
            c50900Oge.A0N = z;
            return uri;
        } catch (Throwable th4) {
            c50900Oge.A02 = (c50900Oge.A02 * 100) / 32767;
            File file7 = c50900Oge.A0J;
            if (file7 != null) {
                long jA003 = A00(c50900Oge, file7);
                if (jA003 > 0) {
                    long j4 = c50900Oge.A04;
                    if (j4 > 0) {
                        double dRint3 = Math.rint(j4 / 1000.0d);
                        if (dRint3 > 0.0d) {
                            c50900Oge.A02().A05("vmrecording_bitrate", String.valueOf((long) ((jA003 * 8.0d) / dRint3)));
                        }
                    }
                }
            }
            HashMap mapA033 = A03(c50900Oge);
            if (mapA033 != null) {
                Iterator itA103 = AnonymousClass001.A10(mapA033);
                while (itA103.hasNext()) {
                    A04(c50900Oge, itA103);
                }
            }
            c50900Oge.A02 = 0;
            c50900Oge.A02().A02("recorder_finish_recording_ok");
            c50900Oge.A0O = false;
            InterfaceC55945Rsy interfaceC55945Rsy4 = c50900Oge.A0H;
            if (interfaceC55945Rsy4 instanceof O14) {
                if (interfaceC55945Rsy4 != null) {
                    interfaceC55945Rsy4.release();
                }
                c50900Oge.A0H = null;
            }
            C125335vC c125335vC3 = c50900Oge.A0P;
            if (c125335vC3 != null) {
                ((C82513sD) C273418w.A0D(c50900Oge.A09)).A00(c125335vC3);
                c50900Oge.A0P = null;
            }
            throw th4;
        }
    }

    private final C50899Ogd A02() {
        return (C50899Ogd) C273418w.A0D(this.A0D);
    }

    public static HashMap A03(C50900Oge c50900Oge) {
        c50900Oge.A02().A05("max_amplitude", String.valueOf(c50900Oge.A02));
        InterfaceC55945Rsy interfaceC55945Rsy = c50900Oge.A0H;
        if (interfaceC55945Rsy != null) {
            return interfaceC55945Rsy.Aad();
        }
        return null;
    }

    public static void A04(C50900Oge c50900Oge, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        c50900Oge.A02().A05(AbstractC10760Rg.A0Z("vmrecording_automos_", (String) entry.getKey()), String.valueOf(((Number) entry.getValue()).floatValue()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d0 A[Catch: Exception -> 0x0235, TryCatch #0 {Exception -> 0x0235, blocks: (B:3:0x0013, B:6:0x002c, B:8:0x0032, B:10:0x003f, B:11:0x0042, B:15:0x0065, B:18:0x0075, B:20:0x0079, B:25:0x00bc, B:50:0x0216, B:51:0x021e, B:33:0x0197, B:53:0x0224, B:54:0x022a, B:29:0x010b, B:23:0x00b2, B:30:0x0149, B:34:0x0199, B:36:0x01d0, B:40:0x01e3, B:43:0x01eb, B:45:0x01fc, B:47:0x0200, B:48:0x0203, B:49:0x0206, B:42:0x01e9, B:31:0x014f), top: B:60:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01e9 A[Catch: Exception -> 0x0235, TryCatch #0 {Exception -> 0x0235, blocks: (B:3:0x0013, B:6:0x002c, B:8:0x0032, B:10:0x003f, B:11:0x0042, B:15:0x0065, B:18:0x0075, B:20:0x0079, B:25:0x00bc, B:50:0x0216, B:51:0x021e, B:33:0x0197, B:53:0x0224, B:54:0x022a, B:29:0x010b, B:23:0x00b2, B:30:0x0149, B:34:0x0199, B:36:0x01d0, B:40:0x01e3, B:43:0x01eb, B:45:0x01fc, B:47:0x0200, B:48:0x0203, B:49:0x0206, B:42:0x01e9, B:31:0x014f), top: B:60:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01fc A[Catch: Exception -> 0x0235, TryCatch #0 {Exception -> 0x0235, blocks: (B:3:0x0013, B:6:0x002c, B:8:0x0032, B:10:0x003f, B:11:0x0042, B:15:0x0065, B:18:0x0075, B:20:0x0079, B:25:0x00bc, B:50:0x0216, B:51:0x021e, B:33:0x0197, B:53:0x0224, B:54:0x022a, B:29:0x010b, B:23:0x00b2, B:30:0x0149, B:34:0x0199, B:36:0x01d0, B:40:0x01e3, B:43:0x01eb, B:45:0x01fc, B:47:0x0200, B:48:0x0203, B:49:0x0206, B:42:0x01e9, B:31:0x014f), top: B:60:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0206 A[Catch: Exception -> 0x0235, TryCatch #0 {Exception -> 0x0235, blocks: (B:3:0x0013, B:6:0x002c, B:8:0x0032, B:10:0x003f, B:11:0x0042, B:15:0x0065, B:18:0x0075, B:20:0x0079, B:25:0x00bc, B:50:0x0216, B:51:0x021e, B:33:0x0197, B:53:0x0224, B:54:0x022a, B:29:0x010b, B:23:0x00b2, B:30:0x0149, B:34:0x0199, B:36:0x01d0, B:40:0x01e3, B:43:0x01eb, B:45:0x01fc, B:47:0x0200, B:48:0x0203, B:49:0x0206, B:42:0x01e9, B:31:0x014f), top: B:60:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A05(FbUserSession fbUserSession, C50900Oge c50900Oge, Integer num) {
        C125335vC c125335vCA00;
        C82513sD c82513sD;
        O14 o14;
        c50900Oge.A00 = 0.0d;
        c50900Oge.A02().A02("start_recording_core");
        try {
            C273418w c273418wA01 = AbstractC29061Hl.A01(c50900Oge.A07.A00.A00, fbUserSession, 114893);
            if (c50900Oge.A0L == C0RG.A01) {
                if (num == C0RG.A00) {
                    c50900Oge.A02().A02("opus");
                    InterfaceC55945Rsy interfaceC55945Rsy = c50900Oge.A0H;
                    if (interfaceC55945Rsy != null) {
                        interfaceC55945Rsy.release();
                    }
                    c50900Oge.A0H = null;
                    c50900Oge.A0I = ((N22) C273418w.A0D(c273418wA01)).A01("youth-audio-", ".ogg");
                    String strBGH = C273418w.A0B(c50900Oge.A0B).BGH(AbstractC114935at.A01);
                    if (strBGH == null) {
                        strBGH = "";
                    }
                    String strBGH2 = C273418w.A0B(c50900Oge.A0B).BGH(AbstractC114935at.A00);
                    if (strBGH2 == null) {
                        strBGH2 = "";
                    }
                    File file = c50900Oge.A0I;
                    if (file == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0e = AbstractC44811L6q.A0e(file);
                    C137926d9 c137926d9 = c50900Oge.A0F;
                    long j = c137926d9.A05;
                    long j2 = c137926d9.A07;
                    boolean z = c137926d9.A0D;
                    long j3 = c137926d9.A06;
                    boolean z2 = c137926d9.A0C;
                    long j4 = c137926d9.A01;
                    long j5 = c137926d9.A00;
                    long j6 = c137926d9.A02;
                    boolean z3 = c137926d9.A0A;
                    boolean z4 = c137926d9.A0B;
                    long j7 = c137926d9.A03;
                    long j8 = c137926d9.A04;
                    boolean z5 = c137926d9.A0E;
                    C50903Ogh c50903Ogh = new C50903Ogh();
                    c50903Ogh.A02 = z5;
                    if (z || z2) {
                        C20050pB.loadLibrary("torch-code-gen", 16);
                    }
                    if (z5) {
                        C20050pB.loadLibrary("voice_message");
                        VoiceMessageRecorder voiceMessageRecorderCreate = VoiceMessageRecorder.CppProxy.create(strA0e, new VoiceMessageRecorderConfig(new VoiceMessageEncoderConfig((int) j4, (int) j5, (int) j6, z3, z4, (int) j7, (int) j8, 20), 0, (int) j, (int) j2, z, strBGH, (int) j3, z2, strBGH2), false);
                        c50903Ogh.A01 = voiceMessageRecorderCreate;
                        o14 = c50903Ogh;
                        if (C18O.A1Y(voiceMessageRecorderCreate != null ? Boolean.valueOf(voiceMessageRecorderCreate.initAudioDevice()) : null, false)) {
                            throw AnonymousClass001.A0T("Failed to initialize VoiceMessageRecorder audio device");
                        }
                    } else {
                        C20050pB.loadLibrary("voicemessage");
                        OpusRecorderConfig opusRecorderConfig = new OpusRecorderConfig();
                        opusRecorderConfig.opusRecorderAgcMode = j;
                        opusRecorderConfig.opusRecorderNsMode = j2;
                        opusRecorderConfig.opusRecorderMlNsEnabled = z;
                        opusRecorderConfig.opusRecorderMlNsModelPath = strBGH;
                        opusRecorderConfig.opusRecorderMlNsIntensity = j3;
                        opusRecorderConfig.opusEncoderBitrateBps = j4;
                        opusRecorderConfig.opusEncoderApplicationType = j5;
                        opusRecorderConfig.opusEncoderComplexity = j6;
                        opusRecorderConfig.opusEncoderEnableDtx = z3;
                        opusRecorderConfig.opusEncoderEnableVbr = z4;
                        opusRecorderConfig.opusEncoderMaxBandwidthHz = j7;
                        opusRecorderConfig.opusEncoderSignalType = j8;
                        OpusRecorder opusRecorder = new OpusRecorder(strA0e, opusRecorderConfig);
                        c50903Ogh.A00 = opusRecorder;
                        opusRecorder.prepare();
                        o14 = c50903Ogh;
                    }
                }
                SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
                C5v9 c5v9 = new C5v9();
                AudioAttributes.Builder builder = c5v9.A00;
                builder.setLegacyStreamType(0);
                builder.setContentType(1);
                builder.setUsage(2);
                AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
                AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
                audioAttributesCompat.A00 = audioAttributesImplApi26A00;
                C125345vD c125345vD = new C125345vD(2);
                c125345vD.A01(c50900Oge.A0G);
                c125345vD.A03 = audioAttributesCompat;
                c125335vCA00 = c125345vD.A00();
                C137926d9 c137926d92 = c50900Oge.A0F;
                if (EndToEnd.isRunningEndToEndTest()) {
                    if (C18N.A1X(C137926d9.A00(c137926d92), c137926d92.A08 ? 72340181411238282L : 72340181411172745L)) {
                        c50900Oge.A0P = c125335vCA00;
                    }
                }
                c82513sD = (C82513sD) C273418w.A0D(c50900Oge.A09);
                C24750yX.A0F(c125335vCA00);
                if (1 == c82513sD.A01(c125335vCA00)) {
                    c50900Oge.A02().A02("start_recording_core_no_focus_error");
                    throw AnonymousClass001.A0T("Failed to acquire the audio focus.");
                }
                InterfaceC55945Rsy interfaceC55945Rsy2 = c50900Oge.A0H;
                if (interfaceC55945Rsy2 != null) {
                    interfaceC55945Rsy2.start();
                }
                c50900Oge.A0O = true;
                c50900Oge.A02().A02("start_recording_core_ok");
                return true;
            }
            c50900Oge.A02().A02("legacy");
            File fileA01 = ((N22) C273418w.A0D(c273418wA01)).A01("youth-audio-", ".mp4");
            c50900Oge.A0I = fileA01;
            String strA0e2 = AbstractC44811L6q.A0e(fileA01);
            int i = c50900Oge.A03;
            int i2 = c50900Oge.A01;
            O14 o142 = new O14();
            MediaRecorder mediaRecorder = new MediaRecorder();
            o142.A00 = mediaRecorder;
            mediaRecorder.setAudioSource(1);
            mediaRecorder.setOutputFormat(2);
            mediaRecorder.setAudioEncoder(3);
            mediaRecorder.setAudioChannels(1);
            mediaRecorder.setAudioSamplingRate(i);
            mediaRecorder.setAudioEncodingBitRate(i2);
            mediaRecorder.setOutputFile(strA0e2);
            mediaRecorder.prepare();
            o14 = o142;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c50900Oge.A0H = o14;
            SparseIntArray sparseIntArray2 = AudioAttributesCompat.A01;
            C5v9 c5v92 = new C5v9();
            AudioAttributes.Builder builder2 = c5v92.A00;
            builder2.setLegacyStreamType(0);
            builder2.setContentType(1);
            builder2.setUsage(2);
            AudioAttributesImplApi26 audioAttributesImplApi26A002 = c5v92.A00();
            AudioAttributesCompat audioAttributesCompat2 = new AudioAttributesCompat();
            audioAttributesCompat2.A00 = audioAttributesImplApi26A002;
            C125345vD c125345vD2 = new C125345vD(2);
            c125345vD2.A01(c50900Oge.A0G);
            c125345vD2.A03 = audioAttributesCompat2;
            c125335vCA00 = c125345vD2.A00();
            C137926d9 c137926d922 = c50900Oge.A0F;
            if (EndToEnd.isRunningEndToEndTest()) {
            }
            c82513sD = (C82513sD) C273418w.A0D(c50900Oge.A09);
            C24750yX.A0F(c125335vCA00);
            if (1 == c82513sD.A01(c125335vCA00)) {
            }
        } catch (Exception e) {
            c50900Oge.A02().A02("start_recording_core_error");
            c50900Oge.A02().A05("start_recording_core_error", e.getMessage());
            C273418w.A0E(c50900Oge.A0E).execute(new RunnableC54814ROg(c50900Oge));
            A01(c50900Oge, c50900Oge, C0RG.A0Y);
            c50900Oge.A0M = e;
            return false;
        }
    }

    public final void A06() {
        A02().A02("stop_recording");
        try {
            if (this.A0O) {
                InterfaceC55945Rsy interfaceC55945Rsy = this.A0H;
                if (interfaceC55945Rsy == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC55945Rsy.stop();
                this.A0O = false;
                this.A04 += this.A05 != 0 ? C273418w.A00(this.A0A) - this.A05 : 0L;
                this.A05 = 0L;
            }
        } catch (RuntimeException e) {
            A02().A02(AbstractC93724aA.A00(1617));
            A02().A05("recorder_stop_recording_error", e.getMessage());
            this.A0Q = true;
            C18960nH.A09(C50900Oge.class, String.valueOf(true), e, new Object[0]);
        }
        this.A0N = true;
    }
}
