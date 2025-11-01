package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.spherical.video.spatialaudio.AudioSpatializer;
import com.facebook.traffic.knob.HttpHeaderOptions;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.service.heroexoplayer2.spatialaudiorenderer.SpatialSimpleOpusAudioRenderer;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import exoplayer2.av1.src.Dav1dMediaCodecAdapterSetting;
import exoplayer2.av1.src.Dav1dScalingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.6K6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6K6 {
    public static int A0H = 921600;
    public C6N3 A00;
    public String A01;
    public boolean A02;
    public final Context A03;
    public final Handler A04;
    public final C6K7 A05;
    public final C115855cd A06;
    public final InterfaceC56023RuT A07;
    public final C115655cG A08;
    public final ServiceEventCallbackImpl A09;
    public final C6K2 A0A;
    public final QP8 A0B;
    public final R4E A0C;
    public final HeroPlayerSetting A0D;
    public final Map A0E;
    public final C132176Jv A0F;
    public final InterfaceC55986Rtn A0G;

    public C6K6(Context context, Handler handler, C132016Je c132016Je, C115875cf c115875cf, InterfaceC56023RuT interfaceC56023RuT, C132176Jv c132176Jv, ServiceEventCallbackImpl serviceEventCallbackImpl, InterfaceC55986Rtn interfaceC55986Rtn, QP8 qp8, R4E r4e, Map map) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i4;
        boolean z8;
        boolean z9;
        int i5;
        int i6;
        int i7;
        boolean z10;
        C115445br c115445br;
        boolean z11;
        boolean z12;
        this.A03 = context;
        this.A0E = map;
        HeroPlayerSetting heroPlayerSetting = c115875cf.A06;
        this.A0D = heroPlayerSetting;
        this.A06 = c115875cf.A05;
        this.A04 = handler;
        this.A09 = serviceEventCallbackImpl;
        this.A08 = new C115655cG(serviceEventCallbackImpl);
        this.A07 = interfaceC56023RuT;
        this.A0C = r4e;
        this.A0B = qp8;
        this.A0F = c132176Jv;
        C115885cg.A01 = heroPlayerSetting.enableSystrace;
        this.A0A = new C6K2(interfaceC56023RuT, qp8, r4e, heroPlayerSetting, heroPlayerSetting.errorRecoveryAttemptRepeatCountFlushThreshold, heroPlayerSetting.disableTextRendererOn404LoadError, heroPlayerSetting.disableTextRendererOn404InitSegmentLoadError, heroPlayerSetting.disableTextRendererOn500LoadError, heroPlayerSetting.disableTextRendererOn500InitSegmentLoadError, heroPlayerSetting.surfaceMPDFailoverImmediately, heroPlayerSetting.disableTextTrackOnMissingTextTrack);
        int i8 = c132016Je.A0C;
        i8 = i8 <= 0 ? heroPlayerSetting.xHEAACTargetReferenceLvl : i8;
        boolean z13 = false;
        boolean z14 = false;
        if (heroPlayerSetting.isExo2MediaCodecReuseEnabled) {
            z = heroPlayerSetting.enableMediaCodecPoolingForVodVideo;
            z2 = heroPlayerSetting.enableMediaCodecPoolingForVodAudio;
            i = heroPlayerSetting.maxMediaCodecInstancesPerCodecName;
            i2 = heroPlayerSetting.maxMediaCodecInstancesTotal;
            z4 = heroPlayerSetting.skipMediaCodecStopOnRelease;
            z5 = heroPlayerSetting.skipAudioMediaCodecStopOnRelease;
            z6 = heroPlayerSetting.enableCodecDeadlockFix;
            z13 = heroPlayerSetting.enableMediaCodecReuseOptimizeLock;
            z14 = heroPlayerSetting.enableMediaCodecReuseOptimizeRelease;
            z12 = heroPlayerSetting.useMediaCodecPoolingConcurrentCollections;
            i3 = heroPlayerSetting.releaseThreadInterval;
            z7 = heroPlayerSetting.enableCustomizedXHEAACConfig;
            i4 = heroPlayerSetting.xHEAACCEffectType;
            z8 = heroPlayerSetting.enableSeamlessAudioCodecAdaptation;
            z9 = heroPlayerSetting.enableCustomizedDRCEffect;
            i5 = heroPlayerSetting.customizedDRCEffectType;
            i6 = heroPlayerSetting.lateNightHourUpperThreshold;
            i7 = heroPlayerSetting.lateNightHourLowerThreshold;
            z10 = heroPlayerSetting.enableLowLatencyDecoding;
            c115445br = heroPlayerSetting.gen;
            z11 = c115445br.disable_low_latency_latency_decoding_for_platform_dav1d;
            z3 = heroPlayerSetting.disablePoolingForDav1dMediaCodec;
        } else {
            z = false;
            z2 = false;
            i = 3;
            i2 = 6;
            i3 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            z3 = false;
            z4 = heroPlayerSetting.skipMediaCodecStopOnRelease;
            z5 = heroPlayerSetting.skipAudioMediaCodecStopOnRelease;
            z6 = heroPlayerSetting.enableCodecDeadlockFix;
            z7 = heroPlayerSetting.enableCustomizedXHEAACConfig;
            i4 = heroPlayerSetting.xHEAACCEffectType;
            z8 = heroPlayerSetting.enableSeamlessAudioCodecAdaptation;
            z9 = heroPlayerSetting.enableCustomizedDRCEffect;
            i5 = heroPlayerSetting.customizedDRCEffectType;
            i6 = heroPlayerSetting.lateNightHourUpperThreshold;
            i7 = heroPlayerSetting.lateNightHourLowerThreshold;
            z10 = heroPlayerSetting.enableLowLatencyDecoding;
            c115445br = heroPlayerSetting.gen;
            z11 = c115445br.disable_low_latency_latency_decoding_for_platform_dav1d;
            z12 = heroPlayerSetting.useMediaCodecPoolingConcurrentCollections;
        }
        this.A05 = new C6K7((int) c115445br.ai_frc_qfd_level, i5, i7, i6, i, i2, i3, i4, i8, z11, z3, heroPlayerSetting.enableAudioTrackRetry || c115445br.enable_audio_track_retry, z6, z9, z7, z10, false, z13, z14, z2, z, z8, c115445br.reset_codec_for_ai_frc, z5, z4, z12);
        this.A0G = interfaceC55986Rtn;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r9.upgrade_media_codec_video_for_ig == false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AbstractC50896Oga A00(C6KA c6ka, C132016Je c132016Je) {
        boolean z;
        C115445br c115445br;
        C131986Jb c131986Jb;
        boolean z2;
        C115655cG c115655cG = this.A08;
        HeroPlayerSetting heroPlayerSetting = this.A0D;
        C6KE c6ke = new C6KE(c115655cG, heroPlayerSetting.appendReconfigurationDataForDrmContentFix);
        C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ != null) {
            if (c115275bZ.enableMediaCodecRendererUpgrade) {
                c115445br = heroPlayerSetting.gen;
                if (!c115445br.upgrade_media_codec_video_renderer) {
                }
                Context context = this.A03;
                C6K7 c6k7 = this.A05;
                C6KF c6kf = new C6KF(c6ke, c6k7, null, true);
                long j = heroPlayerSetting.rendererAllowedJoiningTimeMs;
                Handler handler = this.A04;
                C6K2 c6k2 = this.A0A;
                int iMax = Math.max((int) c115445br.dropped_frames_notification_threshold, 0);
                int iMax2 = Math.max((int) c115445br.min_consecutive_dropped_frames_notification_threshold, 0);
                int i = heroPlayerSetting.decoderInitializationRetryTimeMs;
                int i2 = heroPlayerSetting.decoderDequeueRetryTimeMs;
                int i3 = heroPlayerSetting.renderRetryTimeMs;
                boolean z3 = heroPlayerSetting.useDummySurfaceExo2;
                boolean z4 = heroPlayerSetting.isMcr2AggresiveMicrostallFixEnabled;
                boolean z5 = heroPlayerSetting.addMetaDav1dMediaCodecInfo;
                c131986Jb = c132016Je.A0R;
                if (c131986Jb == null) {
                    String str = c131986Jb.A0D;
                    if (TextUtils.isEmpty(str) || !heroPlayerSetting.originAllowlistForAlternateCodec.contains(str)) {
                        z2 = heroPlayerSetting.gen.force_enable_dolby_codec;
                    }
                }
                C6KG c6kg = new C6KG(context, handler, c6kf, c6ka, c6k2, new R9L(c132016Je, this, 2), c6ke, c6k7, null, iMax, iMax2, i, i2, i3, j, heroPlayerSetting.onlyCheckForDecoderSupport);
                c6kg.A0P = z3;
                c6kg.A0G = false;
                c6kg.A0O = z4;
                ((AbstractC50901Ogf) c6kg).A0c = false;
                ((AbstractC50901Ogf) c6kg).A0Y = z5;
                ((AbstractC50901Ogf) c6kg).A0b = z2;
                return c6kg;
            }
            c115445br = heroPlayerSetting.gen;
            if (!c115445br.upgrade_media_codec_for_messenger) {
            }
            Context context2 = this.A03;
            C6K7 c6k72 = this.A05;
            C6KF c6kf2 = new C6KF(c6ke, c6k72, null, true);
            long j2 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
            Handler handler2 = this.A04;
            C6K2 c6k22 = this.A0A;
            int iMax3 = Math.max((int) c115445br.dropped_frames_notification_threshold, 0);
            int iMax22 = Math.max((int) c115445br.min_consecutive_dropped_frames_notification_threshold, 0);
            int i4 = heroPlayerSetting.decoderInitializationRetryTimeMs;
            int i22 = heroPlayerSetting.decoderDequeueRetryTimeMs;
            int i32 = heroPlayerSetting.renderRetryTimeMs;
            boolean z32 = heroPlayerSetting.useDummySurfaceExo2;
            boolean z42 = heroPlayerSetting.isMcr2AggresiveMicrostallFixEnabled;
            boolean z52 = heroPlayerSetting.addMetaDav1dMediaCodecInfo;
            c131986Jb = c132016Je.A0R;
            if (c131986Jb == null) {
            }
            C6KG c6kg2 = new C6KG(context2, handler2, c6kf2, c6ka, c6k22, new R9L(c132016Je, this, 2), c6ke, c6k72, null, iMax3, iMax22, i4, i22, i32, j2, heroPlayerSetting.onlyCheckForDecoderSupport);
            c6kg2.A0P = z32;
            c6kg2.A0G = false;
            c6kg2.A0O = z42;
            ((AbstractC50901Ogf) c6kg2).A0c = false;
            ((AbstractC50901Ogf) c6kg2).A0Y = z52;
            ((AbstractC50901Ogf) c6kg2).A0b = z2;
            return c6kg2;
        }
        C115445br c115445br2 = heroPlayerSetting.gen;
        if (c115445br2.enable_media3_media_codec_video_renderer_upgrade) {
            Context context3 = this.A03;
            C6K7 c6k73 = this.A05;
            C6KF c6kf3 = new C6KF(c6ke, c6k73, null, true);
            long j3 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
            Handler handler3 = this.A04;
            C6K2 c6k23 = this.A0A;
            return new C51467Oto(context3, handler3, c6kf3, c6ka, c6k23, c6k73, c6k23, Math.max((int) c115445br2.dropped_frames_notification_threshold, 0), Math.max((int) c115445br2.min_consecutive_dropped_frames_notification_threshold, 0), heroPlayerSetting.decoderInitializationRetryTimeMs, heroPlayerSetting.decoderDequeueRetryTimeMs, heroPlayerSetting.renderRetryTimeMs, j3, heroPlayerSetting.useDummySurfaceExo2, heroPlayerSetting.isExo2AggresiveMicrostallFixEnabled, false);
        }
        Context context4 = this.A03;
        C6K7 c6k74 = this.A05;
        long j4 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
        C6N3 c6n3 = this.A00;
        Handler handler4 = this.A04;
        C6K2 c6k24 = this.A0A;
        int iMax4 = Math.max((int) c115445br2.dropped_frames_notification_threshold, 0);
        int iMax5 = Math.max((int) c115445br2.min_consecutive_dropped_frames_notification_threshold, 0);
        boolean z6 = heroPlayerSetting.useDummySurfaceExo2;
        boolean z7 = heroPlayerSetting.isExo2AggresiveMicrostallFixEnabled;
        int i5 = heroPlayerSetting.decoderInitializationRetryTimeMs;
        int i6 = heroPlayerSetting.decoderDequeueRetryTimeMs;
        int i7 = heroPlayerSetting.renderRetryTimeMs;
        boolean z8 = heroPlayerSetting.addMetaDav1dMediaCodecInfo;
        C131986Jb c131986Jb2 = c132016Je.A0R;
        if (c131986Jb2 != null) {
            String str2 = c131986Jb2.A0D;
            if (TextUtils.isEmpty(str2) || !heroPlayerSetting.originAllowlistForAlternateCodec.contains(str2)) {
                z = heroPlayerSetting.gen.force_enable_dolby_codec;
            }
        }
        C6NR c6nr = new C6NR(context4, handler4, c6n3, c6ka, c6k24, c6ke, c6k74, c6k24, iMax4, iMax5, i5, i6, i7, j4);
        c6nr.A0M = z6;
        c6nr.A0J = false;
        c6nr.A0N = z7;
        c6nr.A0I = null;
        ((AbstractC51152Ol3) c6nr).A0G = false;
        ((AbstractC51152Ol3) c6nr).A0D = z8;
        ((AbstractC51152Ol3) c6nr).A0F = z;
        return c6nr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0129, code lost:
    
        if (r9.upgrade_media_codec_video_for_ig == false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b A[PHI: r4
      0x009b: PHI (r4v3 X.5eE) = (r4v0 X.5eE), (r4v4 X.5eE) binds: [B:54:0x0191, B:32:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AbstractC50896Oga A01(C6KA c6ka, C132016Je c132016Je, boolean z) {
        String str;
        boolean z2;
        int iA01;
        C115445br c115445br;
        boolean z3;
        int iA012;
        C115445br c115445br2;
        C131986Jb c131986Jb = c132016Je.A0R;
        if (c131986Jb == null || (str = c131986Jb.A0K) == null) {
            str = "";
        }
        HeroPlayerSetting heroPlayerSetting = this.A0D;
        if (!heroPlayerSetting.enableDav1dOpenGLRendering) {
            z2 = z;
        }
        Dav1dScalingMode dav1dScalingMode = c132016Je.A16 ? Dav1dScalingMode.ASPECT_FILL : Dav1dScalingMode.ASPECT_FIT;
        long j = heroPlayerSetting.rendererAllowedJoiningTimeMs;
        EnumC116775eD enumC116775eD = EnumC116775eD.A0B;
        C116785eE c116785eE = AbstractC116675e3.A03;
        if (enumC116775eD != c116785eE.A01 || (iA01 = AbstractC116675e3.A01(EnumC116765eC.A03, c116785eE, true)) <= 0) {
            iA01 = heroPlayerSetting.dav1dThreads;
        }
        EnumC116775eD enumC116775eD2 = EnumC116775eD.A0A;
        C116785eE c116785eE2 = AbstractC116675e3.A02;
        int i = (enumC116775eD2 != c116785eE2.A01 || AbstractC116675e3.A01(EnumC116765eC.A03, c116785eE2, true) <= 0) ? heroPlayerSetting.dav1dMaxFrameDelay : 1;
        int i2 = heroPlayerSetting.dav1dMaxNumRetryLockingCanvas;
        boolean z4 = heroPlayerSetting.dav1dApplyGrain;
        boolean z5 = heroPlayerSetting.av1ThrowExceptionOnPictureError;
        boolean z6 = heroPlayerSetting.enableDav1dVpsLogging;
        boolean z7 = heroPlayerSetting.enableDav1dMmeLogging;
        boolean z8 = heroPlayerSetting.av1Dav1dBoostThreadPriority;
        int i3 = heroPlayerSetting.av1Dav1dThreadPriority;
        ServiceEventCallbackImpl serviceEventCallbackImpl = this.A09;
        boolean z9 = !c132016Je.A0z;
        int i4 = heroPlayerSetting.maxWidthForAV1SRShader;
        boolean z10 = heroPlayerSetting.enableDav1dOpenGLRenderingHandleAspectRatio;
        boolean z11 = heroPlayerSetting.enableDav1dDynamicNDK;
        if (z2) {
            c115445br = heroPlayerSetting.gen;
            if (c115445br.force_dav1d_jni_v1_opengl) {
                z3 = false;
            } else {
                c115445br = heroPlayerSetting.gen;
                z3 = c115445br.enable_dav1d_jni_v2;
            }
        }
        boolean z12 = c115445br.validate_egl_surface_size;
        boolean z13 = c115445br.dav1d_opengl_enable_usampler_2d;
        boolean z14 = c115445br.disable_black_screen_fix;
        boolean z15 = c115445br.use_v1_acquire_native_window_in_dav1d_jni_v2;
        boolean z16 = c115445br.enable_dav1d_media_codec_adapter_surface_fixes;
        if (c132016Je.A1A) {
            EnumC116775eD enumC116775eD3 = EnumC116775eD.A09;
            C116785eE c116785eE3 = AbstractC116675e3.A07;
            if (enumC116775eD3 == c116785eE3.A01) {
                iA012 = AbstractC116675e3.A01(EnumC116765eC.A03, c116785eE3, true);
                if (iA012 <= 0) {
                    iA012 = A0H;
                }
            } else {
                EnumC116775eD enumC116775eD4 = EnumC116775eD.A09;
                c116785eE3 = AbstractC116675e3.A01;
                if (enumC116775eD4 == c116785eE3.A01) {
                }
            }
        }
        C115445br c115445br3 = heroPlayerSetting.gen;
        boolean z17 = c115445br3.skip_sdr_set_data_space;
        boolean z18 = c115445br3.enable_dav1d_scope_guard;
        Context context = this.A03;
        Dav1dMediaCodecAdapterSetting dav1dMediaCodecAdapterSetting = new Dav1dMediaCodecAdapterSetting(dav1dScalingMode, j, 0, iA01, i, i2, z4, z5, z2, z6, z7, z8, i3, serviceEventCallbackImpl, z9, i4, z10, z11, z3, z12, str, z13, z14, z15, z16, iA012, z17, z18, context);
        if (heroPlayerSetting.gen.enable_logging_dav1d_media_codec_adapter_settings) {
            dav1dMediaCodecAdapterSetting.toString();
        }
        if (heroPlayerSetting.gen.enable_qpl_logging_dav1d_media_codec_adapter_settings) {
            String str2 = c132016Je.A0R.A0K;
            ArrayMap loggable = dav1dMediaCodecAdapterSetting.toLoggable();
            P5L p5l = new P5L(EnumC132206Jy.A0P);
            p5l.videoId = str2;
            p5l.eventDomain = "DAVID_MEDIA_CODEC_ADAPTER_SETTINGS";
            p5l.eventDetails = "";
            p5l.annotations = loggable;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            serviceEventCallbackImpl.ADL(p5l);
        }
        C6KE c6ke = new C6KE(this.A08, heroPlayerSetting.appendReconfigurationDataForDrmContentFix);
        C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ != null) {
            if (c115275bZ.enableMediaCodecRendererUpgrade) {
                c115445br2 = heroPlayerSetting.gen;
                if (!c115445br2.upgrade_media_codec_video_renderer) {
                }
                C6K7 c6k7 = this.A05;
                C6KF c6kf = new C6KF(c6ke, c6k7, dav1dMediaCodecAdapterSetting, true);
                long j2 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
                Handler handler = this.A04;
                C6K2 c6k2 = this.A0A;
                int iMax = Math.max((int) c115445br2.dropped_frames_notification_threshold, 0);
                int iMax2 = Math.max((int) c115445br2.min_consecutive_dropped_frames_notification_threshold, 0);
                int i5 = heroPlayerSetting.decoderInitializationRetryTimeMs;
                int i6 = heroPlayerSetting.decoderDequeueRetryTimeMs;
                int i7 = heroPlayerSetting.renderRetryTimeMs;
                boolean z19 = heroPlayerSetting.useDummySurfaceExo2;
                boolean z20 = heroPlayerSetting.isMcr2AggresiveMicrostallFixEnabled;
                boolean z21 = heroPlayerSetting.addMetaDav1dMediaCodecInfo;
                boolean z22 = c115445br2.ensure_dolby_vision_for_mcr;
                C6KG c6kg = new C6KG(context, handler, c6kf, c6ka, c6k2, new R9L(c132016Je, this, 1), c6ke, c6k7, dav1dMediaCodecAdapterSetting, iMax, iMax2, i5, i6, i7, j2, heroPlayerSetting.onlyCheckForDecoderSupport);
                c6kg.A0P = z19;
                c6kg.A0G = false;
                c6kg.A0O = z20;
                ((AbstractC50901Ogf) c6kg).A0c = true;
                ((AbstractC50901Ogf) c6kg).A0Y = z21;
                ((AbstractC50901Ogf) c6kg).A0b = z22;
                return c6kg;
            }
            c115445br2 = heroPlayerSetting.gen;
            if (!c115445br2.upgrade_media_codec_for_messenger) {
            }
            C6K7 c6k72 = this.A05;
            C6KF c6kf2 = new C6KF(c6ke, c6k72, dav1dMediaCodecAdapterSetting, true);
            long j22 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
            Handler handler2 = this.A04;
            C6K2 c6k22 = this.A0A;
            int iMax3 = Math.max((int) c115445br2.dropped_frames_notification_threshold, 0);
            int iMax22 = Math.max((int) c115445br2.min_consecutive_dropped_frames_notification_threshold, 0);
            int i52 = heroPlayerSetting.decoderInitializationRetryTimeMs;
            int i62 = heroPlayerSetting.decoderDequeueRetryTimeMs;
            int i72 = heroPlayerSetting.renderRetryTimeMs;
            boolean z192 = heroPlayerSetting.useDummySurfaceExo2;
            boolean z202 = heroPlayerSetting.isMcr2AggresiveMicrostallFixEnabled;
            boolean z212 = heroPlayerSetting.addMetaDav1dMediaCodecInfo;
            boolean z222 = c115445br2.ensure_dolby_vision_for_mcr;
            C6KG c6kg2 = new C6KG(context, handler2, c6kf2, c6ka, c6k22, new R9L(c132016Je, this, 1), c6ke, c6k72, dav1dMediaCodecAdapterSetting, iMax3, iMax22, i52, i62, i72, j22, heroPlayerSetting.onlyCheckForDecoderSupport);
            c6kg2.A0P = z192;
            c6kg2.A0G = false;
            c6kg2.A0O = z202;
            ((AbstractC50901Ogf) c6kg2).A0c = true;
            ((AbstractC50901Ogf) c6kg2).A0Y = z212;
            ((AbstractC50901Ogf) c6kg2).A0b = z222;
            return c6kg2;
        }
        C115445br c115445br4 = heroPlayerSetting.gen;
        if (c115445br4.enable_media3_media_codec_video_renderer_upgrade) {
            C6K7 c6k73 = this.A05;
            C6KF c6kf3 = new C6KF(c6ke, c6k73, dav1dMediaCodecAdapterSetting, true);
            long j3 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
            Handler handler3 = this.A04;
            C6K2 c6k23 = this.A0A;
            return new C51467Oto(context, handler3, c6kf3, c6ka, c6k23, c6k73, c6k23, Math.max((int) c115445br4.dropped_frames_notification_threshold, 0), Math.max((int) c115445br4.min_consecutive_dropped_frames_notification_threshold, 0), heroPlayerSetting.decoderInitializationRetryTimeMs, heroPlayerSetting.decoderDequeueRetryTimeMs, heroPlayerSetting.renderRetryTimeMs, j3, heroPlayerSetting.useDummySurfaceExo2, heroPlayerSetting.isExo2AggresiveMicrostallFixEnabled, true);
        }
        C6K7 c6k74 = this.A05;
        long j4 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
        C6N3 c6n3 = this.A00;
        Handler handler4 = this.A04;
        C6K2 c6k24 = this.A0A;
        int iMax4 = Math.max((int) c115445br4.min_consecutive_dropped_frames_notification_threshold, 0);
        boolean z23 = heroPlayerSetting.useDummySurfaceExo2;
        boolean z24 = heroPlayerSetting.isExo2AggresiveMicrostallFixEnabled;
        int i8 = heroPlayerSetting.decoderInitializationRetryTimeMs;
        int i9 = heroPlayerSetting.decoderDequeueRetryTimeMs;
        int i10 = heroPlayerSetting.renderRetryTimeMs;
        boolean z25 = heroPlayerSetting.addMetaDav1dMediaCodecInfo;
        boolean z26 = c115445br4.ensure_dolby_vision_for_mcr;
        C6NR c6nr = new C6NR(context, handler4, c6n3, c6ka, c6k24, c6ke, c6k74, c6k24, 0, iMax4, i8, i9, i10, j4);
        c6nr.A0M = z23;
        c6nr.A0J = false;
        c6nr.A0N = z24;
        c6nr.A0I = dav1dMediaCodecAdapterSetting;
        ((AbstractC51152Ol3) c6nr).A0G = true;
        ((AbstractC51152Ol3) c6nr).A0D = z25;
        ((AbstractC51152Ol3) c6nr).A0F = z26;
        return c6nr;
    }

    private DefaultAudioSink A02() {
        C6KY c6ky = C6KY.A02;
        ArrayList arrayList = new ArrayList();
        HeroPlayerSetting heroPlayerSetting = this.A0D;
        if (heroPlayerSetting.enablePCMBufferListener) {
            arrayList.add(new C51442OtP(this.A0A));
        }
        C6KZ[] c6kzArr = (C6KZ[]) arrayList.toArray(new C6KZ[arrayList.size()]);
        if (c6kzArr == null) {
            AbstractC116205dI.A01(c6kzArr);
            throw C0RU.createAndThrow();
        }
        C132226Ka c132226Ka = new C132226Ka(c6kzArr);
        int i = 250000;
        int i2 = 4;
        if (!TextUtils.isEmpty(heroPlayerSetting.gen.pcm_min_buffer_duration_us_config_json)) {
            String str = heroPlayerSetting.gen.pcm_min_buffer_duration_us_config_json;
            EnumC116775eD enumC116775eD = EnumC116775eD.A02;
            C24750yX.A0G(str, 0);
            int iA02 = AbstractC116675e3.A02(enumC116775eD, str, "none", true);
            if (iA02 > 0) {
                i = iA02;
            }
        }
        if (!TextUtils.isEmpty(heroPlayerSetting.gen.pcm_multiplication_factor_config_json)) {
            String str2 = heroPlayerSetting.gen.pcm_multiplication_factor_config_json;
            EnumC116775eD enumC116775eD2 = EnumC116775eD.A03;
            C24750yX.A0G(str2, 0);
            int iA022 = AbstractC116675e3.A02(enumC116775eD2, str2, "none", true);
            if (iA022 > 0) {
                i2 = iA022;
            }
        }
        return new DefaultAudioSink(c132226Ka, c6ky, new C132276Kf(i, i2));
    }

    public static C51440OtN A03() {
        C54273QzT c54273QzT = new C54273QzT();
        C51440OtN c51440OtN = new C51440OtN(4);
        c51440OtN.A09 = c54273QzT;
        c51440OtN.A0B = InterfaceC56037Rul.A00;
        c51440OtN.A07 = new C6KI(0);
        c51440OtN.A0C = QIJ.A02;
        c51440OtN.A0F = new ArrayDeque();
        c51440OtN.A03 = -9223372036854775807L;
        c51440OtN.A04 = -9223372036854775807L;
        c51440OtN.A01 = 0;
        c51440OtN.A02 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51440OtN;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.6LE] */
    public static C6LE A04(C132016Je c132016Je, InterfaceC56023RuT interfaceC56023RuT, final ServiceEventCallbackImpl serviceEventCallbackImpl, HeroPlayerSetting heroPlayerSetting, final String str, final boolean z) {
        C131986Jb c131986Jb = c132016Je.A0R;
        final String str2 = c131986Jb.A0K;
        if (str2 == null) {
            AbstractC103564sq.A03("AbrMonitorFactory", "request.mVideoSource.mVideoId is null", new Object[0]);
        } else if (heroPlayerSetting.abrMonitorEnabled) {
            final long id = interfaceC56023RuT.getId();
            final boolean zA01 = c132016Je.A01();
            final boolean z2 = c131986Jb.A0R;
            C115315be c115315be = heroPlayerSetting.abrSetting;
            final boolean z3 = c115315be != null ? c115315be.usePlaybackCsvqm : false;
            return new InterfaceC1518278m(serviceEventCallbackImpl, str2, str, id, zA01, z2, z, z3) { // from class: X.6LE
                public final C6LF A00;
                public final VpsEventCallback A01;

                {
                    C24750yX.A0G(str2, 1);
                    C24750yX.A0G(serviceEventCallbackImpl, 3);
                    this.A01 = serviceEventCallbackImpl;
                    this.A00 = new C6LF(serviceEventCallbackImpl, str2, str, id, zA01, z2, z, z3);
                }

                @Override // p000X.InterfaceC1518278m
                public void A5E(EnumC52239Phj enumC52239Phj) {
                    C24750yX.A0G(enumC52239Phj, 0);
                    C53605QRf c53605QRf = this.A00.A00;
                    if (c53605QRf != null) {
                        c53605QRf.A0M.add(enumC52239Phj);
                    }
                }

                @Override // p000X.InterfaceC1518278m
                public void A5F(Pfs pfs, String str3) {
                    C24750yX.A0I(pfs, str3);
                    C53605QRf c53605QRf = this.A00.A00;
                    if (c53605QRf != null) {
                        c53605QRf.A02(pfs, str3);
                    }
                }

                @Override // p000X.InterfaceC1518278m
                public void A5P(String str3) {
                    C24750yX.A0G(str3, 0);
                    C53605QRf c53605QRf = this.A00.A00;
                    if (c53605QRf != null) {
                        c53605QRf.A06 = str3;
                    }
                }

                @Override // p000X.InterfaceC1518278m
                public void A5u(String str3, int i, long j, long j2, long j3, long j4) {
                    C24750yX.A0G(str3, 5);
                    C53605QRf c53605QRf = this.A00.A00;
                    if (c53605QRf != null) {
                        if (str3.length() == 0) {
                            str3 = "default";
                        }
                        Map map = c53605QRf.A0N;
                        C52639Pql c52639Pql = new C52639Pql();
                        c52639Pql.A01 = j;
                        c52639Pql.A02 = j2;
                        c52639Pql.A00 = i;
                        c52639Pql.A04 = j3;
                        c52639Pql.A03 = j4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map.put(str3, c52639Pql);
                    }
                }

                @Override // p000X.InterfaceC1518278m
                public void A5x(String str3, int i, long j, long j2, long j3, long j4) {
                    C53605QRf c53605QRf = this.A00.A00;
                    if (c53605QRf != null) {
                        c53605QRf.A03(str3, i, j, j2, j3, j4);
                    }
                }

                @Override // p000X.InterfaceC1518278m
                public void A7Z(long j, long j2, long j3) {
                    C53605QRf c53605QRf = this.A00.A00;
                    if (c53605QRf != null) {
                        c53605QRf.A02 = j;
                        c53605QRf.A03 = j2;
                        c53605QRf.A01 = j3;
                    }
                }

                @Override // p000X.InterfaceC1518278m
                public void ARF(C132756Mc c132756Mc) {
                    C132756Mc c132756Mc2;
                    long j;
                    int i;
                    InbandTelemetryBweEstimate inbandTelemetryBweEstimate;
                    C52639Pql c52639Pql;
                    C24750yX.A0G(c132756Mc, 0);
                    C6LF c6lf = this.A00;
                    C53605QRf c53605QRf = c6lf.A00;
                    if (c53605QRf == null) {
                        System.out.println("endAbrDecision: abrDecision is null");
                        return;
                    }
                    AbstractC52985Pwn.A00(c132756Mc, c6lf.A03, c53605QRf, c6lf.A04, c6lf.A05, c6lf.A02, c6lf.A09, c6lf.A08, c6lf.A07, false, c6lf.A0A);
                    C53605QRf c53605QRf2 = c6lf.A00;
                    C7Si c7Si = null;
                    if (c53605QRf2 != null && (c132756Mc2 = c53605QRf2.A04) != null) {
                        String str3 = C6PB.A00(c132756Mc2).A07;
                        if (str3 == null || str3.length() == 0) {
                            str3 = "default";
                        }
                        Map map = c53605QRf2.A0O;
                        if (!map.containsKey(str3) || (c52639Pql = (C52639Pql) map.get(str3)) == null) {
                            j = -1;
                            i = -1;
                        } else {
                            j = c52639Pql.A02;
                            i = c52639Pql.A00;
                        }
                        HttpHeaderOptions httpHeaderOptions = new HttpHeaderOptions(AnonymousClass001.A0x());
                        C53605QRf c53605QRf3 = c6lf.A00;
                        Map mapA0w = (c53605QRf3 == null || (inbandTelemetryBweEstimate = c53605QRf3.A05) == null) ? AnonymousClass001.A0w() : inbandTelemetryBweEstimate.getHttpHeaders(httpHeaderOptions);
                        C53605QRf c53605QRf4 = c6lf.A00;
                        if (c53605QRf4 != null) {
                            String strA03 = "";
                            Map map2 = c53605QRf4.A0O;
                            String str4 = C6PB.A00(c132756Mc2).A07;
                            C52639Pql c52639Pql2 = (C52639Pql) map2.get(str4);
                            if (c52639Pql2 != null) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                C24750yX.A0B(str4);
                                AbstractC52984Pwm.A00(c52639Pql2, str4, sbA0k);
                                strA03 = C24750yX.A03(sbA0k);
                            }
                            String strA00 = c53605QRf4.A00();
                            String strA01 = c53605QRf4.A01();
                            C132756Mc c132756Mc3 = c53605QRf4.A0I;
                            int i2 = c132756Mc3 != null ? c132756Mc3.A05 : -1;
                            String str5 = c53605QRf4.A0K;
                            if (str5 == null) {
                                str5 = "";
                            }
                            String str6 = c53605QRf4.A06;
                            c7Si = new C7Si();
                            c7Si.A03 = strA03;
                            c7Si.A05 = strA00;
                            c7Si.A06 = strA01;
                            c7Si.A01 = i2;
                            c7Si.A07 = str5;
                            c7Si.A02 = j;
                            c7Si.A00 = i;
                            c7Si.A04 = str6;
                            c7Si.A08 = mapA0w;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                    c6lf.A01 = c7Si;
                    c6lf.A00 = null;
                }

                @Override // p000X.InterfaceC1518278m
                public C6LF AWj() {
                    return this.A00;
                }

                @Override // p000X.InterfaceC1518278m
                public void Czy(InbandTelemetryBweEstimate inbandTelemetryBweEstimate) {
                    C53605QRf c53605QRf = this.A00.A00;
                    if (c53605QRf != null) {
                        c53605QRf.A05 = inbandTelemetryBweEstimate;
                    }
                }

                @Override // p000X.InterfaceC1518278m
                public void DBp(C132756Mc c132756Mc, C132756Mc c132756Mc2, C132756Mc c132756Mc3, String str3, String str4, String str5, String str6, String str7, List list, C132756Mc[] c132756McArr, float f, int i, long j, long j2, long j3, long j4, boolean z4) {
                    C6LF c6lf = this.A00;
                    c6lf.A00 = new C53605QRf(c132756Mc, c132756Mc2, c132756Mc3, str3, str4, str5, str6, str7, c6lf.A06, list, c132756McArr, f, i, j, j2, j3, j4, z4);
                }
            };
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0343  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C6KX A05(C132016Je c132016Je, C6KC c6kc, C6KD c6kd, C6NL c6nl) throws ClassNotFoundException {
        HeroPlayerSetting heroPlayerSetting;
        C51468Otp c51468Otp;
        AbstractC50896Oga abstractC50896OgaA00;
        AbstractC50896Oga abstractC50896OgaA01;
        this.A02 = false;
        C131986Jb c131986Jb = c132016Je.A0R;
        Throwable th = null;
        th = null;
        th = null;
        AbstractC50896Oga abstractC50896Oga = null;
        if (c131986Jb.A04()) {
            AbstractC103564sq.A02("HeroExo2InitHelper", "VideoId: %s, NeedCentering: %b, ShouldCropToFit: %b, isSponsored: %b", c131986Jb.A0K, Boolean.valueOf(c132016Je.A0z), Boolean.valueOf(c132016Je.A16), false, Boolean.valueOf(c131986Jb.A0U));
            if (c6nl != null) {
                boolean z = c6nl.A0S;
                HeroPlayerSetting heroPlayerSetting2 = this.A0D;
                boolean z2 = AbstractC157567aF.A01(heroPlayerSetting2.blockListedHardwareDecoderMap, heroPlayerSetting2.prioritizeAv1HardwareDecoder);
                if (heroPlayerSetting2.prioritizeAv1PlatformDecoder || c132016Je.A0o) {
                    boolean z3 = AbstractC157567aF.A00();
                    boolean z4 = heroPlayerSetting2.forceDisableMetaDav1dDecoder;
                    try {
                        if (heroPlayerSetting2.addMetaDav1dMediaCodecInfo || !(z2 || z3 || z4)) {
                            abstractC50896OgaA01 = A01(c6kc, c132016Je, z);
                            try {
                                this.A02 = true;
                            } catch (Exception | NoClassDefFoundError e) {
                                e = e;
                                abstractC50896Oga = abstractC50896OgaA01;
                                abstractC50896OgaA01 = abstractC50896Oga;
                                th = e;
                                this.A01 = A08(c6kc, this.A02, heroPlayerSetting2.addMetaDav1dMediaCodecInfo);
                                if (!heroPlayerSetting2.av1ThrowExceptionOnNonDav1dDecoder) {
                                }
                                if (abstractC50896OgaA01 != null) {
                                }
                                heroPlayerSetting = this.A0D;
                                if (!c131986Jb.A06()) {
                                    if (heroPlayerSetting.isLiveTraceEnabled) {
                                        abstractC50896OgaA00 = A00(c6kc, c132016Je);
                                    }
                                }
                                ServiceEventCallbackImpl serviceEventCallbackImpl = this.A09;
                                if (th == null) {
                                }
                                return new C6KX(abstractC50896OgaA00, this.A05, this.A07, c6kc, c6kd, this.A0G.B9O(), heroPlayerSetting);
                            }
                        } else {
                            abstractC50896OgaA01 = A00(c6kc, c132016Je);
                        }
                    } catch (Exception | NoClassDefFoundError e2) {
                        e = e2;
                    }
                    this.A01 = A08(c6kc, this.A02, heroPlayerSetting2.addMetaDav1dMediaCodecInfo);
                    if (!heroPlayerSetting2.av1ThrowExceptionOnNonDav1dDecoder && !heroPlayerSetting2.prioritizeAv1HardwareDecoder && !this.A02) {
                        throw new Error(StringFormatUtil.formatStrLocaleSafe("Expected Dav1d decoder but observing %s", A08(c6kc, false, heroPlayerSetting2.addMetaDav1dMediaCodecInfo)));
                    }
                    if (abstractC50896OgaA01 != null) {
                        C6KX c6kx = new C6KX(abstractC50896OgaA01, this.A05, this.A07, c6kc, c6kd, this.A0G.B9O(), heroPlayerSetting2);
                        AbstractC103564sq.A02("HeroExo2InitHelper", "Build AV1 renderer attempt with success, impl %s", c6kx);
                        return c6kx;
                    }
                }
            }
        }
        heroPlayerSetting = this.A0D;
        if (!c131986Jb.A06() && "libvpx".equals(heroPlayerSetting.vp9PlaybackDecoderName)) {
            try {
                Class<?> cls = Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer");
                Class cls2 = Boolean.TYPE;
                abstractC50896OgaA00 = (AbstractC50896Oga) cls.getConstructor(cls2, Long.TYPE, Handler.class, InterfaceC161257gp.class, Integer.TYPE, cls2, cls2).newInstance(true, Long.valueOf(heroPlayerSetting.rendererAllowedJoiningTimeMs), this.A04, this.A0A, 0, Boolean.valueOf(heroPlayerSetting.exo2Vp9UseSurfaceRenderer), Boolean.valueOf(heroPlayerSetting.vp9BlockingReleaseSurface));
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        } else if (heroPlayerSetting.isLiveTraceEnabled || this.A0C == null || this.A0B == null) {
            abstractC50896OgaA00 = A00(c6kc, c132016Je);
        } else {
            C6KE c6ke = new C6KE(this.A08, heroPlayerSetting.appendReconfigurationDataForDrmContentFix);
            C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
            if (c115275bZ == null) {
                C115445br c115445br = heroPlayerSetting.gen;
                if (c115445br.enable_media3_media_codec_video_renderer_upgrade) {
                    Context context = this.A03;
                    C6K7 c6k7 = this.A05;
                    C6KF c6kf = new C6KF(c6ke, c6k7, null, true);
                    long j = heroPlayerSetting.rendererAllowedJoiningTimeMs;
                    Handler handler = this.A04;
                    C6K2 c6k2 = this.A0A;
                    int iMax = Math.max((int) c115445br.min_consecutive_dropped_frames_notification_threshold, 0);
                    boolean z5 = heroPlayerSetting.useDummySurfaceExo2;
                    boolean z6 = heroPlayerSetting.isExo2AggresiveMicrostallFixEnabled;
                    QG1 qg1 = new QG1(this);
                    int i = heroPlayerSetting.decoderInitializationRetryTimeMs;
                    int i2 = heroPlayerSetting.decoderDequeueRetryTimeMs;
                    int i3 = heroPlayerSetting.renderRetryTimeMs;
                    EnumC116615dx enumC116615dx = EnumC116615dx.A0w;
                    boolean z7 = z5;
                    if (AbstractC116625dy.A02(enumC116615dx)) {
                        z7 = true;
                    }
                    C51831P5k c51831P5k = new C51831P5k(context, handler, c6kf, c6kc, c6k2, 0, j, z7, z6);
                    ((C51467Oto) c51831P5k).A07 = -9223372036854775807L;
                    ((C51467Oto) c51831P5k).A06 = -9223372036854775807L;
                    ((C51467Oto) c51831P5k).A08 = -9223372036854775807L;
                    ((C51467Oto) c51831P5k).A0A = c6k7;
                    ((C51467Oto) c51831P5k).A01 = i;
                    ((C51467Oto) c51831P5k).A00 = i2;
                    ((C51467Oto) c51831P5k).A05 = i3;
                    ((C51467Oto) c51831P5k).A0B = AbstractC116625dy.A02(enumC116615dx) ? z5 : true;
                    ((C51467Oto) c51831P5k).A0C = false;
                    ((C51467Oto) c51831P5k).A09 = new C6KW(handler, c6k2);
                    ((C51467Oto) c51831P5k).A04 = iMax;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c51831P5k.A00 = 0L;
                    c51831P5k.A03 = new LinkedHashMap();
                    c51831P5k.A01 = handler;
                    c51831P5k.A02 = qg1;
                    c51468Otp = c51831P5k;
                } else {
                    Context context2 = this.A03;
                    C6K7 c6k72 = this.A05;
                    long j2 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
                    Handler handler2 = this.A04;
                    C6K2 c6k22 = this.A0A;
                    int iMax2 = Math.max((int) c115445br.min_consecutive_dropped_frames_notification_threshold, 0);
                    boolean z8 = heroPlayerSetting.useDummySurfaceExo2;
                    boolean z9 = heroPlayerSetting.isExo2AggresiveMicrostallFixEnabled;
                    C6N3 c6n3 = this.A00;
                    QG2 qg2 = new QG2(this);
                    C51468Otp c51468Otp2 = new C51468Otp(context2, handler2, c6n3, c6kc, c6k22, c6ke, c6k72, c6k22, 0, iMax2, heroPlayerSetting.decoderInitializationRetryTimeMs, heroPlayerSetting.decoderDequeueRetryTimeMs, heroPlayerSetting.renderRetryTimeMs, j2);
                    ((C6NR) c51468Otp2).A0M = z8;
                    ((C6NR) c51468Otp2).A0J = false;
                    ((C6NR) c51468Otp2).A0N = z9;
                    c51468Otp2.A00 = 0L;
                    c51468Otp2.A03 = new LinkedHashMap();
                    c51468Otp2.A01 = handler2;
                    c51468Otp2.A02 = qg2;
                    c51468Otp = c51468Otp2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC50896OgaA00 = c51468Otp;
            } else if (c115275bZ.enableMediaCodecRendererUpgrade) {
                C115445br c115445br2 = heroPlayerSetting.gen;
                if (!c115445br2.upgrade_media_codec_video_renderer) {
                    c115445br2 = heroPlayerSetting.gen;
                    if (c115445br2.upgrade_media_codec_for_messenger || c115445br2.upgrade_media_codec_video_for_ig) {
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC50896OgaA00 = c51468Otp;
                }
                Context context3 = this.A03;
                C6K7 c6k73 = this.A05;
                C6KF c6kf2 = new C6KF(c6ke, c6k73, null, true);
                long j3 = heroPlayerSetting.rendererAllowedJoiningTimeMs;
                Handler handler3 = this.A04;
                C6K2 c6k23 = this.A0A;
                int iMax3 = Math.max((int) c115445br2.min_consecutive_dropped_frames_notification_threshold, 0);
                boolean z10 = heroPlayerSetting.useDummySurfaceExo2;
                boolean z11 = heroPlayerSetting.isMcr2AggresiveMicrostallFixEnabled;
                QG0 qg0 = new QG0(this);
                C51466Otn c51466Otn = new C51466Otn(context3, handler3, c6kf2, c6kc, c6k23, new R9L(c132016Je, this, 0), c6ke, c6k73, null, 0, iMax3, heroPlayerSetting.decoderInitializationRetryTimeMs, heroPlayerSetting.decoderDequeueRetryTimeMs, heroPlayerSetting.renderRetryTimeMs, j3, heroPlayerSetting.onlyCheckForDecoderSupport);
                ((C6KG) c51466Otn).A0P = z10;
                ((C6KG) c51466Otn).A0G = false;
                ((C6KG) c51466Otn).A0O = z11;
                c51466Otn.A00 = 0L;
                c51466Otn.A03 = new LinkedHashMap();
                c51466Otn.A01 = handler3;
                c51466Otn.A02 = qg0;
                c51468Otp = c51466Otn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC50896OgaA00 = c51468Otp;
            }
        }
        ServiceEventCallbackImpl serviceEventCallbackImpl2 = this.A09;
        if (th == null) {
            String str = c131986Jb.A0K;
            String str2 = str != null ? str : "";
            String simpleName = th.getClass().getSimpleName();
            serviceEventCallbackImpl2.ADL(new P5R(str2, "AV1_INSTANTIATION", "AV1_INSTANTIATION", String.format("%s: %s", simpleName, th.getMessage())));
            AbstractC103564sq.A02("HeroExo2InitHelper", "Build AV1 renderer attempt with Dav1d failed with %s: %s", simpleName, th.getMessage());
        } else if (c131986Jb.A04()) {
            String str3 = c131986Jb.A0K;
            serviceEventCallbackImpl2.ADL(new P5R(str3 != null ? str3 : "", "AV1_INSTANTIATION", "AV1_INSTANTIATION", "Dav1d Voltron module is not available for AV1 video"));
            AbstractC103564sq.A02("HeroExo2InitHelper", "Build AV1 renderer attempt with Dav1d failed with voltron module unavailable", new Object[0]);
        }
        return new C6KX(abstractC50896OgaA00, this.A05, this.A07, c6kc, c6kd, this.A0G.B9O(), heroPlayerSetting);
    }

    public static C6NL A06(Context context, C132016Je c132016Je, HeroPlayerSetting heroPlayerSetting) {
        String str;
        Uri uri = Uri.parse("");
        String str2 = null;
        C131986Jb c131986Jb = c132016Je.A0R;
        if (c131986Jb != null) {
            str2 = c131986Jb.A0K;
            str = c131986Jb.A0B;
            Uri uri2 = c131986Jb.A06;
            if (uri2 != null) {
                uri = uri2;
            }
        } else {
            str = null;
        }
        C6NL c6nlA02 = C6N8.A02(uri, new PM5(context, heroPlayerSetting, str2, false), str);
        if (c6nlA02 != null) {
            return c6nlA02;
        }
        throw AnonymousClass001.A0H("Missing manifest");
    }

    public static Object A07(Handler handler, C132016Je c132016Je, Object obj, Object obj2) {
        int iA08;
        C7Pc c7Pc = new C7Pc();
        c7Pc.A00 = (C132086Jm) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C203859m6 c203859m6 = AudioSpatializer.Companion;
        String str = c132016Je.A0R.A0B;
        C24750yX.A0G(str, 1);
        EnumC51013OiX enumC51013OiX = EnumC51013OiX.A09;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String strA00 = AbstractC50862Ofx.A00(142);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i = 0;
        while (i > -1 && (iA08 = AbstractC18130li.A08(str, AbstractC10760Rg.A0Z("value", "=\""), i, false)) > -1) {
            if (AbstractC18130li.A05(str, '<', iA08) < AbstractC18130li.A07(str, strA00, iA08)) {
                iA08 = AbstractC18130li.A04(str, '\"', iA08);
                int iA04 = AbstractC18130li.A04(str, '\"', iA08 + 1);
                if (iA04 > -1) {
                    linkedHashSet2.add(C24750yX.A05(str, iA08 + 1, iA04));
                }
            }
            i = iA08 + 1;
        }
        Iterator itA0z = C18N.A0z(linkedHashSet2);
        while (itA0z.hasNext()) {
            String str2 = (String) C18N.A0o(itA0z);
            if (str2 != null) {
                EnumC51013OiX[] enumC51013OiXArrValues = EnumC51013OiX.values();
                int length = enumC51013OiXArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    EnumC51013OiX enumC51013OiX2 = enumC51013OiXArrValues[i2];
                    String str3 = enumC51013OiX2.channelConfiguration;
                    if (str3 == null || !str3.equalsIgnoreCase(str2)) {
                        i2++;
                    } else if (enumC51013OiX2 != enumC51013OiX) {
                        linkedHashSet.add(enumC51013OiX2);
                    }
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            enumC51013OiX = (EnumC51013OiX) linkedHashSet.iterator().next();
        }
        C24750yX.A0G(enumC51013OiX, 1);
        AudioSpatializer audioSpatializer = new AudioSpatializer();
        audioSpatializer.mHybridData = AudioSpatializer.initHybridData();
        audioSpatializer.audioChannelLayout = enumC51013OiX;
        audioSpatializer.gain = 1.0f;
        audioSpatializer.playState = C9Y4.A03;
        audioSpatializer.audioChannelLayout = enumC51013OiX;
        audioSpatializer.spatQueueSamplesPerChannel = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
        audioSpatializer.engineBufferSamplesPerChannel = 1024;
        audioSpatializer.eventListener = c7Pc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C7PY c7py = new C7PY();
        c7py.A00 = audioSpatializer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new SpatialSimpleOpusAudioRenderer(c7py, handler, obj2);
    }

    public static String A08(C6KA c6ka, boolean z, boolean z2) {
        C116975eZ c116975eZ;
        String str;
        if (!z2 && z) {
            return "meta.dav1d.av1.decoder";
        }
        try {
            List listAis = c6ka.Ais("video/av01", false, false);
            return (listAis == null || listAis.isEmpty() || (c116975eZ = (C116975eZ) listAis.get(0)) == null || (str = c116975eZ.A03) == null) ? "N/A" : str;
        } catch (C52280Pjn e) {
            AbstractC19000nL.A05("AV1Helper", e, "Failed to get AV1 decoder info");
            return "N/A";
        }
    }

    public static String A09(C7QL c7ql) {
        List list;
        if (c7ql == null || (list = c7ql.A01) == null || list.isEmpty()) {
            return "";
        }
        int size = list.size();
        int[] iArr = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((AbstractC54000QlN) list.get(i2)).A03.A05;
        }
        Arrays.sort(iArr);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        while (true) {
            int i3 = size - 1;
            if (i >= i3) {
                return AbstractC93734aB.A1A(sbA0k, iArr[i3]);
            }
            sbA0k.append(iArr[i]);
            sbA0k.append(":");
            i++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A0A(String str, boolean z) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -456963117:
                    if (str.equals("c2.android.av1-dav1d.decoder")) {
                        str2 = "PlatformDav1d";
                        break;
                    }
                    str2 = "N/A";
                    break;
                case 124730804:
                    if (str.equals("c2.android.av1.decoder")) {
                        str2 = "LibGav1";
                        break;
                    }
                    str2 = "N/A";
                    break;
                case 246781959:
                    if (str.equals("meta.dav1d.av1.decoder")) {
                        str2 = "Dav1d";
                        break;
                    }
                    str2 = "N/A";
                    break;
                default:
                    str2 = "N/A";
                    break;
            }
            if (str == null) {
                str = "N/A";
            }
            return AbstractC10760Rg.A0x("AV1 decoding using ", str2, ";", str);
        }
        str2 = null;
        if (z) {
            str2 = "HardwareDecoder";
        }
        if (str == null) {
        }
        return AbstractC10760Rg.A0x("AV1 decoding using ", str2, ";", str);
    }

    public static boolean A0B(C132016Je c132016Je, C6NL c6nl) {
        return c132016Je.A0R.A0T && c6nl != null && c6nl.A0P.size() > 0 && C6NL.A01(c6nl, 0) != null && C6NL.A01(c6nl, 0).size() > 1 && ((QXX) C6NL.A01(c6nl, 0).get(1)).A0D.size() > 0 && "audio/webm".equalsIgnoreCase(((AbstractC54000QlN) ((QXX) C6NL.A01(c6nl, 0).get(1)).A0D.get(0)).A03.A0X);
    }

    public InterfaceC55609RlW A0C(C132016Je c132016Je, C6NL c6nl) {
        InterfaceC56023RuT interfaceC56023RuT = this.A07;
        HeroPlayerSetting heroPlayerSetting = this.A0D;
        ServiceEventCallbackImpl serviceEventCallbackImpl = this.A09;
        C6LE c6leA04 = A04(c132016Je, interfaceC56023RuT, serviceEventCallbackImpl, heroPlayerSetting, c132016Je.A0Z, false);
        C6LE c6leA042 = A04(c132016Je, interfaceC56023RuT, serviceEventCallbackImpl, heroPlayerSetting, c132016Je.A0Z, true);
        InterfaceC55986Rtn interfaceC55986Rtn = this.A0G;
        C116065d4 c116065d4BNB = interfaceC55986Rtn.BNB(c6leA04, c132016Je, c6nl);
        if (c132016Je.A0w) {
            R04 r04 = new R04();
            r04.A01 = heroPlayerSetting;
            r04.A00 = c116065d4BNB;
            return r04;
        }
        Map map = this.A0E;
        C116065d4 c116065d4AZy = interfaceC55986Rtn.AZy(c6leA042, c132016Je);
        C132176Jv c132176Jv = this.A0F;
        C6LH c6lh = new C6LH();
        c6lh.A04 = map;
        c6lh.A01 = c116065d4BNB;
        c6lh.A00 = c116065d4AZy;
        c6lh.A03 = heroPlayerSetting;
        c6lh.A02 = c132176Jv;
        return c6lh;
    }

    public boolean A0D(C131986Jb c131986Jb) {
        String strA0A;
        if (c131986Jb.A04()) {
            HeroPlayerSetting heroPlayerSetting = this.A0D;
            boolean zA01 = AbstractC157567aF.A01(heroPlayerSetting.blockListedHardwareDecoderMap, heroPlayerSetting.prioritizeAv1HardwareDecoder);
            String str = StrictModeDI.empty;
            if (zA01) {
                ServiceEventCallbackImpl serviceEventCallbackImpl = this.A09;
                String str2 = c131986Jb.A0K;
                if (str2 != null) {
                    str = str2;
                }
                serviceEventCallbackImpl.ADL(new P5R(str, "AV1_INSTANTIATION", "AV1_INSTANTIATION", A0A(this.A01, true)));
                strA0A = A0A(this.A01, true);
            } else {
                if (!this.A02 && Build.VERSION.SDK_INT < 30) {
                    return true;
                }
                ServiceEventCallbackImpl serviceEventCallbackImpl2 = this.A09;
                String str3 = c131986Jb.A0K;
                if (str3 != null) {
                    str = str3;
                }
                serviceEventCallbackImpl2.ADL(new P5R(str, "AV1_INSTANTIATION", "AV1_INSTANTIATION", A0A(this.A01, false)));
                strA0A = A0A(this.A01, false);
            }
            AbstractC103564sq.A01(0, "HeroExo2InitHelper", strA0A);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC56110RwA[] A0E(C132016Je c132016Je, InterfaceC56023RuT interfaceC56023RuT, C6NL c6nl) {
        boolean z;
        Handler handler;
        InterfaceC56110RwA c51153Ol5;
        C115275bZ c115275bZ;
        boolean z2;
        boolean z3;
        ServiceEventCallbackImpl serviceEventCallbackImpl;
        String str;
        String str2;
        EnumC51000OiK enumC51000OiK;
        C6K7 c6k7 = this.A05;
        HeroPlayerSetting heroPlayerSetting = this.A0D;
        boolean z4 = false;
        if (!c132016Je.A18 && heroPlayerSetting.gen.enable_ai_frc) {
            z4 = true;
        }
        c6k7.A01 = z4;
        C131986Jb c131986Jb = c132016Je.A0R;
        c6k7.A00 = c131986Jb.A02 * 1000;
        C6KA c6kaA00 = C6K9.A00(c132016Je, heroPlayerSetting, c131986Jb.A04());
        C6KC c6kc = new C6KC();
        c6kc.A00 = c6kaA00;
        if (heroPlayerSetting.isExo2DrmEnabled) {
            if (c6nl != null) {
                try {
                    this.A00 = AbstractC53960Qjw.A01(this.A06, c6nl, c132016Je.A0R.A0K, heroPlayerSetting.proxyDrmProvisioningRequests, heroPlayerSetting.enableDrmProvisioningRetry, heroPlayerSetting.removeGifPrefixForDRMKeyRequest);
                } catch (C52304PkI e) {
                    e = e;
                    serviceEventCallbackImpl = this.A09;
                    str = c132016Je.A0R.A0K;
                    str2 = "DRM";
                    enumC51000OiK = EnumC51000OiK.A0C;
                    serviceEventCallbackImpl.ADL(new P5R(str, str2, enumC51000OiK.name(), AbstractC10760Rg.A0x("Device: ", Build.MODEL, "; Exception: ", e.getMessage())));
                    C6KD c6kd = new C6KD(c132016Je.A01() ? heroPlayerSetting.ignoreLiveStreamErrorsTimeoutMs : heroPlayerSetting.ignoreStreamErrorsTimeoutMs);
                    C6KX c6kxA05 = A05(c132016Je, c6kc, c6kd, c6nl);
                    C6KE c6ke = new C6KE(this.A08, heroPlayerSetting.appendReconfigurationDataForDrmContentFix);
                    if (heroPlayerSetting.enableSpatialOpusRendererExo2) {
                    }
                    if (heroPlayerSetting.gen.enable_audio_track_reuse) {
                    }
                    C6KX c6kx = new C6KX(c51153Ol5, c6k7, this.A07, c6kc, c6kd, null, heroPlayerSetting);
                    c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
                    if (c115275bZ != null) {
                    }
                    C132436Kw c132436Kw = new C132436Kw(handler.getLooper(), new C132426Kv(heroPlayerSetting), new C132416Ku(interfaceC56023RuT, this, z2));
                    c132436Kw.A0B = true;
                    C132446Kx c132446Kx = new C132446Kx(interfaceC56023RuT, this);
                    Looper looper = handler.getLooper();
                    InterfaceC132456Ky interfaceC132456Ky = InterfaceC132456Ky.A00;
                    C131986Jb c131986Jb2 = c132016Je.A0R;
                    C6L0 c6l0 = new C6L0(looper, interfaceC132456Ky, c132446Kx, c131986Jb2 != null ? c131986Jb2.A0A : null);
                    if (heroPlayerSetting.gen.enable_image_renderer_by_default) {
                    }
                    if (z3) {
                    }
                    interfaceC56110RwAArr[0] = c6kxA05;
                    interfaceC56110RwAArr[1] = c6kx;
                    interfaceC56110RwAArr[2] = c132436Kw;
                    interfaceC56110RwAArr[3] = c6l0;
                    if (z3) {
                    }
                    return interfaceC56110RwAArr;
                }
            } else if (c132016Je.A01()) {
                try {
                    this.A00 = AbstractC53960Qjw.A02(this.A06, c132016Je.A0R.A0K, heroPlayerSetting.proxyDrmProvisioningRequests, heroPlayerSetting.enableDrmProvisioningRetry, heroPlayerSetting.removeGifPrefixForDRMKeyRequest);
                } catch (C52304PkI e2) {
                    e = e2;
                    serviceEventCallbackImpl = this.A09;
                    str = c132016Je.A0R.A0K;
                    str2 = "DRM";
                    enumC51000OiK = EnumC51000OiK.A0D;
                    serviceEventCallbackImpl.ADL(new P5R(str, str2, enumC51000OiK.name(), AbstractC10760Rg.A0x("Device: ", Build.MODEL, "; Exception: ", e.getMessage())));
                    C6KD c6kd2 = new C6KD(c132016Je.A01() ? heroPlayerSetting.ignoreLiveStreamErrorsTimeoutMs : heroPlayerSetting.ignoreStreamErrorsTimeoutMs);
                    C6KX c6kxA052 = A05(c132016Je, c6kc, c6kd2, c6nl);
                    C6KE c6ke2 = new C6KE(this.A08, heroPlayerSetting.appendReconfigurationDataForDrmContentFix);
                    if (heroPlayerSetting.enableSpatialOpusRendererExo2) {
                        z = c132016Je.A0j;
                        C115275bZ c115275bZ2 = heroPlayerSetting.exoPlayerUpgradeSetting;
                        if (z) {
                        }
                    }
                    if (heroPlayerSetting.gen.enable_audio_track_reuse) {
                    }
                    C6KX c6kx2 = new C6KX(c51153Ol5, c6k7, this.A07, c6kc, c6kd2, null, heroPlayerSetting);
                    c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
                    if (c115275bZ != null) {
                    }
                    C132436Kw c132436Kw2 = new C132436Kw(handler.getLooper(), new C132426Kv(heroPlayerSetting), new C132416Ku(interfaceC56023RuT, this, z2));
                    c132436Kw2.A0B = true;
                    C132446Kx c132446Kx2 = new C132446Kx(interfaceC56023RuT, this);
                    Looper looper2 = handler.getLooper();
                    InterfaceC132456Ky interfaceC132456Ky2 = InterfaceC132456Ky.A00;
                    C131986Jb c131986Jb22 = c132016Je.A0R;
                    C6L0 c6l02 = new C6L0(looper2, interfaceC132456Ky2, c132446Kx2, c131986Jb22 != null ? c131986Jb22.A0A : null);
                    if (heroPlayerSetting.gen.enable_image_renderer_by_default) {
                    }
                    if (z3) {
                    }
                    interfaceC56110RwAArr[0] = c6kxA052;
                    interfaceC56110RwAArr[1] = c6kx2;
                    interfaceC56110RwAArr[2] = c132436Kw2;
                    interfaceC56110RwAArr[3] = c6l02;
                    if (z3) {
                    }
                    return interfaceC56110RwAArr;
                }
            }
        }
        C6KD c6kd22 = new C6KD(c132016Je.A01() ? heroPlayerSetting.ignoreLiveStreamErrorsTimeoutMs : heroPlayerSetting.ignoreStreamErrorsTimeoutMs);
        C6KX c6kxA0522 = A05(c132016Je, c6kc, c6kd22, c6nl);
        C6KE c6ke22 = new C6KE(this.A08, heroPlayerSetting.appendReconfigurationDataForDrmContentFix);
        if (heroPlayerSetting.enableSpatialOpusRendererExo2 && c132016Je.A0R.A0T && A0B(c132016Je, c6nl)) {
            C132086Jm c132086JmBDJ = this.A07.BDJ();
            handler = this.A04;
            c51153Ol5 = (InterfaceC56110RwA) A07(handler, c132016Je, c132086JmBDJ, this.A0A);
        } else {
            z = c132016Je.A0j;
            C115275bZ c115275bZ22 = heroPlayerSetting.exoPlayerUpgradeSetting;
            if (z) {
                if (c115275bZ22 != null) {
                    if (!c115275bZ22.enableMediaCodecRendererUpgrade || !heroPlayerSetting.gen.upgrade_media_codec_audio_renderer) {
                        C115445br c115445br = heroPlayerSetting.gen;
                        if (c115445br.upgrade_media_codec_for_messenger || c115445br.upgrade_media_codec_audio_for_ig) {
                        }
                    }
                    Context context = this.A03;
                    C6KF c6kf = new C6KF(c6ke22, c6k7, null, false);
                    boolean z5 = c132016Je.A0R.A0P;
                    boolean z6 = heroPlayerSetting.isAudioDataSummaryEnabled;
                    boolean z7 = heroPlayerSetting.onlyCheckForDecoderSupport;
                    handler = this.A04;
                    c51153Ol5 = new C132386Kr(context, handler, this.A0A, A02(), c6kf, c6kc, c6ke22, c6k7, z5, z6, z7);
                } else if (heroPlayerSetting.gen.enable_media3_media_codec_audio_renderer_upgrade) {
                    Context context2 = this.A03;
                    C6KF c6kf2 = new C6KF(c6ke22, c6k7, null, false);
                    boolean z8 = c132016Je.A0R.A0P;
                    boolean z9 = heroPlayerSetting.isAudioDataSummaryEnabled;
                    handler = this.A04;
                    C6K2 c6k2 = this.A0A;
                    c51153Ol5 = new C51444OtR(context2, handler, c6k2, A02(), c6kf2, c6kc, c6k7, c6k2, z8, z9);
                } else {
                    Context context3 = this.A03;
                    C6N3 c6n3 = this.A00;
                    boolean z10 = c132016Je.A0R.A0P;
                    boolean z11 = heroPlayerSetting.isAudioDataSummaryEnabled;
                    handler = this.A04;
                    C6K2 c6k22 = this.A0A;
                    c51153Ol5 = new C51153Ol5(context3, handler, c6k22, A02(), c6n3, c6kc, c6ke22, c6k7, c6k22, true, z10, z11);
                }
            } else if (c115275bZ22 != null) {
                if (!c115275bZ22.enableMediaCodecRendererUpgrade || !heroPlayerSetting.gen.upgrade_media_codec_audio_renderer) {
                    C115445br c115445br2 = heroPlayerSetting.gen;
                    if (c115445br2.upgrade_media_codec_for_messenger || c115445br2.upgrade_media_codec_audio_for_ig) {
                    }
                }
                Context context4 = this.A03;
                C6KF c6kf3 = new C6KF(c6ke22, c6k7, null, false);
                boolean z12 = c132016Je.A0R.A0P;
                handler = this.A04;
                C6K2 c6k23 = this.A0A;
                c51153Ol5 = new C51443OtQ(context4, handler, c6k23, A02(), c6kf3, c6kc, c6ke22, c6k7, c6k23, heroPlayerSetting, z12);
            } else if (heroPlayerSetting.gen.enable_media3_media_codec_audio_renderer_upgrade) {
                Context context5 = this.A03;
                C6KF c6kf4 = new C6KF(c6ke22, c6k7, null, false);
                boolean z13 = c132016Je.A0R.A0P;
                handler = this.A04;
                C6K2 c6k24 = this.A0A;
                c51153Ol5 = new C51830P5j(context5, handler, c6k24, A02(), c6kf4, c6kc, c6k7, c6k24, heroPlayerSetting, z13);
            } else {
                Context context6 = this.A03;
                C6N3 c6n32 = this.A00;
                boolean z14 = c132016Je.A0R.A0P;
                handler = this.A04;
                C6K2 c6k25 = this.A0A;
                c51153Ol5 = new C51445OtS(context6, handler, c6k25, A02(), c6n32, c6kc, c6ke22, c6k7, c6k25, heroPlayerSetting, z14);
            }
        }
        if (heroPlayerSetting.gen.enable_audio_track_reuse) {
            if (c51153Ol5 instanceof C51153Ol5) {
                ((C51153Ol5) c51153Ol5).A09 = true;
            } else if (c51153Ol5 instanceof C132386Kr) {
                ((C132386Kr) c51153Ol5).A02 = true;
            } else if (c51153Ol5 instanceof C51444OtR) {
                ((AbstractC51448OtV) c51153Ol5).A05 = true;
            }
        }
        C6KX c6kx22 = new C6KX(c51153Ol5, c6k7, this.A07, c6kc, c6kd22, null, heroPlayerSetting);
        c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ != null) {
            z2 = c115275bZ.enableOnCuesMigration;
        }
        C132436Kw c132436Kw22 = new C132436Kw(handler.getLooper(), new C132426Kv(heroPlayerSetting), new C132416Ku(interfaceC56023RuT, this, z2));
        c132436Kw22.A0B = true;
        C132446Kx c132446Kx22 = new C132446Kx(interfaceC56023RuT, this);
        Looper looper22 = handler.getLooper();
        InterfaceC132456Ky interfaceC132456Ky22 = InterfaceC132456Ky.A00;
        C131986Jb c131986Jb222 = c132016Je.A0R;
        C6L0 c6l022 = new C6L0(looper22, interfaceC132456Ky22, c132446Kx22, c131986Jb222 != null ? c131986Jb222.A0A : null);
        z3 = heroPlayerSetting.gen.enable_image_renderer_by_default;
        InterfaceC56110RwA[] interfaceC56110RwAArr = z3 ? new InterfaceC56110RwA[5] : new InterfaceC56110RwA[4];
        interfaceC56110RwAArr[0] = c6kxA0522;
        interfaceC56110RwAArr[1] = c6kx22;
        interfaceC56110RwAArr[2] = c132436Kw22;
        interfaceC56110RwAArr[3] = c6l022;
        if (z3) {
            interfaceC56110RwAArr[4] = A03();
        }
        return interfaceC56110RwAArr;
    }
}
