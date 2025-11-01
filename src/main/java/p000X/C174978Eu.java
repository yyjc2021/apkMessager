package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.RectF;
import android.os.Debug;
import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.effectasyncassetfetcher.AsyncAssetFetcher;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.cameracore.common.exception.EffectsFrameworkException;
import com.facebook.cameracore.logging.spars.xplatimpl.XplatRawEventLogger;
import com.facebook.cameracore.logging.spars.xplatimpl.XplatSparsLogger;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectManifest;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.cameracore.mediapipeline.arengineservices.messengereffectservicehost.MessengerEffectServiceHost;
import com.facebook.cameracore.mediapipeline.dataproviders.facetracker.interfaces.FaceTrackerDataProviderConfig;
import com.facebook.cameracore.mediapipeline.engine.AREngineController;
import com.facebook.cameracore.mediapipeline.services.analyticslogger.implementation.AnalyticsLoggerImpl;
import com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger;
import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioPlatformComponentHostImpl;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.cameracore.mediapipeline.services.captureevent.CaptureEventInputWrapper;
import com.facebook.cameracore.mediapipeline.services.platformalgorithmdata.interfaces.PlatformAlgorithmDataSource;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.TouchGesturesDelegateWrapper;
import com.facebook.common.dextricks.Constants;
import com.facebook.gputimer.GPUTimerImpl;
import com.facebook.hybridlogsink.HybridLogSink;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Eu */
/* loaded from: classes5.dex */
public final class C174978Eu implements InterfaceC55821RqH, C8DJ, C8DI, InterfaceC22340Ak1, InterfaceC22029AeR, C8DL, InterfaceC55714RnF, InterfaceC22339Ak0, InterfaceC22338Ajz {
    public static final InterfaceC56158Rwx A0p = new C174988Ev();
    public long A02;
    public InterfaceC55534Rjz A03;
    public PlatformAlgorithmDataSource A04;
    public TMF A05;
    public TGW A06;
    public C21139A9v A07;
    public C8F5 A08;
    public InterfaceC22205Ahf A09;
    public AHF A0A;
    public AHT A0B;
    public boolean A0E;
    public boolean A0G;
    public boolean A0K;
    public C8DW A0N;
    public AHQ A0O;
    public AHR A0P;
    public AHS A0Q;
    public final C174348Cb A0T;
    public final C8F2 A0U;
    public final C8F3 A0V;
    public final C8F0 A0W;
    public final C174938Ep A0X;
    public final C8ET A0Y;
    public final C8EU A0Z;
    public final InterfaceC22251AiW A0a;
    public final ActivityManager A0e;
    public final InterfaceC22331Ajs A0g;
    public final Executor A0h;
    public volatile InterfaceC56158Rwx A0n;
    public final C175028Ez A0f = new C175028Ez();
    public final C8DS A0b = new C8DS();
    public final Object A0c = new Object();
    public volatile boolean A0l = false;
    public volatile boolean A0m = false;
    public volatile C209529xi A0j = null;
    public volatile AbstractC201739hl A0k = null;
    public volatile C53710QYr A0i = null;
    public String A0R = null;
    public String A0S = null;
    public boolean A0F = false;
    public boolean A0I = false;
    public int A01 = -1;
    public int A00 = -1;
    public boolean A0M = false;
    public boolean A0J = false;
    public boolean A0H = false;
    public volatile boolean A0o = true;
    public boolean A0L = true;
    public boolean A0D = false;
    public Boolean A0C = null;
    public final boolean[] A0d = new boolean[C8DT.values().length];

    public C174978Eu(Context context, C174348Cb c174348Cb, C209529xi c209529xi, C174938Ep c174938Ep, C8ET c8et, C8EU c8eu, InterfaceC22251AiW interfaceC22251AiW, Executor executor) throws NumberFormatException {
        this.A0Y = c8et;
        this.A0Z = c8eu;
        this.A0T = c174348Cb;
        this.A0g = c174348Cb.A01;
        this.A0h = executor;
        this.A0X = c174938Ep;
        this.A0W = new C8F0(c174938Ep);
        this.A0U = new C8F2(context, new C8F1(c8et));
        this.A0V = new C8F3(c174938Ep, c8eu);
        this.A0a = interfaceC22251AiW;
        this.A0e = (ActivityManager) context.getSystemService("activity");
        hashCode();
        if (c209529xi != null) {
            hashCode();
            D10(new C174988Ev());
            A0A(c209529xi, null);
        }
    }

    public static C8Ea A00(C174978Eu c174978Eu) {
        C174938Ep c174938Ep = c174978Eu.A0X;
        if (c174938Ep.A0D == null || c174938Ep.A02() == null) {
            return null;
        }
        return (c174938Ep.A0D != null ? c174938Ep.A02() : null).mArExperimentUtil;
    }

    public static QNV A01(C54041Qmp c54041Qmp, Object obj) {
        C54041Qmp.A02(c54041Qmp);
        ByteBuffer byteBuffer = c54041Qmp.A07;
        int iHashCode = obj.hashCode();
        C199739cJ c199739cJ = new C199739cJ();
        c199739cJ.A00 = iHashCode;
        c199739cJ.A01 = byteBuffer;
        QNV qnv = new QNV();
        qnv.A00(c199739cJ);
        return qnv;
    }

    private InterfaceC56158Rwx A02(String str) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A0n;
        if (interfaceC56158Rwx != null) {
            return interfaceC56158Rwx;
        }
        C209529xi c209529xi = this.A0j;
        String str2 = c209529xi != null ? c209529xi.A0B : "null_config";
        C18960nH.A0E("FbMsqrdRenderer", "====== No proper logger !!!!!!!!!! ======");
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("use_case", str);
            if (str2 == null) {
                str2 = "null_product_name";
            }
            mapA0w.put("product_name", str2);
            qPLInstance.markerGenerateWithAnnotations(11282540, (short) 4, 1L, TimeUnit.MILLISECONDS, mapA0w);
        }
        return A0p;
    }

    public static final File A03(Context context, String str, String str2) throws IOException {
        C24750yX.A0I(context, str);
        File cacheDir = context.getCacheDir();
        AssetManager assets = context.getAssets();
        C24750yX.A0C(assets);
        File file = new File(cacheDir, str2);
        try {
            InputStream inputStreamOpen = assets.open(str);
            C24750yX.A0C(inputStreamOpen);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[Constants.LOAD_RESULT_NEED_REOPTIMIZATION];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i <= 0) {
                            return file;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } finally {
                    fileOutputStream.close();
                }
            } finally {
                inputStreamOpen.close();
            }
        } catch (IOException e) {
            throw new IOException(AbstractC10760Rg.A0Z("Could not open ", str), e);
        }
    }

    private Integer A04() {
        boolean zA1S = AnonymousClass001.A1S(this.A0N);
        InterfaceC22331Ajs interfaceC22331Ajs = this.A0T.A01;
        interfaceC22331Ajs.BXU(79);
        if (zA1S) {
            C8DW c8dw = this.A0N;
            Preconditions.checkNotNull(c8dw);
            AbstractC190708yR.A00(c8dw);
            C8DW c8dw2 = this.A0N;
            Preconditions.checkNotNull(c8dw2);
            c8dw2.A00();
        }
        return (this.A0N != null && interfaceC22331Ajs.BXU(79) && (AbstractC190708yR.A00(this.A0N) || this.A0N.A00() == C0RG.A01)) ? C0RG.A01 : C0RG.A00;
    }

    private void A05() {
        HybridLogSink hybridLogSink;
        if (this.A0I) {
            return;
        }
        C174938Ep c174938Ep = this.A0X;
        synchronized (c174938Ep) {
            C174938Ep.A00(c174938Ep).setupServiceHost(c174938Ep.A02());
            AREngineController aREngineControllerA00 = C174938Ep.A00(c174938Ep);
            C8EY c8ey = c174938Ep.A08;
            boolean z = c8ey.A03;
            C8EX c8ex = c8ey.A02;
            C174948Eq c174948Eq = c174938Ep.A06;
            if (c174948Eq != null) {
                C174928Eo c174928Eo = c174948Eq.A00;
                hybridLogSink = c174928Eo.A00;
                if (hybridLogSink == null) {
                    hybridLogSink = new HybridLogSink();
                    c174928Eo.A00 = hybridLogSink;
                }
            } else {
                hybridLogSink = c174938Ep.A05;
            }
            if (aREngineControllerA00.renderSessionInit(z, c8ex, 0, (GPUTimerImpl) null, hybridLogSink, c8ey.A00)) {
                aREngineControllerA00.updatePerSessionDebugConfiguration(c8ey.A01, false, false, false);
            }
        }
        this.A0I = true;
    }

    private void A06() {
        InterfaceC55534Rjz interfaceC55534Rjz = this.A03;
        if (interfaceC55534Rjz != null) {
            AHQ ahq = this.A0O;
            if (ahq != null) {
                Integer num = ahq.A00;
                Iterator it = ((R3K) interfaceC55534Rjz).A06.iterator();
                while (it.hasNext()) {
                    CaptureEventInputWrapper captureEventInputWrapper = (CaptureEventInputWrapper) it.next();
                    int i = 2;
                    if (num == C0RG.A00) {
                        i = 1;
                    }
                    captureEventInputWrapper.setCaptureDevicePosition(i);
                }
                this.A0O = null;
            }
            AHT aht = this.A0B;
            if (aht != null) {
                InterfaceC55534Rjz interfaceC55534Rjz2 = this.A03;
                int i2 = aht.A02;
                int i3 = aht.A01;
                float f = aht.A00;
                Iterator it2 = ((R3K) interfaceC55534Rjz2).A06.iterator();
                while (it2.hasNext()) {
                    ((CaptureEventInputWrapper) it2.next()).setPreviewViewInfo(i2, i3, f);
                }
                this.A0B = null;
            }
            AHR ahr = this.A0P;
            if (ahr != null) {
                InterfaceC55534Rjz interfaceC55534Rjz3 = this.A03;
                int i4 = ahr.A01;
                int i5 = ahr.A00;
                Iterator it3 = ((R3K) interfaceC55534Rjz3).A06.iterator();
                while (it3.hasNext()) {
                    ((CaptureEventInputWrapper) it3.next()).setCaptureDeviceSize(i4, i5);
                }
                this.A0P = null;
            }
            AHS ahs = this.A0Q;
            if (ahs != null) {
                InterfaceC55534Rjz interfaceC55534Rjz4 = this.A03;
                int i6 = ahs.A00;
                Iterator it4 = ((R3K) interfaceC55534Rjz4).A06.iterator();
                while (it4.hasNext()) {
                    ((CaptureEventInputWrapper) it4.next()).setRotation(i6);
                }
                this.A0Q = null;
            }
            AHF ahf = this.A0A;
            if (ahf != null) {
                InterfaceC55534Rjz interfaceC55534Rjz5 = this.A03;
                Integer num2 = ahf.A00;
                R3K r3k = (R3K) interfaceC55534Rjz5;
                if (r3k.A05 != num2) {
                    int iIntValue = num2.intValue();
                    int i7 = 1;
                    if (iIntValue != 1) {
                        i7 = 2;
                        if (iIntValue != 2) {
                            if (iIntValue != 0) {
                                throw AnonymousClass001.A0L("Incomplete setCaptureContext handling");
                            }
                            i7 = -1;
                        }
                    }
                    r3k.A05 = num2;
                    Iterator it5 = r3k.A06.iterator();
                    while (it5.hasNext()) {
                        ((CaptureEventInputWrapper) it5.next()).setCaptureContext(i7);
                    }
                }
                this.A0A = null;
            }
        }
    }

    private synchronized void A07() {
        AHQ ahq;
        AHR ahr;
        AHS ahs;
        if (this.A0l && this.A09 != null) {
            C175028Ez c175028Ez = this.A0f;
            if (c175028Ez.A03 && (ahq = c175028Ez.A00) != null && (ahr = c175028Ez.A01) != null && (ahs = c175028Ez.A02) != null) {
                c175028Ez.A03 = false;
                C8F0 c8f0 = this.A0W;
                int i = ahr.A01;
                int i2 = ahr.A00;
                Integer num = ahq.A00;
                Integer num2 = C0RG.A00;
                boolean zA1W = C18O.A1W(num, num2);
                int i3 = ahs.A00 * 90;
                int i4 = ahs.A01;
                int i5 = (zA1W ? 360 - ((i4 + i3) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) : (i4 - i3) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                boolean zA1W2 = C18O.A1W(num, num2);
                c8f0.A00 = i5;
                c8f0.A01 = zA1W2;
                C174938Ep.A00(c8f0.A02).setupImageSourceFacet(i, i2, i, i5, zA1W2);
                C174938Ep.A00(this.A0X).setCameraFacing(c175028Ez.A00.A00 != num2 ? 1 : 0);
            }
        }
    }

    private void A08(C209529xi c209529xi, int i) {
        ActivityManager activityManager;
        String str;
        String str2;
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance == null || (activityManager = this.A0e) == null || c209529xi == null || (str = c209529xi.A0G) == null) {
            return;
        }
        int iHashCode = str.hashCode();
        if (qPLInstance.isMarkerOn(16323880, iHashCode)) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            Runtime runtime = Runtime.getRuntime();
            long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
            long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
            MarkerEditor markerEditorWithMarker = qPLInstance.withMarker(16323880, iHashCode);
            switch (i) {
                case 4:
                    str2 = "effect_setting_started";
                    break;
                case 5:
                    str2 = "effect_setting_finished";
                    break;
                case 6:
                    str2 = "effect_setting_failed";
                    break;
                case 7:
                    str2 = "effect_first_frame_started";
                    break;
                case 8:
                    str2 = "effect_first_frame_finished";
                    break;
                case 9:
                    str2 = "effect_first_frame_async";
                    break;
                case 10:
                    str2 = "effect_first_frame_failed";
                    break;
                case 11:
                    str2 = "effect_getting_swapped";
                    break;
                case 12:
                    str2 = "effect_deselecting_started";
                    break;
                case 13:
                    str2 = "effect_deselecting_finished";
                    break;
                case 14:
                    str2 = "effect_new_selection_requested";
                    break;
                case 15:
                    str2 = "low_on_memory";
                    break;
                case 16:
                    str2 = "effect_frame_10";
                    break;
                case 17:
                    str2 = "effect_frame_30";
                    break;
                case 18:
                    str2 = "effect_frame_150";
                    break;
                default:
                    str2 = "effect_frame_600";
                    break;
            }
            markerEditorWithMarker.pointEditor(str2).addPointData("java_heap", jFreeMemory).addPointData("native_neap", nativeHeapAllocatedSize).addPointData(AbstractC93724aA.A00(303), memoryInfo.availMem).addPointData("is_low_mem", memoryInfo.lowMemory).markerEditingCompleted();
        }
    }

    private void A09(C209529xi c209529xi, int i) {
        String str;
        boolean z;
        InterfaceC22173Ah1 interfaceC22173Ah1B3I = A02(AbstractC10760Rg.A0V("logXEvent ", i)).B3I();
        if (c209529xi != null) {
            str = c209529xi.A0G;
            z = false;
        } else {
            str = "null_config_session";
            z = true;
        }
        A0K(interfaceC22173Ah1B3I.onEvent(i, str, z), AbstractC10760Rg.A0V("event_", i), c209529xi != null ? c209529xi.A0B : "null_config");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0A(C209529xi c209529xi, AbstractC201739hl abstractC201739hl) throws NumberFormatException {
        String string;
        String str;
        String str2;
        boolean zEquals;
        hashCode();
        C209529xi c209529xi2 = this.A0j;
        boolean zA00 = false;
        if (c209529xi2 != null && c209529xi != null) {
            int iAoS = (int) this.A0T.A01.AoS(22);
            if (iAoS != 1) {
                if (iAoS == 2) {
                    str = c209529xi2.A0G;
                    if (str != null && c209529xi2.A0P.equals(c209529xi.A0P) && c209529xi2.A0R.equals(c209529xi.A0R)) {
                        str2 = c209529xi.A0G;
                        zEquals = str.equals(str2);
                        if (zEquals) {
                        }
                    }
                } else if (iAoS == 3) {
                    zA00 = c209529xi2.A00(c209529xi);
                } else if (iAoS == 4) {
                    if (c209529xi2 != c209529xi) {
                        if (c209529xi2.getClass() == c209529xi.getClass() && c209529xi2.A00(c209529xi)) {
                            zEquals = AbstractC57752iI.A00(c209529xi2.A01, c209529xi.A01);
                            if (zEquals) {
                            }
                        }
                    }
                }
                if (!zA00) {
                }
            } else {
                if (c209529xi2.A0P.equals(c209529xi.A0P)) {
                    str = c209529xi2.A0R;
                    str2 = c209529xi.A0R;
                    zEquals = str.equals(str2);
                    if (zEquals) {
                    }
                }
                if (!zA00) {
                }
            }
        } else {
            if (!zA00) {
                this.A0H = true;
                if (c209529xi == null || TextUtils.isEmpty(c209529xi.A0F)) {
                    A0C(this.A0j, null);
                    this.A0j = null;
                    return;
                }
                A0D(this.A0j, null, "setMsqrdConfig-swapping", true);
                if (A0L("setMsqrdConfig1")) {
                    A09(c209529xi, 4);
                    A08(c209529xi, 4);
                }
                String str3 = c209529xi.A0G;
                if (str3 != null) {
                    if (QuickPerformanceLoggerProvider.getQPLInstance() != null) {
                        int instanceIdWithString = (int) this.A0a.getInstanceIdWithString(404365873, str3);
                        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                        if (qPLInstance != null) {
                            qPLInstance.markerStart(404365873, instanceIdWithString);
                            qPLInstance.markerAnnotate(404365873, instanceIdWithString, "effect::id", c209529xi.A0P);
                            String str4 = c209529xi.A0B;
                            if (str4 == null) {
                                str4 = "null_product_name";
                            }
                            qPLInstance.markerAnnotate(404365873, instanceIdWithString, "product::name", str4);
                            qPLInstance.markerAnnotate(404365873, instanceIdWithString, "effect::session::id", str3);
                        }
                    }
                    if (!A0L("setMsqrdConfig2")) {
                        InterfaceC22251AiW interfaceC22251AiW = this.A0a;
                        long instanceIdWithString2 = interfaceC22251AiW.getInstanceIdWithString(16321564, str3);
                        interfaceC22251AiW.markPoint(instanceIdWithString2, 2, str3);
                        interfaceC22251AiW.annotate(instanceIdWithString2, "is_fbcameralogger_dummy", A02("setMsqrdConfig") instanceof C174988Ev ? "true" : "false", str3);
                    }
                }
                this.A0j = c209529xi;
                this.A0k = abstractC201739hl;
                this.A0l = true;
                boolean z = c209529xi.A0i;
                String str5 = ConstantsKt.CAMERA_ID_FRONT;
                this.A0R = z ? ConstantsKt.CAMERA_ID_FRONT : c209529xi.A0P;
                if (!z) {
                    str5 = c209529xi.A0R;
                }
                this.A0S = str5;
                if (this.A0m) {
                    A0F(this, this.A09);
                    A0B(c209529xi, this.A0k);
                }
                if (this.A0J) {
                    C8F5 c8f5 = this.A08;
                    if (c8f5 == null) {
                        c8f5 = new C8F5(new C8F4(this));
                        this.A08 = c8f5;
                    }
                    InterfaceC22239AiJ interfaceC22239AiJ = (InterfaceC22239AiJ) c8f5.A03.get(c8f5.A00);
                    if (interfaceC22239AiJ != null) {
                        interfaceC22239AiJ.Cv1();
                        return;
                    }
                    return;
                }
                return;
            }
            string = c209529xi2 == null ? StrictModeDI.empty : c209529xi2.toString();
        }
        C18960nH.A0N("FbMsqrdRenderer", "Effect already set, current=%s", string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0101 A[Catch: IOException -> 0x0161, EffectsFrameworkException -> 0x05f5, TryCatch #3 {IOException -> 0x0161, blocks: (B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152), top: B:486:0x00fd, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x016f A[Catch: IOException -> 0x019c, EffectsFrameworkException -> 0x05f5, TRY_LEAVE, TryCatch #7 {IOException -> 0x019c, blocks: (B:303:0x016b, B:305:0x016f), top: B:492:0x016b, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x01aa A[Catch: IOException -> 0x01dc, EffectsFrameworkException -> 0x05f5, TryCatch #6 {IOException -> 0x01dc, blocks: (B:308:0x01a6, B:310:0x01aa, B:312:0x01d1), top: B:490:0x01a6, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x03ef A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x03fc A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0418 A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0459 A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0462 A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x04d1 A[Catch: UnsatisfiedLinkError -> 0x05df, all -> 0x05ea, TryCatch #0 {UnsatisfiedLinkError -> 0x05df, blocks: (B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a), top: B:480:0x04b4, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x053a A[Catch: UnsatisfiedLinkError -> 0x05df, all -> 0x05ea, TRY_LEAVE, TryCatch #0 {UnsatisfiedLinkError -> 0x05df, blocks: (B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a), top: B:480:0x04b4, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x054e A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0563 A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0581 A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0597 A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x05b6 A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x05c7 A[Catch: EffectsFrameworkException -> 0x05f5, TryCatch #5 {EffectsFrameworkException -> 0x05f5, blocks: (B:258:0x002f, B:260:0x003d, B:262:0x0041, B:263:0x0043, B:265:0x004d, B:266:0x0052, B:271:0x0063, B:273:0x0067, B:274:0x0070, B:276:0x0076, B:277:0x009b, B:278:0x00ae, B:280:0x00b4, B:281:0x00bf, B:282:0x00c1, B:286:0x00dd, B:285:0x00cd, B:290:0x00f6, B:291:0x00fd, B:293:0x0101, B:295:0x0125, B:296:0x0141, B:298:0x0145, B:299:0x0152, B:303:0x016b, B:305:0x016f, B:308:0x01a6, B:310:0x01aa, B:312:0x01d1, B:374:0x03d4, B:376:0x03df, B:378:0x03e3, B:380:0x03ef, B:381:0x03f2, B:383:0x03fc, B:384:0x0406, B:386:0x0418, B:389:0x041e, B:391:0x0422, B:392:0x0424, B:395:0x042c, B:398:0x0432, B:400:0x043c, B:401:0x043e, B:403:0x0442, B:404:0x0453, B:406:0x0459, B:407:0x045d, B:409:0x0462, B:411:0x0478, B:413:0x047e, B:414:0x0488, B:433:0x053d, B:435:0x054e, B:436:0x055b, B:438:0x0563, B:440:0x0571, B:441:0x0574, B:443:0x0578, B:444:0x057d, B:446:0x0581, B:447:0x058d, B:449:0x0597, B:451:0x05a3, B:452:0x05a5, B:454:0x05ad, B:456:0x05b1, B:453:0x05a7, B:458:0x05b6, B:459:0x05bf, B:461:0x05c7, B:463:0x05d1, B:468:0x05eb, B:469:0x05f4, B:314:0x01dd, B:316:0x01e8, B:318:0x01f3, B:319:0x01f7, B:326:0x0207, B:328:0x0212, B:329:0x0216, B:332:0x0223, B:373:0x03c7, B:307:0x019d, B:302:0x0162, B:335:0x0233, B:337:0x0237, B:339:0x023b, B:340:0x028b, B:342:0x0290, B:343:0x02a3, B:345:0x02a9, B:346:0x02b4, B:347:0x02d4, B:349:0x02d8, B:350:0x02e8, B:352:0x02ec, B:353:0x0321, B:355:0x0325, B:356:0x035a, B:358:0x035e, B:360:0x0362, B:363:0x0383, B:365:0x0387, B:366:0x0390, B:368:0x0394, B:369:0x03a7, B:371:0x03ad, B:372:0x03b8, B:362:0x0366, B:269:0x0059, B:415:0x04b4, B:417:0x04d1, B:418:0x04d5, B:430:0x04fd, B:432:0x053a, B:465:0x05e0, B:466:0x05e9), top: B:489:0x002f, inners: #3, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:462:0x05cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0B(C209529xi c209529xi, AbstractC201739hl abstractC201739hl) throws NumberFormatException {
        String str;
        C53710QYr c53710QYr;
        C207839te c207839te;
        C48619NCr c48619NCr;
        HashMap map;
        AnalyticsLogger analyticsLogger;
        String str2;
        String str3;
        String str4;
        String str5;
        C9YP c9yp;
        String str6;
        C48619NCr c48619NCr2;
        C48619NCr c48619NCr3;
        C8F5 c8f5;
        C8F7 c8f7;
        WeakReference weakReference;
        AudioPlatformComponentHost audioPlatformComponentHost;
        long length;
        long length2;
        String str7;
        String str8;
        String str9;
        String absolutePath;
        String absolutePath2;
        A07();
        if (c209529xi.A0h) {
            C8F0 c8f0 = this.A0W;
            int i = c209529xi.A05;
            int i2 = c209529xi.A04;
            int i3 = c209529xi.A03;
            boolean z = c209529xi.A0g;
            c8f0.A00 = i3;
            c8f0.A01 = z;
            C174938Ep.A00(c8f0.A02).setupImageSourceFacet(i, i2, i, i3, z);
        }
        C174938Ep c174938Ep = this.A0X;
        EffectServiceHost effectServiceHostA02 = c174938Ep.A02();
        String str10 = c209529xi.A0C;
        if (str10 != null) {
            effectServiceHostA02.mProductSessionId = str10;
        }
        try {
            FaceTrackerDataProviderConfig faceTrackerDataProviderConfig = c174938Ep.A02().mEffectServiceHostConfig.mFaceTrackerDataProviderConfig;
            Integer num = C0RG.A00;
            if (faceTrackerDataProviderConfig != null && faceTrackerDataProviderConfig.executionMode != 0) {
                num = C0RG.A01;
            }
            C8F2 c8f2 = this.A0U;
            Integer num2 = c209529xi.A09;
            Integer num3 = c209529xi.A0A;
            C53710QYr c53710QYr2 = c209529xi.A07;
            c8f2.A00 = c53710QYr2 != null ? new QYq(c53710QYr2) : C53710QYr.A00(c8f2.A02);
            if (c209529xi.A0j) {
                String absolutePath3 = null;
                try {
                    HashMap map2 = c209529xi.A0d;
                    if (map2 != null) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        Iterator itA0t = C18O.A0t(map2);
                        int i4 = 0;
                        while (itA0t.hasNext()) {
                            Object next = itA0t.next();
                            i4++;
                            File fileA03 = A03(c8f2.A02, AbstractC93734aB.A17(next, map2), AbstractC10760Rg.A0i("msqrd-", ".bin", i4));
                            mapA0w.put(next, fileA03.getAbsolutePath());
                            c8f2.A04.add(fileA03);
                        }
                        String[] strArr = (String[]) mapA0w.keySet().toArray(new String[0]);
                        String[] strArr2 = new String[mapA0w.size()];
                        for (int i5 = 0; i5 < mapA0w.size(); i5++) {
                            strArr2[i5] = mapA0w.get(strArr[i5]);
                        }
                        QYq qYq = c8f2.A00;
                        try {
                            C21126A9i c21126A9i = new C21126A9i(c8f2, c209529xi);
                            String str11 = c209529xi.A0J;
                            qYq.A00 = new C53496QKf(c21126A9i, num, num2, num3, str11 == null ? null : A03(c8f2.A02, str11, AbstractC10760Rg.A0Z("fb_", str11)).getAbsolutePath(), strArr, strArr2, false);
                        } catch (IOException e) {
                            e = e;
                            c8f2.A03.A01(e, c209529xi.A0d);
                            str9 = c209529xi.A0W;
                            if (str9 != null) {
                            }
                            str8 = c209529xi.A0K;
                            if (str8 != null) {
                            }
                            str7 = c209529xi.A0b;
                            if (str7 != null) {
                            }
                            c53710QYr = new C53710QYr(c8f2.A00);
                            c207839te = c53710QYr.A06;
                            if (c207839te != null) {
                                weakReference.get();
                                audioPlatformComponentHost = (AudioPlatformComponentHost) weakReference.get();
                                if (audioPlatformComponentHost != null) {
                                }
                            }
                            c48619NCr = C51690OyH.A01;
                            map = c53710QYr.A08;
                            if (map.containsKey(c48619NCr)) {
                            }
                            this.A0i = c53710QYr;
                            analyticsLogger = ((MessengerEffectServiceHost) c174938Ep.A02()).mAnalyticsLogger;
                            String str12 = c174938Ep.A02().mProductSessionId;
                            if (analyticsLogger != null) {
                            }
                            if (c209529xi.A00 == C9YP.USER_INTERACTION) {
                            }
                            c209529xi.A01 = null;
                            if (c207839te != null) {
                            }
                            str2 = c209529xi.A0G;
                            str3 = str2;
                            str4 = c174938Ep.A02().mProductSessionId;
                            str5 = c209529xi.A01;
                            c9yp = c209529xi.A00;
                            C8EU c8eu = this.A0Z;
                            C02M.A05("FbMsqrdRenderer:setEffect", -1313231090);
                            ((QuickPerformanceLogger) c8eu.A00.A04.get()).markerStart(16318510);
                            SystemClock.elapsedRealtime();
                            try {
                                this.A0F = true;
                                this.A0G = true;
                                this.A02 = 0L;
                                this.A0K = false;
                                List listCreateServiceConfigurations = c174938Ep.A02().createServiceConfigurations(c53710QYr);
                                String str13 = c209529xi.A0P;
                                String str14 = c209529xi.A0R;
                                List list = c209529xi.A0e;
                                AsyncAssetFetcher asyncAssetFetcher = new AsyncAssetFetcher(str13, str14, list == null ? ImmutableList.copyOf((Collection) list) : null, c209529xi.A06, c209529xi.A0i);
                                str6 = c209529xi.A0Q;
                                if (str6 == null) {
                                }
                                if (str2 == null) {
                                }
                                if (str4 == null) {
                                }
                                if (str5 != null) {
                                }
                                String str15 = c209529xi.A0F;
                                Preconditions.checkNotNull(str15);
                                C174938Ep.A00(c174938Ep).setEffect(str6, str14, str3, str4, str, c9yp.mCppValue, str15, c209529xi.A02, asyncAssetFetcher.getAsyncAssets(), listCreateServiceConfigurations, c53710QYr.A05, asyncAssetFetcher, null, this.A0b.A00.order);
                                C174938Ep.A00(c174938Ep).updatePerEffectDebugConfiguration(false, false, false, false);
                                this.A0V.A01 = true;
                                if (this.A05 != null) {
                                }
                                C02M.A00(-1705813693);
                                SystemClock.elapsedRealtime();
                                c48619NCr2 = C51684OyB.A01;
                                if (map.containsKey(c48619NCr2)) {
                                }
                                c48619NCr3 = C51697OyP.A01;
                                if (map.containsKey(c48619NCr3)) {
                                }
                                c8f5 = this.A08;
                                if (c8f5 == null) {
                                }
                                c8f5.A00 = C8F7.A03;
                                c8f5.A01 = true;
                                if (c174938Ep.A0D != null) {
                                }
                                A0H(this.A09);
                                if (abstractC201739hl != null) {
                                }
                                if (!A0L("setMsqrdConfigStage2")) {
                                }
                                this.A0V.A01 = true;
                            } catch (Throwable th) {
                                C02M.A00(-1705813693);
                                SystemClock.elapsedRealtime();
                                throw th;
                            }
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                }
                try {
                    str9 = c209529xi.A0W;
                    if (str9 != null) {
                        Context context = c8f2.A02;
                        File fileA032 = A03(context, str9, "fb_seg_init_net.pb");
                        String absolutePath4 = fileA032.getAbsolutePath();
                        List list2 = c8f2.A04;
                        list2.add(fileA032);
                        File fileA033 = A03(context, c209529xi.A0X, "fb_seg_predict_net.pb");
                        String absolutePath5 = fileA033.getAbsolutePath();
                        list2.add(fileA033);
                        String str16 = c209529xi.A0T;
                        if (str16 != null) {
                            File fileA034 = A03(context, str16, "fb_mcs_seg_init_net.pb");
                            absolutePath = fileA034.getAbsolutePath();
                            list2.add(fileA034);
                            File fileA035 = A03(context, c209529xi.A0U, "fb_mcs_seg_predict_net.pb");
                            absolutePath2 = fileA035.getAbsolutePath();
                            list2.add(fileA035);
                        } else {
                            absolutePath = null;
                            absolutePath2 = null;
                        }
                        String str17 = c209529xi.A0V;
                        if (str17 != null) {
                            File fileA036 = A03(context, str17, "fb_person_segmentation_et_model.pte");
                            absolutePath3 = fileA036.getAbsolutePath();
                            list2.add(fileA036);
                        }
                        C8F2.A00(c8f2, false, absolutePath4, absolutePath5, absolutePath, absolutePath2, absolutePath3);
                    }
                } catch (IOException e3) {
                    c8f2.A03.A00(false, e3);
                }
                try {
                    str8 = c209529xi.A0K;
                    if (str8 != null) {
                        Context context2 = c8f2.A02;
                        File fileA037 = A03(context2, str8, "fb_hair_seg_init_net.pb");
                        String absolutePath6 = fileA037.getAbsolutePath();
                        List list3 = c8f2.A04;
                        list3.add(fileA037);
                        File fileA038 = A03(context2, c209529xi.A0L, "fb_hair_seg_predict_net.pb");
                        String absolutePath7 = fileA038.getAbsolutePath();
                        list3.add(fileA038);
                        c8f2.A00.A00(LW6.A03, new LW6(absolutePath6, absolutePath7, false));
                    }
                } catch (IOException e4) {
                    c8f2.A03.A00(false, e4);
                }
                try {
                    str7 = c209529xi.A0b;
                    if (str7 != null) {
                        Context context3 = c8f2.A02;
                        File fileA039 = A03(context3, str7, "fb_xray_init_net.pb");
                        List list4 = c8f2.A04;
                        list4.add(fileA039);
                        list4.add(A03(context3, c209529xi.A0c, "fb_xray_predict_init_net.pb"));
                        list4.add(A03(context3, c209529xi.A0Z, "fb_xray_concepts.classes"));
                        String str18 = c209529xi.A0a;
                        if (str18 != null) {
                            list4.add(A03(context3, str18, "fb_xray_config.conf"));
                        }
                    }
                } catch (IOException e5) {
                    C8F1 c8f1 = c8f2.A03;
                    String str19 = c209529xi.A0b;
                    String str20 = c209529xi.A0c;
                    long[] jArr = new long[2];
                    if (str19 != null) {
                        File file = new File(str19);
                        length = file.exists() ? file.length() : 0L;
                    } else {
                        length = -1;
                    }
                    jArr[0] = length;
                    if (str20 != null) {
                        File file2 = new File(str20);
                        length2 = file2.exists() ? file2.length() : 0L;
                    } else {
                        length2 = -1;
                    }
                    jArr[1] = length2;
                    StringBuilder sbA0n = AnonymousClass001.A0n("onXRayLoadModelFailed");
                    int i6 = 0;
                    do {
                        long j = jArr[i6];
                        sbA0n.append(" ");
                        sbA0n.append(j);
                        i6++;
                    } while (i6 < 2);
                    c8f1.A00.A00.softReport("FbMsqrdRendererModelLoaderCallback", sbA0n.toString(), e5);
                }
            } else {
                String str21 = c209529xi.A0D;
                if (str21 != null && (str = c209529xi.A0E) != null) {
                    C54041Qmp c54041Qmp = new C54041Qmp(C193539Bf.A00, 256);
                    int iA05 = c54041Qmp.A05(str21);
                    int iA052 = c54041Qmp.A05(str);
                    c54041Qmp.A07(5);
                    c54041Qmp.A08(4, 149);
                    c54041Qmp.A08(3, 45000);
                    c54041Qmp.A09(1, iA052);
                    c54041Qmp.A09(0, iA05);
                    c54041Qmp.A0A(2, true);
                    c54041Qmp.A06(c54041Qmp.A04());
                    QNV qnvA01 = A01(c54041Qmp, C51637Owh.class);
                    EnumC52240Phk enumC52240Phk = EnumC52240Phk.A06;
                    C199749cK c199749cK = new C199749cK();
                    c199749cK.A01 = qnvA01;
                    c199749cK.A00 = enumC52240Phk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c8f2.A00.A07.put(enumC52240Phk, c199749cK);
                }
                HashMap map3 = c209529xi.A0d;
                if (map3 != null) {
                    String[] strArr3 = (String[]) map3.keySet().toArray(new String[0]);
                    String[] strArr4 = new String[map3.size()];
                    for (int i7 = 0; i7 < map3.size(); i7++) {
                        strArr4[i7] = map3.get(strArr3[i7]);
                    }
                    c8f2.A00.A00 = new C53496QKf(new C21125A9h(c8f2, c209529xi), num, num2, num3, c209529xi.A0J, strArr3, strArr4, false);
                }
                String str22 = c209529xi.A0K;
                if (str22 != null) {
                    c8f2.A00.A00(LW6.A03, new LW6(str22, c209529xi.A0L, c209529xi.A0k));
                }
                String str23 = c209529xi.A0Y;
                if (str23 != null) {
                    QYq qYq2 = c8f2.A00;
                    C54041Qmp c54041Qmp2 = new C54041Qmp(C193539Bf.A00, 64);
                    int iA053 = c54041Qmp2.A05(str23);
                    c54041Qmp2.A07(1);
                    c54041Qmp2.A09(0, iA053);
                    c54041Qmp2.A06(c54041Qmp2.A04());
                    QNV qnvA012 = A01(c54041Qmp2, C51639Owj.class);
                    EnumC52240Phk enumC52240Phk2 = EnumC52240Phk.A19;
                    C199749cK c199749cK2 = new C199749cK();
                    c199749cK2.A01 = qnvA012;
                    c199749cK2.A00 = enumC52240Phk2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qYq2.A07.put(enumC52240Phk2, c199749cK2);
                }
                String str24 = c209529xi.A0H;
                if (str24 != null) {
                    QYq qYq3 = c8f2.A00;
                    C54041Qmp c54041Qmp3 = new C54041Qmp(C193539Bf.A00, 64);
                    int iA054 = c54041Qmp3.A05(str24);
                    c54041Qmp3.A07(4);
                    c54041Qmp3.A09(0, iA054);
                    c54041Qmp3.A06(c54041Qmp3.A04());
                    QNV qnvA013 = A01(c54041Qmp3, C51638Owi.class);
                    EnumC52240Phk enumC52240Phk3 = EnumC52240Phk.A0O;
                    C199749cK c199749cK3 = new C199749cK();
                    c199749cK3.A01 = qnvA013;
                    c199749cK3.A00 = enumC52240Phk3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qYq3.A07.put(enumC52240Phk3, c199749cK3);
                }
                String str25 = c209529xi.A0W;
                if (str25 != null || c209529xi.A0T != null || c209529xi.A0V != null) {
                    C8F2.A00(c8f2, Boolean.valueOf(c209529xi.A0k), str25, c209529xi.A0X, c209529xi.A0T, c209529xi.A0U, c209529xi.A0V);
                }
                if (c209529xi.A0M != null) {
                    c8f2.A00.A01 = new C52331Pkm();
                }
                Map map4 = c209529xi.A0f;
                if (map4 != null) {
                    String[] strArr5 = (String[]) map4.keySet().toArray(new String[0]);
                    String[] strArr6 = new String[map4.size()];
                    for (int i8 = 0; i8 < map4.size(); i8++) {
                        strArr6[i8] = map4.get(strArr5[i8]);
                    }
                    c8f2.A00.A00(C51700OyS.A03, new C51700OyS(strArr5, strArr6, c209529xi.A0n));
                }
            }
            c53710QYr = new C53710QYr(c8f2.A00);
            c207839te = c53710QYr.A06;
            if (c207839te != null && (weakReference = c207839te.A02) != null) {
                weakReference.get();
                audioPlatformComponentHost = (AudioPlatformComponentHost) weakReference.get();
                if (audioPlatformComponentHost != null) {
                    audioPlatformComponentHost.setMuted(false);
                }
            }
            c48619NCr = C51690OyH.A01;
            map = c53710QYr.A08;
            if (map.containsKey(c48619NCr)) {
                this.A04 = ((C51690OyH) c53710QYr.A01(c48619NCr)).A00;
            }
            this.A0i = c53710QYr;
            analyticsLogger = ((MessengerEffectServiceHost) c174938Ep.A02()).mAnalyticsLogger;
            String str122 = c174938Ep.A02().mProductSessionId;
            if (analyticsLogger != null) {
                String str26 = c209529xi.A0B;
                if (str26 == null) {
                    str26 = "";
                }
                String str27 = c209529xi.A0Q;
                if (str27 == null) {
                    str27 = c209529xi.A0P;
                }
                String str28 = c209529xi.A0R;
                String str29 = c209529xi.A01;
                if (str29 == null) {
                    str29 = "";
                }
                String str30 = c209529xi.A0G;
                if (str30 == null) {
                    str30 = "";
                }
                boolean z2 = c209529xi.A0i;
                C9YP c9yp2 = c209529xi.A00;
                AnalyticsLoggerImpl analyticsLoggerImpl = (AnalyticsLoggerImpl) analyticsLogger;
                analyticsLoggerImpl.mProductName = str26;
                if (c9yp2 != null) {
                    analyticsLoggerImpl.mEffectStartIntent = c9yp2;
                }
                C174898El c174898El = analyticsLoggerImpl.mCameraARAnalyticsLogger;
                if (c174898El != null) {
                    C18P.A1I(str27, str28);
                    c174898El.A06 = z2;
                    c174898El.A00 = str26;
                    c174898El.A02 = str27;
                    c174898El.A03 = str28;
                    c174898El.A01 = str29;
                    c174898El.A04 = str30;
                    c174898El.A05 = str122;
                }
            }
            if (c209529xi.A00 == C9YP.USER_INTERACTION) {
                c209529xi.A00 = C9YP.SYSTEM;
            }
            c209529xi.A01 = null;
            if (c207839te != null) {
                InterfaceC56158Rwx interfaceC56158RwxA02 = A02("tryPassLoggerToAudioConfiguration");
                C52373PmB c52373PmB = new C52373PmB();
                c52373PmB.A00 = interfaceC56158RwxA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c207839te.A01 = c52373PmB;
                WeakReference weakReference2 = c207839te.A02;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((AudioPlatformComponentHostImpl) ((AudioPlatformComponentHost) weakReference2.get())).mAudioLogger = c52373PmB;
                }
            }
            str2 = c209529xi.A0G;
            str3 = str2;
            str4 = c174938Ep.A02().mProductSessionId;
            str5 = c209529xi.A01;
            c9yp = c209529xi.A00;
            C8EU c8eu2 = this.A0Z;
            C02M.A05("FbMsqrdRenderer:setEffect", -1313231090);
            ((QuickPerformanceLogger) c8eu2.A00.A04.get()).markerStart(16318510);
            SystemClock.elapsedRealtime();
        } catch (EffectsFrameworkException e6) {
            A0C(this.A0j, e6);
            this.A0j = null;
            String str31 = c209529xi.A0F;
            C8ET c8et = this.A0Y;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("setEffectToEngine failed, file exist: ");
            c8et.A00.softReport("FbMsqrdRenderer", AnonymousClass001.A0b(str31 != null ? Boolean.valueOf(AnonymousClass001.A1V(str31)) : "null path", sbA0k), e6);
            if (abstractC201739hl != null) {
                abstractC201739hl.A05(c209529xi.A0P, e6);
            }
        }
        try {
            this.A0F = true;
            this.A0G = true;
            this.A02 = 0L;
            this.A0K = false;
            List listCreateServiceConfigurations2 = c174938Ep.A02().createServiceConfigurations(c53710QYr);
            String str132 = c209529xi.A0P;
            String str142 = c209529xi.A0R;
            List list5 = c209529xi.A0e;
            AsyncAssetFetcher asyncAssetFetcher2 = new AsyncAssetFetcher(str132, str142, list5 == null ? ImmutableList.copyOf((Collection) list5) : null, c209529xi.A06, c209529xi.A0i);
            str6 = c209529xi.A0Q;
            if (str6 == null) {
                str6 = str132;
            }
            if (str2 == null) {
                str3 = "";
            }
            if (str4 == null) {
                str4 = "";
            }
            String str32 = str5 != null ? str5 : "";
            String str152 = c209529xi.A0F;
            Preconditions.checkNotNull(str152);
            C174938Ep.A00(c174938Ep).setEffect(str6, str142, str3, str4, str32, c9yp.mCppValue, str152, c209529xi.A02, asyncAssetFetcher2.getAsyncAssets(), listCreateServiceConfigurations2, c53710QYr.A05, asyncAssetFetcher2, null, this.A0b.A00.order);
            C174938Ep.A00(c174938Ep).updatePerEffectDebugConfiguration(false, false, false, false);
            this.A0V.A01 = true;
            if (this.A05 != null) {
                A0E(this, c174938Ep);
            }
            C02M.A00(-1705813693);
            SystemClock.elapsedRealtime();
            c48619NCr2 = C51684OyB.A01;
            if (map.containsKey(c48619NCr2)) {
                this.A03 = ((C51684OyB) c53710QYr.A01(c48619NCr2)).A00;
                A06();
            }
            c48619NCr3 = C51697OyP.A01;
            if (map.containsKey(c48619NCr3)) {
                this.A05 = ((C51697OyP) c53710QYr.A01(c48619NCr3)).A00;
                if (this.A0F) {
                    A0E(this, c174938Ep);
                }
                TGW tgw = this.A06;
                if (tgw != null) {
                    tgw.A01(this.A05);
                }
            }
            c8f5 = this.A08;
            if (c8f5 == null) {
                c8f5 = new C8F5(new C8F4(this));
                this.A08 = c8f5;
            }
            c8f5.A00 = C8F7.A03;
            c8f5.A01 = true;
            if (c174938Ep.A0D != null) {
                C9YO c9yo = c174938Ep.A02().mEffectManifest.frameFormatForPostProcessing;
                if (c9yo == C9YO.YUV) {
                    c8f7 = C8F7.A04;
                } else if (c9yo == C9YO.Y) {
                    c8f7 = C8F7.A02;
                }
                c8f5.A00 = c8f7;
            }
            A0H(this.A09);
            if (abstractC201739hl != null) {
                abstractC201739hl.A01(effectServiceHostA02.mAttribution, effectServiceHostA02.mEffectManifest, effectServiceHostA02, str132);
            }
            if (!A0L("setMsqrdConfigStage2")) {
                A09(c209529xi, 5);
                A08(c209529xi, 5);
            } else if (str2 != null) {
                InterfaceC22251AiW interfaceC22251AiW = this.A0a;
                interfaceC22251AiW.markPoint(interfaceC22251AiW.getInstanceIdWithString(16321564, str2), 3, str2);
            }
            this.A0V.A01 = true;
        } catch (UnsatisfiedLinkError e7) {
            throw new EffectsFrameworkException(e7.getMessage());
        }
    }

    private void A0C(C209529xi c209529xi, Exception exc) {
        A0G(this, this.A09);
        A0D(c209529xi, exc, AbstractC10760Rg.A0Z("unsetMsqrd-", exc != null ? "ex" : "noex"), false);
        this.A0k = null;
        this.A0l = false;
        this.A0i = null;
        C21139A9v c21139A9v = this.A07;
        if (c21139A9v != null) {
            c21139A9v.release();
            this.A07 = null;
        }
    }

    private void A0D(C209529xi c209529xi, Exception exc, String str, boolean z) {
        String str2;
        String str3;
        AnalyticsLogger analyticsLogger;
        if (c209529xi != null) {
            if (A0L(AbstractC10760Rg.A0Z("stopEffect1-", str))) {
                if (z) {
                    A09(c209529xi, 11);
                }
                A09(c209529xi, 12);
                A08(c209529xi, 12);
            } else {
                String str4 = c209529xi.A0G;
                if (str4 != null) {
                    InterfaceC22251AiW interfaceC22251AiW = this.A0a;
                    interfaceC22251AiW.markPoint(interfaceC22251AiW.getInstanceIdWithString(16321564, str4), 7, str4);
                }
            }
        }
        AbstractC201739hl abstractC201739hl = this.A0k;
        ((QuickPerformanceLogger) this.A0Z.A00.A04.get()).markerEnd(16318510, (short) 2);
        boolean z2 = this.A0F;
        C174938Ep c174938Ep = this.A0X;
        synchronized (c174938Ep) {
            if (z2) {
                if (c174938Ep.A0D != null) {
                    c174938Ep.A0D.stopEffect();
                    c174938Ep.A0D.cleanupServices();
                }
                AREngineController aREngineController = c174938Ep.A04;
                if (aREngineController != null) {
                    aREngineController.onEffectStopped();
                }
            } else if (c174938Ep.A0D != null) {
                c174938Ep.A0D.cleanupServices();
            }
        }
        C53710QYr c53710QYr = this.A0i;
        if (c53710QYr != null) {
            Iterator itA11 = AnonymousClass001.A11(c53710QYr.A08);
            while (itA11.hasNext()) {
                ((AbstractC53982QkK) itA11.next()).A05();
            }
        }
        TGW tgw = this.A06;
        if (tgw != null) {
            tgw.A01(null);
        }
        this.A0Q = null;
        this.A0P = null;
        this.A0O = null;
        this.A0B = null;
        this.A03 = null;
        this.A0F = false;
        C21139A9v c21139A9v = this.A07;
        if (c21139A9v != null) {
            c21139A9v.release();
            this.A07 = null;
        }
        if (exc == null) {
            if (c174938Ep.A0D != null && (analyticsLogger = ((MessengerEffectServiceHost) c174938Ep.A02()).mAnalyticsLogger) != null) {
                C21124A9g c21124A9g = new C21124A9g();
                c21124A9g.A00 = analyticsLogger;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C201879i2 c201879i2 = XplatSparsLogger.Companion;
                new XplatSparsLogger(new XplatRawEventLogger(c21124A9g));
            }
            if (c209529xi != null) {
                if (A0L(AbstractC10760Rg.A0Z("stopEffect3-", str))) {
                    A09(c209529xi, 13);
                    if (QuickPerformanceLoggerProvider.getQPLInstance() != null && (str3 = c209529xi.A0G) != null) {
                        A0I(str3, (short) 2);
                    }
                } else {
                    String str5 = c209529xi.A0G;
                    if (str5 != null) {
                        InterfaceC22251AiW interfaceC22251AiW2 = this.A0a;
                        interfaceC22251AiW2.endSuccess(interfaceC22251AiW2.getInstanceIdWithString(16321564, str5), str5);
                        A0I(str5, (short) 2);
                    }
                }
            }
        } else {
            if (c209529xi != null && !A0L(AbstractC10760Rg.A0Z("stopEffect4-", str))) {
                InterfaceC22251AiW interfaceC22251AiW3 = this.A0a;
                String str6 = c209529xi.A0G;
                long instanceIdWithString = interfaceC22251AiW3.getInstanceIdWithString(16321564, str6);
                String strA0Z = AbstractC10760Rg.A0Z("Loading effect error: ", exc.getMessage() == null ? "" : exc.getMessage());
                if (str6 == null) {
                    str6 = "";
                }
                interfaceC22251AiW3.endFail(instanceIdWithString, "renderer", 1, strA0Z, str6);
                A0I(str6, (short) 3);
            }
            if (A0L(AbstractC10760Rg.A0Z("stopEffect5-", str))) {
                A0K(A02(AbstractC10760Rg.A0Z("stopEffect-", str)).B3I().onFailureEvent(6, c209529xi != null ? c209529xi.A0G : "null_config_session", "renderer", 1, exc.getMessage() == null ? "EffectsFrameworkException" : exc.getMessage()), AbstractC10760Rg.A0Z("stopEffect5-", str), c209529xi != null ? c209529xi.A0B : "null_config");
                if (c209529xi != null && (str2 = c209529xi.A0G) != null) {
                    A0I(str2, (short) 3);
                }
            }
        }
        if (abstractC201739hl == null || !this.A0K) {
            return;
        }
        abstractC201739hl.A04(c209529xi != null ? c209529xi.A0P : null);
    }

    public static void A0E(C174978Eu c174978Eu, C174938Ep c174938Ep) {
        EffectManifest effectManifest = c174938Ep.A02().mEffectManifest;
        TMF tmf = c174978Eu.A05;
        TDd tDd = new TDd(effectManifest.supportsTapGesture, effectManifest.supportsPanGesture, effectManifest.supportsPinchGesture, effectManifest.supportsRotateGesture, effectManifest.supportsLongPressGesture, effectManifest.supportsRawTouchGesture, effectManifest.usesTouchService);
        tmf.A01 = tDd;
        TVk tVk = tmf.A00;
        if (tVk != null) {
            tVk.A0E = tDd;
            TVk.A03(tVk);
        }
    }

    public static void A0F(InterfaceC55821RqH interfaceC55821RqH, InterfaceC22205Ahf interfaceC22205Ahf) {
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0N);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0K);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0P);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0g);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0Q);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0S);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0J);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0R);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0c);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0D);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0I);
            interfaceC22205Ahf.CmM(interfaceC55821RqH, C8F8.A0X);
        }
    }

    public static void A0G(InterfaceC55821RqH interfaceC55821RqH, InterfaceC22205Ahf interfaceC22205Ahf) {
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0N);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0K);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0P);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0L);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0M);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0g);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0Q);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0S);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0J);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0R);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0c);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0D);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0I);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0A);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0b);
            interfaceC22205Ahf.DGv(interfaceC55821RqH, C8F8.A0X);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0H(InterfaceC22205Ahf interfaceC22205Ahf) {
        C8F8 c8f8;
        if (interfaceC22205Ahf != null) {
            C174938Ep c174938Ep = this.A0X;
            this.A0D = c174938Ep.A02().mEffectManifest.platformAlgorithmDataNeeded;
            if (!c174938Ep.A02().mEffectManifest.frameDataNeeded) {
                interfaceC22205Ahf.DGv(this, C8F8.A0A);
                interfaceC22205Ahf.DGv(this, C8F8.A0b);
                interfaceC22205Ahf.DGv(this, C8F8.A0M);
                interfaceC22205Ahf.DGv(this, C8F8.A0L);
                return;
            }
            if (c174938Ep.A02().mEffectManifest.sLAMNeeded) {
                C8Ea c8EaA00 = A00(this);
                if (c8EaA00 != null) {
                    Integer num = C0RG.A0j;
                    C24750yX.A0G(num, 0);
                    C1BN.A0A();
                    String strA0k = num.intValue() == 2 ? C18O.A0k(C1CO.A08(), 36877834744038226L) : "";
                    C209529xi c209529xi = this.A0j;
                    if (c209529xi != null) {
                        boolean z = strA0k.contains(c209529xi.A0P);
                        if (!c8EaA00.A00(C9Z9.A05, false) || z) {
                            interfaceC22205Ahf.DGv(this, C8F8.A0A);
                            c8f8 = C8F8.A0b;
                        } else {
                            AHL ahl = new AHL();
                            HashMap map = ahl.A00;
                            map.put("enableARCoreLightEstimation", Boolean.valueOf(c174938Ep.A02().mEffectManifest != null ? c174938Ep.A02().mEffectManifest.usesWorldTrackingEnvironmentLight : false));
                            map.put("enableARCoreHorizontalPlanes", Boolean.valueOf(c174938Ep.A02() != null ? c174938Ep.A02().mEffectManifest.horizontalTrackableDetectionNeeded : false));
                            map.put("enableARCoreVerticalPlanes", Boolean.valueOf(c174938Ep.A02() != null ? c174938Ep.A02().mEffectManifest.verticalTrackableDetectionNeeded : false));
                            EffectManifest effectManifest = c174938Ep.A02().mEffectManifest;
                            boolean z2 = false;
                            if (effectManifest != null) {
                                try {
                                    C8Ea c8EaA002 = A00(this);
                                    if (c8EaA002 != null) {
                                        boolean z3 = c8EaA002.A00(C9Z9.A06, false);
                                        if (effectManifest.usesSceneDepth || (effectManifest.usesMultiplane && z3)) {
                                            z2 = true;
                                        }
                                    }
                                } catch (Exception e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            map.put("enableARCoreDepth", Boolean.valueOf(z2));
                            interfaceC22205Ahf.CjM(ahl);
                            interfaceC22205Ahf.CmM(this, C8F8.A0A);
                            if (this.A0D) {
                                interfaceC22205Ahf.CmM(this, C8F8.A0b);
                            }
                        }
                    }
                }
                interfaceC22205Ahf.CmM(this, C8F8.A0L);
            }
            interfaceC22205Ahf.DGv(this, C8F8.A0A);
            c8f8 = C8F8.A0M;
            interfaceC22205Ahf.DGv(this, c8f8);
            interfaceC22205Ahf.CmM(this, C8F8.A0L);
        }
    }

    private void A0I(String str, short s) {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance != null) {
            qPLInstance.markerEnd(404365873, (int) this.A0a.getInstanceIdWithString(404365873, str), s);
        }
    }

    private void A0J(String str, short s) {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance != null) {
            InterfaceC22251AiW interfaceC22251AiW = this.A0a;
            qPLInstance.markerEnd(404361354, (int) interfaceC22251AiW.getInstanceIdWithString(404361354, str), s);
            qPLInstance.markerPoint(404365873, (int) interfaceC22251AiW.getInstanceIdWithString(404365873, str), "ar::engine::first::frame");
        }
    }

    public static void A0K(boolean z, String str, String str2) {
        QuickPerformanceLogger qPLInstance;
        if (z || (qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance()) == null) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("use_case", AbstractC10760Rg.A0Z("jni_null_", str));
        if (str2 == null) {
            str2 = "null_product_name";
        }
        mapA0w.put("product_name", str2);
        qPLInstance.markerGenerateWithAnnotations(11282540, (short) 4, 1L, TimeUnit.MILLISECONDS, mapA0w);
    }

    private boolean A0L(String str) {
        return this.A0T.A01.BXU(145) && !(A02(AbstractC10760Rg.A0Z("useARXLogger-", str)) instanceof C174988Ev);
    }

    public void A0M(InterfaceC22009Ae6 interfaceC22009Ae6) {
        C8F3 c8f3 = this.A0V;
        if (interfaceC22009Ae6 != null) {
            Set set = c8f3.A03;
            synchronized (set) {
                set.add(interfaceC22009Ae6);
            }
            c8f3.A01 = true;
        }
    }

    public void A0N(InterfaceC22009Ae6 interfaceC22009Ae6) {
        Set set = this.A0V.A03;
        synchronized (set) {
            set.remove(interfaceC22009Ae6);
        }
    }

    public void A0O(AHR ahr) {
        C175028Ez c175028Ez = this.A0f;
        if (ahr != null && !ahr.equals(c175028Ez.A01)) {
            c175028Ez.A01 = ahr;
            c175028Ez.A03 = true;
        }
        this.A0P = ahr;
        A06();
        A07();
    }

    @Override // p000X.C8DI
    public /* bridge */ /* synthetic */ C8DH Apu() {
        C8F5 c8f5 = this.A08;
        if (c8f5 != null) {
            return c8f5;
        }
        C8F5 c8f52 = new C8F5(new C8F4(this));
        this.A08 = c8f52;
        return c8f52;
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A01;
    }

    @Override // p000X.C8DJ
    public Map AxG() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("filter_type", "msqrd");
        String str = this.A0R;
        if (str != null) {
            mapA0w.put("effect_id", str);
        }
        String str2 = this.A0S;
        if (str2 != null) {
            mapA0w.put("effect_instance_id", str2);
        }
        C209529xi c209529xi = this.A0j;
        if (c209529xi != null) {
            mapA0w.put("effect_session_id", c209529xi.A0G);
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return "FbMsqrdRenderer";
    }

    @Override // p000X.InterfaceC22340Ak1
    public boolean BZQ() {
        if (!this.A0F) {
            return false;
        }
        C174938Ep c174938Ep = this.A0X;
        if (c174938Ep.A0D != null) {
            return c174938Ep.A02().mEffectManifest.multipleOutputsSupported;
        }
        return false;
    }

    @Override // p000X.InterfaceC55714RnF
    public boolean BaZ() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:314:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x02e3  */
    @Override // p000X.InterfaceC22245AiP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean C24(C8DF c8df, long j) throws NumberFormatException {
        boolean zA03;
        int i;
        AbstractC201739hl abstractC201739hl;
        ArrayList arrayListA0v;
        boolean z;
        C8Ea c8EaA00;
        Boolean boolValueOf;
        TMF tmf;
        C21139A9v c21139A9v;
        AbstractC53794QbQ.A01("FbMsqrdRenderer.onDrawFrameInternal");
        if (!this.A0m) {
            synchronized (this) {
                synchronized (this.A0c) {
                    if (!this.A0m && this.A0l) {
                        A05();
                        this.A0m = true;
                        if (this.A0M) {
                            C174938Ep.A00(this.A0X).resize(this.A01, this.A00);
                            this.A0M = false;
                        }
                        C209529xi c209529xi = this.A0j;
                        if (c209529xi != null) {
                            A0F(this, this.A09);
                            A0B(c209529xi, this.A0k);
                            if (this.A0J) {
                                C8F5 c8f5 = this.A08;
                                if (c8f5 == null) {
                                    c8f5 = new C8F5(new C8F4(this));
                                    this.A08 = c8f5;
                                }
                                InterfaceC22239AiJ interfaceC22239AiJ = (InterfaceC22239AiJ) c8f5.A03.get(c8f5.A00);
                                if (interfaceC22239AiJ != null) {
                                    interfaceC22239AiJ.Cv1();
                                }
                            }
                        }
                    }
                }
            }
            if (!this.A0m) {
                AbstractC53794QbQ.A00();
                return false;
            }
        }
        C209529xi c209529xi2 = this.A0j;
        if (this.A0G) {
            if (A0L("onDrawFrameInternal1")) {
                A09(c209529xi2, 7);
                A08(c209529xi2, 7);
            }
            AbstractC201739hl abstractC201739hl2 = this.A0k;
            if (abstractC201739hl2 != null) {
                abstractC201739hl2.A02(this.A0X.A02().mEffectManifest);
            }
            if (c209529xi2 != null) {
                C8Ea c8EaA002 = A00(this);
                A02(AbstractC10760Rg.A0Z("updateAnnotation ", "logEffectForceFBAEnabled")).B3I().updateAnnotation(c209529xi2.A0G, "forced_fba_enabled", c8EaA002 != null ? String.valueOf(c8EaA002.A00(C9Z9.A01, false)) : XplatRemoteAsset.UNKNOWN);
            }
        }
        if (this.A0E) {
            this.A0X.A02().setCurrentOptimizationMode(this.A0J ? EnumC198149Xs.A00 : EnumC198149Xs.A01);
            this.A0E = false;
        }
        if (this.A0J) {
            C21139A9v c21139A9v2 = this.A07;
            if (c21139A9v2 != null) {
                QXQ qxq = (QXQ) c21139A9v2.get();
                A0O(new AHR(qxq.A04, qxq.A02));
                this.A0W.A00(this.A07);
            }
            C174938Ep c174938Ep = this.A0X;
            if ((c174938Ep.A02().mEffectManifest == null || !c174938Ep.A02().mEffectManifest.usesWorldTracking) && (c21139A9v = this.A07) != null) {
                c21139A9v.release();
                this.A07 = null;
            }
        }
        QPw qPwA00 = c8df.A00();
        C174938Ep c174938Ep2 = this.A0X;
        int i2 = qPwA00.A00;
        int i3 = qPwA00.A01;
        C52664PrG c52664PrG = qPwA00.A02;
        int i4 = c52664PrG.A03;
        int i5 = c52664PrG.A01;
        c174938Ep2.A00 = i2;
        c174938Ep2.A02 = i3;
        c174938Ep2.A03 = i4;
        c174938Ep2.A01 = i5;
        boolean z2 = this.A0G;
        if (z2) {
            SystemClock.elapsedRealtime();
        }
        String str = c209529xi2 == null ? null : c209529xi2.A0G;
        if (z2 && !A0L("onDrawFrameInternal2")) {
            instanceIdWithString = str != null ? this.A0a.getInstanceIdWithString(16321564, str) : 0L;
            InterfaceC22251AiW interfaceC22251AiW = this.A0a;
            if (str == null) {
                str = "null_config_session";
            }
            interfaceC22251AiW.markPoint(instanceIdWithString, 4, str);
        }
        C02M.A05("AREngineController.doFrame", -1313231090);
        if (!this.A0l) {
            zA03 = false;
        } else if (this.A0L || !this.A0d[this.A0b.A00.ordinal()]) {
            z = true;
            c8EaA00 = A00(this);
            boolValueOf = this.A0C;
            if (boolValueOf == null && c8EaA00 != null) {
                boolValueOf = Boolean.valueOf(c8EaA00.A00(C9Z9.A02, false));
                this.A0C = boolValueOf;
            }
            if (boolValueOf == null && boolValueOf.booleanValue()) {
                try {
                    zA03 = c174938Ep2.A03(this.A0b, A04(), c8df.A04, c8df.A05, c8df.A03, j, c8df.A00, z);
                } catch (Exception e) {
                    C18960nH.A0H("FbMsqrdRenderer", "Exception in AREngineController.doFrame", e);
                    this.A0Y.A00.softReport("FbMsqrdRenderer", "AREngineController.doFrame has thrown an exception", e);
                    zA03 = false;
                }
            } else {
                zA03 = c174938Ep2.A03(this.A0b, A04(), c8df.A04, c8df.A05, c8df.A03, j, c8df.A00, z);
            }
            tmf = this.A05;
            if (tmf != null) {
                Iterator it = tmf.A03.iterator();
                while (it.hasNext()) {
                    ((TouchGesturesDelegateWrapper) it.next()).dispatchUnconsumedGestures();
                }
            }
            if (zA03) {
                this.A0H = false;
                this.A0L = false;
                this.A0d[this.A0b.A00.ordinal()] = true;
            }
        } else {
            z = false;
            if (!BZQ()) {
            }
            c8EaA00 = A00(this);
            boolValueOf = this.A0C;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(c8EaA00.A00(C9Z9.A02, false));
                this.A0C = boolValueOf;
            }
            if (boolValueOf == null) {
                zA03 = c174938Ep2.A03(this.A0b, A04(), c8df.A04, c8df.A05, c8df.A03, j, c8df.A00, z);
                tmf = this.A05;
                if (tmf != null) {
                }
                if (zA03) {
                }
            }
        }
        try {
            C8F3 c8f3 = this.A0V;
            C02M.A05("FacesCountReporter:handleFaceCountUpdate", -1313231090);
            try {
                int facesCount = C174938Ep.A00(c8f3.A02).getFacesCount();
                if (!c8f3.A01) {
                    boolean z3 = c8f3.A00 != facesCount;
                    c8f3.A01 = z3;
                    c8f3.A00 = facesCount;
                    Set set = c8f3.A03;
                    synchronized (set) {
                        if (set.isEmpty() || !c8f3.A01) {
                            arrayListA0v = null;
                        } else {
                            arrayListA0v = AnonymousClass001.A0v(set);
                            c8f3.A01 = false;
                        }
                    }
                    if (arrayListA0v != null) {
                        Iterator it2 = arrayListA0v.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC22009Ae6) it2.next()).C4F(c8f3.A00);
                        }
                    }
                    C02M.A00(-1705813693);
                }
            } finally {
                C02M.A00(-1705813693);
            }
        } catch (Exception e2) {
            C18960nH.A0H("FbMsqrdRenderer", "Exception in handleFaceCountUpdate", e2);
        }
        if (this.A0G) {
            this.A0G = false;
            AbstractC201739hl abstractC201739hl3 = this.A0k;
            if (!zA03 && abstractC201739hl3 != null) {
                abstractC201739hl3.A05(c209529xi2 == null ? "" : c209529xi2.A0P, new EffectsFrameworkException("First AR frame render failed"));
            }
            String str2 = "null_config_session";
            if (zA03) {
                SystemClock.elapsedRealtime();
                Debug.getNativeHeapAllocatedSize();
                if (A0L("logFirstFrameFinished1")) {
                    if (c209529xi2 != null) {
                        String str3 = c209529xi2.A0G;
                        if (str3 == null) {
                            str3 = "";
                        }
                        A0J(str3, (short) 2);
                    }
                    A09(c209529xi2, 8);
                    A08(c209529xi2, 8);
                } else {
                    if (c209529xi2 != null && (str2 = c209529xi2.A0G) == null) {
                        str2 = "";
                    }
                    this.A0a.markPoint(instanceIdWithString, 5, str2);
                    if (c209529xi2 != null) {
                        A0J(str2, (short) 2);
                    }
                }
            } else {
                if (c209529xi2 != null && (str2 = c209529xi2.A0G) == null) {
                    str2 = "";
                }
                if (A0L("logFirstFrameFinished2")) {
                    if (c209529xi2 != null) {
                        str2 = c209529xi2.A0G;
                        if (str2 == null) {
                            str2 = "";
                        }
                        A0J(str2, (short) 3);
                    }
                    A0K(A02("logFirstFrameFinished").B3I().onFailureEvent(10, str2, "renderer", 2, "Render first frame failed"), "logFirstFrameFinished", c209529xi2 != null ? c209529xi2.A0B : "null_config");
                } else {
                    this.A0a.endFail(instanceIdWithString, "renderer", 2, "Render first frame failed", str2);
                }
            }
        }
        long j2 = this.A02 + 1;
        this.A02 = j2;
        if (j2 == 10) {
            i = 16;
        } else if (j2 == 30) {
            i = 17;
        } else {
            if (j2 != 150) {
                if (j2 == 600) {
                    i = 19;
                }
                abstractC201739hl = this.A0k;
                if (zA03 && abstractC201739hl != null && c209529xi2 != null) {
                    if (!this.A0K) {
                        this.A0K = true;
                        abstractC201739hl.A03(c209529xi2.A0P);
                    }
                    abstractC201739hl.A00();
                }
                AbstractC53794QbQ.A00();
                return zA03;
            }
            i = 18;
        }
        A09(c209529xi2, i);
        A08(c209529xi2, i);
        abstractC201739hl = this.A0k;
        if (zA03) {
            if (!this.A0K) {
            }
            abstractC201739hl.A00();
        }
        AbstractC53794QbQ.A00();
        return zA03;
    }

    @Override // p000X.InterfaceC55821RqH
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        AbstractC203479ks abstractC203479ks = AbstractC203479ks.$redex_init_class;
        switch (interfaceC55820RqG.BLR().ordinal()) {
            case 3:
                AHN ahn = (AHN) interfaceC55820RqG;
                synchronized (this.A0c) {
                    if (this.A0l) {
                        C8F0 c8f0 = this.A0W;
                        C21139A9v c21139A9v = ahn.A00;
                        Preconditions.checkNotNull(c21139A9v);
                        c8f0.A00(c21139A9v);
                    }
                }
                return;
            case 5:
                A0O((AHR) interfaceC55820RqG);
                return;
            case 6:
                AHQ ahq = (AHQ) interfaceC55820RqG;
                C175028Ez c175028Ez = this.A0f;
                if (ahq != null && !ahq.equals(c175028Ez.A00)) {
                    c175028Ez.A00 = ahq;
                    c175028Ez.A03 = true;
                }
                this.A0O = ahq;
                A06();
                A07();
                return;
            case 7:
                AHS ahs = (AHS) interfaceC55820RqG;
                C175028Ez c175028Ez2 = this.A0f;
                if (ahs != null && !ahs.equals(c175028Ez2.A02)) {
                    c175028Ez2.A02 = ahs;
                    c175028Ez2.A03 = true;
                }
                if (this.A0T.A01.BXU(111)) {
                    C174938Ep c174938Ep = this.A0X;
                    if (c174938Ep.A0D != null) {
                        c174938Ep.A02().setCameraSensorRotation(ahs.A01);
                    }
                }
                this.A0Q = ahs;
                A06();
                A07();
                return;
            case 8:
                InterfaceC55534Rjz interfaceC55534Rjz = this.A03;
                if (interfaceC55534Rjz != null) {
                    Iterator it = ((R3K) interfaceC55534Rjz).A06.iterator();
                    while (it.hasNext()) {
                        ((CaptureEventInputWrapper) it.next()).startRecording();
                    }
                    return;
                }
                return;
            case 9:
                InterfaceC55534Rjz interfaceC55534Rjz2 = this.A03;
                if (interfaceC55534Rjz2 != null) {
                    Iterator it2 = ((R3K) interfaceC55534Rjz2).A06.iterator();
                    while (it2.hasNext()) {
                        ((CaptureEventInputWrapper) it2.next()).stopRecording();
                    }
                    return;
                }
                return;
            case 10:
                InterfaceC55534Rjz interfaceC55534Rjz3 = this.A03;
                if (interfaceC55534Rjz3 != null) {
                    Iterator it3 = ((R3K) interfaceC55534Rjz3).A06.iterator();
                    while (it3.hasNext()) {
                        ((CaptureEventInputWrapper) it3.next()).capturePhoto();
                    }
                    return;
                }
                return;
            case 11:
                InterfaceC55534Rjz interfaceC55534Rjz4 = this.A03;
                if (interfaceC55534Rjz4 != null) {
                    Iterator it4 = ((R3K) interfaceC55534Rjz4).A06.iterator();
                    while (it4.hasNext()) {
                        ((CaptureEventInputWrapper) it4.next()).finishCapturePhoto();
                    }
                    return;
                }
                return;
            case 12:
                AHG ahg = (AHG) interfaceC55820RqG;
                C21139A9v c21139A9v2 = this.A07;
                if (c21139A9v2 != null) {
                    c21139A9v2.release();
                    this.A07 = null;
                }
                boolean z = this.A0J;
                boolean z2 = ahg.A00;
                this.A0E = AbstractC93754aD.A1U(z ? 1 : 0, z2 ? 1 : 0);
                this.A0J = z2;
                return;
            case 13:
                this.A0A = (AHF) interfaceC55820RqG;
                A06();
                return;
            case 14:
                this.A0B = (AHT) interfaceC55820RqG;
                A06();
                return;
            case 17:
                AHP ahp = (AHP) interfaceC55820RqG;
                synchronized (this.A0c) {
                    A0A(ahp.A00, ahp.A01);
                }
                return;
            case 18:
                synchronized (this.A0c) {
                    C8EU c8eu = this.A0Z;
                    C02M.A05("FbMsqrdRenderer:resetEffect", -1313231090);
                    ((QuickPerformanceLogger) c8eu.A00.A04.get()).markerStart(16318510);
                    SystemClock.elapsedRealtime();
                    try {
                        this.A0G = true;
                        this.A02 = 0L;
                        this.A0K = false;
                        C174938Ep.A00(this.A0X).resetCurrentEffect();
                    } finally {
                        C02M.A00(-1705813693);
                        SystemClock.elapsedRealtime();
                    }
                }
                return;
            case 23:
                TGW tgw = ((AHK) interfaceC55820RqG).A00;
                if (tgw != null) {
                    this.A06 = tgw;
                    tgw.A01(this.A05);
                    return;
                }
                return;
            case 27:
                throw AnonymousClass001.A0R("getConfig");
            case 28:
                this.A0L = true;
                return;
            case 31:
            case 32:
                Preconditions.checkNotNull(null);
                throw C0RU.createAndThrow();
            case 44:
                synchronized (this.A0c) {
                    A05();
                }
                return;
            default:
                return;
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
        boolean z;
        this.A01 = i;
        this.A00 = i2;
        if (this.A0m) {
            C174938Ep.A00(this.A0X).resize(i, i2);
            z = false;
        } else {
            z = true;
        }
        this.A0M = z;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        this.A0f.A03 = true;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
        CYY(this.A01, this.A00);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        Arrays.fill(this.A0d, false);
        A0G(this, this.A09);
        if (this.A0m || this.A0I) {
            synchronized (this.A0c) {
                A0D(this.A0j, null, "release", false);
                this.A0m = false;
                C174938Ep c174938Ep = this.A0X;
                synchronized (c174938Ep) {
                    C174938Ep.A00(c174938Ep).releaseGl();
                    C174938Ep.A01(c174938Ep);
                }
                this.A0I = false;
            }
        }
        this.A0k = null;
        this.A0l = false;
        this.A0i = null;
        C21139A9v c21139A9v = this.A07;
        if (c21139A9v != null) {
            c21139A9v.release();
            this.A07 = null;
        }
        hashCode();
    }

    @Override // p000X.C8DL
    public boolean Crn() {
        return this.A0j != null && this.A0j.A0m && this.A0H;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
    }

    @Override // p000X.InterfaceC22029AeR
    public void CwI(C8DW c8dw) {
        this.A0N = c8dw;
    }

    @Override // p000X.InterfaceC22340Ak1
    public void CyS(C8DS c8ds) {
        C8DS c8ds2 = this.A0b;
        c8ds2.A00 = c8ds.A00;
        c8ds2.A01 = c8ds.A01;
    }

    @Override // p000X.C8DJ
    public void D10(InterfaceC56158Rwx interfaceC56158Rwx) {
        hashCode();
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.hashCode();
        }
        this.A0n = interfaceC56158Rwx;
        if (interfaceC56158Rwx != null) {
            boolean z = interfaceC56158Rwx instanceof C174988Ev;
            if (z) {
                C18960nH.A0F("FbMsqrdRenderer", "Dummy Logger used !!!");
            }
            QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
            if (qPLInstance != null) {
                qPLInstance.markerGenerate(11282540, z ? (short) 3 : (short) 2, 1L, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // p000X.InterfaceC55821RqH
    public void D42(InterfaceC22205Ahf interfaceC22205Ahf) {
        InterfaceC22205Ahf interfaceC22205Ahf2 = this.A09;
        if (interfaceC22205Ahf != interfaceC22205Ahf2) {
            if (interfaceC22205Ahf2 != null) {
                interfaceC22205Ahf2.DGv(this, C8F8.A0W);
                interfaceC22205Ahf2.DGv(this, C8F8.A0j);
                interfaceC22205Ahf2.DGv(this, C8F8.A0O);
                interfaceC22205Ahf2.DGv(this, C8F8.A0k);
            }
            if (interfaceC22205Ahf != null) {
                interfaceC22205Ahf.CmM(this, C8F8.A0W);
                interfaceC22205Ahf.CmM(this, C8F8.A0j);
                interfaceC22205Ahf.CmM(this, C8F8.A0O);
                interfaceC22205Ahf.CmM(this, C8F8.A0k);
            }
            if (this.A0l) {
                A0G(this, this.A09);
                A0F(this, interfaceC22205Ahf);
                if (this.A0m) {
                    A0H(interfaceC22205Ahf);
                }
            }
            this.A09 = interfaceC22205Ahf;
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public final boolean D8y() {
        C209529xi c209529xi = this.A0j;
        if (c209529xi != null) {
            return c209529xi.A0l;
        }
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        return this.A0o && this.A0l;
    }

    @Override // p000X.InterfaceC22339Ak0
    public void setEnabled(boolean z) {
        this.A0o = z;
    }
}
