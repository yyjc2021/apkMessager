package com.facebook.cvat.ctaudioeffect;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.jni.HybridData;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC22355AkG;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC54546RAh;
import p000X.AnonymousClass001;
import p000X.C0Js;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18O;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C52975Pwd;
import p000X.C54397R3y;
import p000X.InterfaceC55646Rm9;
import p000X.InterfaceC56076RvQ;
import p000X.InterfaceC56179RxJ;
import p000X.P6S;
import p000X.P6U;
import p000X.QHN;
import p000X.QS5;

/* loaded from: classes10.dex */
public final class CTAudioProcessor extends AbstractC54546RAh implements InterfaceC56179RxJ {
    public final QS5 cfg;
    public boolean isWarmingUp;
    public final QHN logger;
    public final HybridData mHybridData;
    public final C0Js monotonicClock;
    public int numChannels;
    public InterfaceC55646Rm9 processorMappingStrategy;
    public final C52975Pwd processorMappingStrategyFactory;
    public double sampleRate;
    public final int warmupDurationInSec;
    public long warmupEndMs;
    public long warmupStartMs;

    public CTAudioProcessor(QS5 qs5, C52975Pwd c52975Pwd, QHN qhn) {
        C24750yX.A0G(qhn, 3);
        this.cfg = qs5;
        this.processorMappingStrategyFactory = c52975Pwd;
        this.logger = qhn;
        this.warmupStartMs = -1L;
        this.warmupEndMs = -1L;
        this.warmupDurationInSec = qs5.A02();
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        this.monotonicClock = awakeTimeSinceBootClock;
        synchronized (this) {
            C20050pB.loadLibrary("ctaudioprocessor-native");
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("isNoiseRemoverEnabled", Boolean.valueOf(qs5.A06()));
        mapA0w.put("isAutoEQEnabled", Boolean.valueOf(qs5.A03()));
        mapA0w.put("isVoiceDeepenerEnabled", false);
        mapA0w.put("isLevelerEnabled", Boolean.valueOf(qs5.A05()));
        this.mHybridData = initHybridData(mapA0w);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ByteBuffer applyEffectsToTrack(ByteBuffer byteBuffer, List list, int i) {
        boolean zA1O;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEffect mediaEffect = (MediaEffect) it.next();
            if (mediaEffect instanceof P6S) {
                P6S p6s = (P6S) mediaEffect;
                zA1O = AnonymousClass001.A1O((p6s.A00 > 0.0f ? 1 : (p6s.A00 == 0.0f ? 0 : -1)));
                float fNativeGetProcessingAmount = nativeGetProcessingAmount(i);
                float f = p6s.A00;
                if (f != fNativeGetProcessingAmount) {
                    nativeSetProcessingAmount(i, f);
                    nativeSetBypass(i, zA1O);
                }
                nativeProcess(i, byteBuffer);
            } else if (mediaEffect instanceof P6U) {
                P6U p6u = (P6U) mediaEffect;
                if (p6u.A01 == 0.0f) {
                    zA1O = p6u.A00 == 0.0f;
                    float fNativeGetRepairProcessingAmount = nativeGetRepairProcessingAmount(i);
                    if (p6u.A00 != nativeGetEnhancementProcessingAmount(i) || p6u.A01 != fNativeGetRepairProcessingAmount) {
                        nativeSetRepairProcessingAmount(i, p6u.A01);
                        nativeSetEnhancementProcessingAmount(i, p6u.A00);
                        nativeSetBypass(i, zA1O);
                    }
                    nativeProcess(i, byteBuffer);
                }
            }
        }
        return byteBuffer;
    }

    private final native HybridData initHybridData(HashMap map);

    private final native void nativeEnableSIMD();

    private final native void nativeEnableVLOptimisations();

    private final native void nativeFlush();

    private final native float nativeGetEnhancementProcessingAmount(int i);

    private final native float nativeGetProcessingAmount(int i);

    private final native float nativeGetRepairProcessingAmount(int i);

    private final native short nativeMixPCMAudioSamples(short s, short s2);

    private final native void nativeProcess(int i, ByteBuffer byteBuffer);

    private final native void nativeSetBypass(int i, boolean z);

    private final native void nativeSetEQDynamicCorrection(boolean z);

    private final native void nativeSetEQMaxProcessingValue(float f);

    private final native void nativeSetEnhancementProcessingAmount(int i, float f);

    private final native void nativeSetFerrarisModelPath(String str);

    private final native void nativeSetProcessingAmount(int i, float f);

    private final native void nativeSetRepairProcessingAmount(int i, float f);

    private final native void nativeSetVoiceLevelerMaxProcessingValue(float f);

    private final native void nativeSetWarmupState(boolean z);

    private final native void nativeSetupEngine(int i, double d, int i2, int i3);

    @Override // p000X.AbstractC54546RAh, p000X.InterfaceC56179RxJ
    public Map applyEffects(Map map, long j) {
        C24750yX.A0G(map, 0);
        if (this.isWarmingUp) {
            this.warmupEndMs = this.monotonicClock.now();
            this.isWarmingUp = false;
            nativeSetWarmupState(false);
            nativeFlush();
            QHN qhn = this.logger;
            HashMap mapA0w = AnonymousClass001.A0w();
            long j2 = this.warmupEndMs - this.warmupStartMs;
            mapA0w.put(C18M.A00(239), String.valueOf((int) this.sampleRate));
            mapA0w.put("audio_channels", String.valueOf(this.numChannels));
            AbstractC44810L6p.A1N("offline_processing_time", mapA0w, j2);
            mapA0w.put("warmup_duration", String.valueOf(AbstractC22355AkG.A04(this.warmupDurationInSec)));
            HashMap mapA12 = AbstractC50863Ofy.A12(qhn.A01);
            mapA12.putAll(mapA0w);
            InterfaceC56076RvQ interfaceC56076RvQ = qhn.A00;
            if (interfaceC56076RvQ != null) {
                interfaceC56076RvQ.logEvent("cvat_ae_warmup_completed", mapA12);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            if (A00().A01(strA0h)) {
                ByteBuffer byteBuffer = (ByteBuffer) map.get(strA0h);
                InterfaceC55646Rm9 interfaceC55646Rm9 = this.processorMappingStrategy;
                if (interfaceC55646Rm9 != null) {
                    int iB7c = interfaceC55646Rm9.B7c(strA0h);
                    if (byteBuffer == null) {
                        throw AnonymousClass001.A0O();
                    }
                    applyEffectsToTrack(byteBuffer, A00().A00(strA0h), iB7c);
                    if (this.processorMappingStrategy != null) {
                        applyEffectsToTrack(byteBuffer, A00().A00, 0);
                        linkedHashMap.put(strA0h, byteBuffer);
                    }
                }
                C24750yX.A0O("processorMappingStrategy");
                throw C0RU.createAndThrow();
            }
        }
        return linkedHashMap;
    }

    @Override // p000X.AbstractC54546RAh, p000X.InterfaceC56001Ru4
    public int getWarmupDurationInSec() {
        return this.warmupDurationInSec;
    }

    @Override // p000X.AbstractC54546RAh, p000X.InterfaceC56001Ru4
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return (mediaEffect instanceof P6S) || (mediaEffect instanceof P6U);
    }

    @Override // p000X.AbstractC54546RAh
    public short mixPCMAudioSamples(short s, short s2) {
        return nativeMixPCMAudioSamples(s, s2);
    }

    @Override // p000X.AbstractC54546RAh
    public void onConfigure(int i, double d, int i2, int i3, int i4) {
        this.processorMappingStrategy = new C54397R3y();
        this.sampleRate = d;
        this.numChannels = i3;
        nativeSetupEngine(i, d, i3, 1024);
        nativeSetWarmupState(false);
        if (this.cfg.A03()) {
            nativeSetEQDynamicCorrection(true);
            nativeSetEQMaxProcessingValue(this.cfg.A00());
        }
        if (this.cfg.A05()) {
            nativeSetVoiceLevelerMaxProcessingValue(this.cfg.A01());
        }
        if (this.cfg.A04()) {
            nativeEnableSIMD();
        }
    }

    @Override // p000X.AbstractC54546RAh, p000X.InterfaceC56001Ru4
    public void warmup(Map map, long j) {
        C24750yX.A0G(map, 0);
        if (!this.isWarmingUp) {
            this.isWarmingUp = true;
            nativeSetWarmupState(true);
            this.warmupStartMs = this.monotonicClock.now();
        }
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0v);
            if (A00().A01(strA0h)) {
                InterfaceC55646Rm9 interfaceC55646Rm9 = this.processorMappingStrategy;
                if (interfaceC55646Rm9 == null) {
                    C24750yX.A0O("processorMappingStrategy");
                    throw C0RU.createAndThrow();
                }
                int iB7c = interfaceC55646Rm9.B7c(strA0h);
                Object obj = map.get(strA0h);
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                nativeProcess(iB7c, (ByteBuffer) obj);
            }
        }
    }

    public CTAudioProcessor() {
        this(new QS5(), new C52975Pwd(), new QHN(null, "", null));
    }
}
