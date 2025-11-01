package com.facebook.msys.mcp.loadgeneratorplugin;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.UUID;
import p000X.AbstractC066106z;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22353AkE;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C271818c;
import p000X.C2CI;
import p000X.C2D2;
import p000X.C5KD;
import p000X.InterfaceC55648RmB;

/* loaded from: classes10.dex */
public class LoadGeneratorPluginSessionless extends Sessionless {
    public static final int videoFps = 30;
    public final C0M4 mWebpEncoder = C271818c.A00(131293);

    public static C2D2 createRandomBitmap(int i, int i2) {
        C2D2 c2d2A03 = C2CI.A00().A05().A03(i, i2);
        int i3 = i * i2;
        int[] iArr = new int[i3];
        Random random = new Random();
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = random.nextInt();
        }
        ((Bitmap) c2d2A03.A09()).setPixels(iArr, 0, i, 0, 0, i, i2);
        return c2d2A03;
    }

    public static void encodeRandomFrames(int i, MediaCodec mediaCodec, MediaMuxer mediaMuxer, int i2, int i3) throws MediaCodec.CryptoException {
        int iAddTrack = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(-1L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
                generateRandomFrame(inputBuffer, i2, i3);
                mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, inputBuffer.capacity(), (1000000 * i4) / 30, 0);
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, -1L);
            if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = mediaCodec.getOutputFormat();
                if (iAddTrack == -1) {
                    iAddTrack = mediaMuxer.addTrack(outputFormat);
                    mediaMuxer.start();
                }
                iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, -1L);
            }
            while (iDequeueOutputBuffer >= 0) {
                mediaMuxer.writeSampleData(iAddTrack, mediaCodec.getOutputBuffer(iDequeueOutputBuffer), bufferInfo);
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            }
        }
    }

    public static void generateRandomFrame(ByteBuffer byteBuffer, int i, int i2) {
        byteBuffer.clear();
        int iCapacity = byteBuffer.capacity();
        Random random = new Random();
        for (int i3 = 0; i3 < iCapacity; i3++) {
            byteBuffer.put((byte) random.nextInt(255));
        }
        byteBuffer.position(0);
    }

    public static String generateRandomImage(int i, int i2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C2D2 c2d2CreateRandomBitmap = createRandomBitmap(i, i2);
        String strSaveToTemporaryPath = saveToTemporaryPath(AbstractC22353AkE.A0D(c2d2CreateRandomBitmap));
        c2d2CreateRandomBitmap.close();
        return strSaveToTemporaryPath;
    }

    public static String saveToTemporaryPath(Bitmap bitmap) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("burner_");
        sbA0k.append(AbstractC066106z.A00());
        File fileA0F = AnonymousClass001.A0F(FbInjector.A00().getCacheDir(), AnonymousClass001.A0e(".jpg", sbA0k));
        try {
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStreamA0b);
                fileOutputStreamA0b.flush();
                fileOutputStreamA0b.close();
                return fileA0F.getAbsolutePath();
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static String saveToWebpTemporaryPath(InterfaceC55648RmB interfaceC55648RmB, Bitmap bitmap) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("burner_");
        sbA0k.append(AbstractC066106z.A00());
        File fileA0F = AnonymousClass001.A0F(FbInjector.A00().getCacheDir(), AnonymousClass001.A0e(".webp", sbA0k));
        try {
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0F);
            try {
                interfaceC55648RmB.AHH(bitmap, fileOutputStreamA0b);
                fileOutputStreamA0b.flush();
                fileOutputStreamA0b.close();
                return fileA0F.getAbsolutePath();
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.facebook.msys.mcp.loadgeneratorplugin.Sessionless
    /* renamed from: LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomDocumentPathCreate */
    public String mo297x83348531(String str, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str2;
        String strA0k = AbstractC10760Rg.A0k(FbInjector.A00().getCacheDir().toString(), "/", AbstractC10760Rg.A0k("burner_", C18O.A0e(), C5KD.A02(str)));
        File fileA0G = AnonymousClass001.A0G(strA0k);
        try {
            if (!fileA0G.exists()) {
                fileA0G.createNewFile();
            }
        } catch (IOException e) {
            C18960nH.A0H("DocumentGeneration", "IOException while creating new file", e);
        }
        try {
            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileA0G);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    byte[] bArr = new byte[1024];
                    new Random().nextBytes(bArr);
                    fileOutputStreamA0b.write(bArr, 0, 1024);
                } catch (Throwable th) {
                    try {
                        fileOutputStreamA0b.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            }
            fileOutputStreamA0b.close();
            return strA0k;
        } catch (FileNotFoundException e2) {
            e = e2;
            str2 = "FileNotFoundException while generating document";
            C18960nH.A0H("DocumentGeneration", str2, e);
            return strA0k;
        } catch (IOException e3) {
            e = e3;
            str2 = "IOException while generating document";
            C18960nH.A0H("DocumentGeneration", str2, e);
            return strA0k;
        }
    }

    @Override // com.facebook.msys.mcp.loadgeneratorplugin.Sessionless
    public String LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomGifPathCreate(int i, int i2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C2D2 c2d2CreateRandomBitmap = createRandomBitmap(i, i2);
        String strSaveToWebpTemporaryPath = saveToWebpTemporaryPath((InterfaceC55648RmB) this.mWebpEncoder.get(), AbstractC22353AkE.A0D(c2d2CreateRandomBitmap));
        c2d2CreateRandomBitmap.close();
        return strSaveToWebpTemporaryPath;
    }

    @Override // com.facebook.msys.mcp.loadgeneratorplugin.Sessionless
    public String LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomImagePathCreate(int i, int i2) {
        return generateRandomImage(i, i2);
    }

    @Override // com.facebook.msys.mcp.loadgeneratorplugin.Sessionless
    public String LoadGeneratorExtensionImpl_MLGLoadGeneratorRandomVideoPathCreate(int i, int i2, int i3) throws Throwable {
        String strA0k = AbstractC10760Rg.A0k(FbInjector.A00().getCacheDir().toString(), "/", AbstractC10760Rg.A0k("burner_", UUID.randomUUID().toString(), ".mp4"));
        generateVideoFromRandomFrames(i, i2, i3, strA0k);
        return strA0k;
    }

    public void generateVideoFromRandomFrames(int i, int i2, int i3, String str) throws Throwable {
        int i4 = i3 * 30;
        MediaCodec mediaCodec = null;
        try {
            try {
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
                mediaFormatCreateVideoFormat.setInteger(TraceFieldType.Bitrate, i * 10 * i2);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
                mediaFormatCreateVideoFormat.setInteger(Property.ICON_TEXT_FIT_WIDTH, i);
                mediaFormatCreateVideoFormat.setInteger(Property.ICON_TEXT_FIT_HEIGHT, i2);
                mediaFormatCreateVideoFormat.setInteger("profile", 1);
                MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(new MediaCodecList(0).findEncoderForFormat(mediaFormatCreateVideoFormat));
                try {
                    mediaCodecCreateByCodecName.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                    mediaCodecCreateByCodecName.start();
                    MediaMuxer mediaMuxer = new MediaMuxer(str, 0);
                    encodeRandomFrames(i4, mediaCodecCreateByCodecName, mediaMuxer, i, i2);
                    mediaCodecCreateByCodecName.stop();
                    mediaCodecCreateByCodecName.release();
                    mediaMuxer.stop();
                    mediaMuxer.release();
                } catch (IOException e) {
                    e = e;
                    mediaCodec = mediaCodecCreateByCodecName;
                    e.getLocalizedMessage();
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.stop();
                            mediaCodec.release();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    mediaCodec = mediaCodecCreateByCodecName;
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.stop();
                            mediaCodec.release();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
