package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.RNx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54805RNx implements Runnable {
    public static final String __redex_internal_original_name = "HeroManager$7";
    public final /* synthetic */ C115635cD A00;

    public RunnableC54805RNx(C115635cD c115635cD) {
        this.A00 = c115635cD;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        int i;
        int i2;
        C115635cD c115635cD = this.A00;
        C0T6.A01("HeroManager.preallocateCodec", 2110810346);
        try {
            AtomicBoolean atomicBoolean = c115635cD.A0V;
            if (!atomicBoolean.get()) {
                AtomicBoolean atomicBoolean2 = c115635cD.A0U;
                if (atomicBoolean2.compareAndSet(true, true)) {
                    i = 209789759;
                } else {
                    HeroPlayerSetting heroPlayerSetting = c115635cD.A0M;
                    int i3 = heroPlayerSetting.maxMediaCodecInstancesPerCodecName;
                    int i4 = heroPlayerSetting.maxMediaCodecInstancesTotal;
                    boolean z = heroPlayerSetting.skipMediaCodecStopOnRelease;
                    boolean z2 = heroPlayerSetting.skipAudioMediaCodecStopOnRelease;
                    boolean z3 = heroPlayerSetting.enableCodecDeadlockFix;
                    boolean z4 = heroPlayerSetting.enableSeamlessAudioCodecAdaptation;
                    boolean z5 = heroPlayerSetting.enableLowLatencyDecoding;
                    boolean z6 = heroPlayerSetting.enableLowLatencyDecodingOverrideSDKGating;
                    C115445br c115445br = heroPlayerSetting.gen;
                    boolean z7 = c115445br.disable_low_latency_latency_decoding_for_platform_dav1d;
                    boolean z8 = heroPlayerSetting.enableMediaCodecReuseOptimizeLock;
                    boolean z9 = heroPlayerSetting.useMediaCodecPoolingConcurrentCollections;
                    boolean z10 = heroPlayerSetting.enableMediaCodecReuseOptimizeRelease;
                    int i5 = heroPlayerSetting.releaseThreadInterval;
                    boolean z11 = heroPlayerSetting.disablePoolingForDav1dMediaCodec;
                    if (!heroPlayerSetting.enableAudioTrackRetry) {
                        boolean z12 = c115445br.enable_audio_track_retry;
                        C6K7 c6k7 = new C6K7(0, -2, 18, 6, i3, i4, i5, 3, 64, z7, z11, z12, z3, false, false, z5, z6, z8, z10, true, true, z4, false, z2, z, z9);
                        try {
                            try {
                                C115655cG c115655cG = c115635cD.A0K;
                                String[] strArr = heroPlayerSetting.enableVp9CodecPreallocationOnly ? new String[]{"video/x-vnd.on2.vp9"} : heroPlayerSetting.enableVp9CodecPreallocation ? new String[]{"video/avc", "video/x-vnd.on2.vp9"} : new String[]{"video/avc"};
                                C118085gw c118085gw = C118085gw.A06;
                                synchronized (c118085gw) {
                                    i2 = c118085gw.A00;
                                }
                                if (i2 <= 0) {
                                    try {
                                        int length = strArr.length;
                                        int i6 = 0;
                                        do {
                                            C116975eZ c116975eZA01 = C116805eG.A01(strArr[i6]);
                                            if (c116975eZA01 != null) {
                                                Integer num = C0RG.A00;
                                                String str = c116975eZA01.A03;
                                                c118085gw.A02(c118085gw.A01(c115655cG, c6k7, num, str, true), c115655cG, c6k7, num, str, true);
                                            }
                                            i6++;
                                        } while (i6 < length);
                                        C116975eZ c116975eZA012 = C116805eG.A01("audio/mp4a-latm");
                                        if (c116975eZA012 != null) {
                                            Integer num2 = C0RG.A00;
                                            String str2 = c116975eZA012.A03;
                                            c118085gw.A02(c118085gw.A01(c115655cG, c6k7, num2, str2, false), c115655cG, c6k7, num2, str2, false);
                                        }
                                    } catch (C52280Pjn | C52306PkL | IllegalStateException unused) {
                                    }
                                }
                                atomicBoolean.set(true);
                            } catch (LinkageError e) {
                                AbstractC93734aB.A1Y("Failed to preallocate codecs: %s", "HeroManager", new Object[]{e});
                            }
                            atomicBoolean2.set(false);
                            i = 1080784962;
                        } catch (Throwable th) {
                            atomicBoolean2.set(false);
                            throw th;
                        }
                    }
                }
            }
            C0T6.A00(i);
        } catch (Throwable th2) {
            C0T6.A00(-1895163245);
            throw th2;
        }
    }
}
