package p000X;

import android.content.Context;
import android.os.HandlerThread;
import android.view.View;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.cameracore.camerasdk.common.CameraStateException;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8CV */
/* loaded from: classes5.dex */
public final class C8CV implements InterfaceC22250AiV, RtcCameraViewCoordinator {
    public int A00;
    public int A01;
    public int A02;
    public Context A03;
    public HandlerThread A04;
    public WindowManager A05;
    public C53568QOk A06;
    public InterfaceC22263Aij A07;
    public EnumC174368Cd A08;
    public C208129uN A09;
    public C174378Ce A0A;
    public C174348Cb A0B;
    public C8CX A0C;
    public InterfaceC22092Afa A0D;
    public C8CW A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C177158Rg A0J;
    public final FbUserSession A0K;
    public final C8Cs A0L;
    public final C0M4 A0M = new C271818c(65727);
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final InterfaceC56158Rwx A0R;
    public final C8FA A0S;
    public volatile C8D2 A0T;

    /* JADX WARN: Type inference failed for: r0v41, types: [X.8FA] */
    public C8CV(Context context, FbUserSession fbUserSession, InterfaceC22092Afa interfaceC22092Afa, final C8BY c8by, int i) throws NumberFormatException {
        this.A03 = context;
        C177158Rg c177158Rg = (C177158Rg) AbstractC272018e.A07(context, 66397);
        this.A0J = c177158Rg;
        this.A0E = new C8CW(c177158Rg);
        this.A05 = (WindowManager) C28231Dh.A01(this.A03, 131208);
        this.A0C = (C8CX) AbstractC272018e.A05(66327);
        this.A0I = new C271818c(16398);
        this.A0H = new C271818c(16494);
        this.A0G = new C271818c(65755);
        this.A0F = new C271818c(16518);
        C8CY.A00.A00(this.A03);
        this.A0B = new C174348Cb((InterfaceC22331Ajs) this.A0C.A00.get(), true);
        this.A01 = C8CW.A01(this.A0E, this.A02);
        this.A00 = C8CW.A00(this.A0E, this.A02);
        this.A08 = EnumC174368Cd.FRONT;
        this.A0D = interfaceC22092Afa;
        String string = AbstractC066106z.A00().toString();
        int i2 = this.A02;
        this.A0A = new C174378Ce((i2 == 1 || i2 == 3) ? this.A01 : this.A00, (i2 == 1 || i2 == 3) ? this.A00 : this.A01);
        this.A02 = this.A05.getDefaultDisplay().getRotation();
        AtomicLong atomicLong = C174388Cf.A03;
        this.A0R = new C174388Cf(new InterfaceC22201AhZ() { // from class: X.8Cg
            @Override // p000X.InterfaceC22201AhZ
            public C0NH Anz() {
                return C18N.A0I(this.A00.A0M);
            }

            @Override // p000X.InterfaceC22201AhZ
            public AwakeTimeSinceBootClock B0y() {
                return (AwakeTimeSinceBootClock) this.A00.A0G.get();
            }

            @Override // p000X.InterfaceC22201AhZ
            public QuickPerformanceLogger B8F() {
                return (QuickPerformanceLogger) this.A00.A0H.get();
            }

            @Override // p000X.InterfaceC22201AhZ
            public InterfaceC12540aG BLc() {
                return (InterfaceC12540aG) this.A00.A0F.get();
            }
        }, "messenger_rtc", string, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340297375290066L));
        this.A0K = fbUserSession;
        this.A0Q = C273518x.A00(16458);
        this.A0O = C273518x.A00(16422);
        this.A0P = C273318u.A00(66329);
        this.A0N = C273318u.A00(69391);
        this.A0L = new C8Cs(context, fbUserSession, this, this.A0J, c8by, i);
        Long.parseLong((String) AbstractC272018e.A07(this.A03, 66270));
        this.A0S = new Object() { // from class: X.8FA
            public final List A00 = new ArrayList();
        };
        Runnable runnable = new Runnable(this) { // from class: X.8FB
            public static final String __redex_internal_original_name = "MsqrdCameraViewCoordinatorBase$getMediaCaptureSinkRunnable$1";
            public final /* synthetic */ C8CV A00;

            {
                this.A00 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC22235AiE interfaceC22235AiEA04 = C8BY.A04(c8by);
                if (interfaceC22235AiEA04 != null) {
                    C8CV c8cv = this.A00;
                    if (c8cv.A0L == null) {
                        throw AnonymousClass001.A0T("MsqrdCameraViewCoordinator should be created before setting Camera on MediaCaptureSinkInterface");
                    }
                    interfaceC22235AiEA04.setCamera(c8cv);
                }
            }
        };
        if (C8BY.A0W(c8by)) {
            runnable.run();
        } else {
            ((ExecutorService) this.A0O.A00.get()).submit(runnable);
        }
    }

    private final synchronized void A00() {
        C8D2 c8d2 = this.A0T;
        if (c8d2 != null) {
            this.A0T = null;
            c8d2.A0C();
        }
        HandlerThread handlerThread = this.A04;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.A04 = null;
    }

    public InterfaceC22263Aij A01() {
        return C8FK.A00(this.A03, this.A08, this.A0B, this.A0R, null, C0RG.A0C);
    }

    public C4H6 A02(FbUserSession fbUserSession, C4LW c4lw, boolean z) {
        InterfaceC22263Aij interfaceC22263Aij = this.A07;
        return interfaceC22263Aij != null ? interfaceC22263Aij.AGH(new C9C0(fbUserSession, this, true, z), c4lw, z) : AbstractC165617oR.A0h(new CameraStateException(10004, "Camera device is null"));
    }

    public void A03(FbUserSession fbUserSession, InterfaceC22158Agm interfaceC22158Agm) {
        C24750yX.A0G(fbUserSession, 0);
        C8Cs c8Cs = this.A0L;
        C24750yX.A0F(c8Cs);
        C8Cs.A01(c8Cs, C8I9.A02, false);
        ((C8I7) c8Cs.A04.get()).A0C(c8Cs.A0I);
        c8Cs.A0K = null;
        A00();
        InterfaceC22263Aij interfaceC22263Aij = this.A07;
        if (interfaceC22263Aij != null) {
            interfaceC22263Aij.AGH(interfaceC22158Agm, null, false);
        }
    }

    public void A04(FbUserSession fbUserSession, Throwable th) {
        if (!(th instanceof CameraStateException) || ((AbstractC52316PkX) th).mErrorCode != 10008) {
            this.A0D.BtU();
            return;
        }
        InterfaceC22263Aij interfaceC22263AijA01 = A01();
        this.A07 = interfaceC22263AijA01;
        interfaceC22263AijA01.CfF(new C175038Fa(fbUserSession, this, false));
    }

    @Override // p000X.InterfaceC22250AiV
    public void AEn() {
        int rotation = this.A05.getDefaultDisplay().getRotation();
        if (this.A02 != rotation) {
            DIz(rotation);
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public Integer Adc() {
        return this.A08.ordinal() != 0 ? C0RG.A0C : C0RG.A01;
    }

    @Override // p000X.InterfaceC22250AiV
    public InterfaceC22260Aig Al9() {
        C8Cs c8Cs = this.A0L;
        C24750yX.A0F(c8Cs);
        return (InterfaceC22260Aig) c8Cs.A08.get();
    }

    @Override // p000X.InterfaceC22250AiV
    public Object BKT(View view) {
        C24750yX.A0G(view, 0);
        C8Cs c8Cs = this.A0L;
        C24750yX.A0F(c8Cs);
        if (c8Cs.A0K != null) {
            return c8Cs.A0K.A0A(view);
        }
        return null;
    }

    @Override // p000X.InterfaceC22250AiV
    public /* synthetic */ boolean Bch() {
        return false;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void CwQ(AudioGraphClientProvider audioGraphClientProvider) {
        C8Cs c8Cs = this.A0L;
        if (c8Cs == null) {
            C24750yX.A0F(c8Cs);
        }
        c8Cs.A01 = audioGraphClientProvider;
        C0M4 c0m4 = c8Cs.A08;
        if (c0m4.get() != null) {
            ((InterfaceC22260Aig) c0m4.get()).CwQ(audioGraphClientProvider);
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public void Cye(ScaledTextureView scaledTextureView) {
        C8Cs c8Cs = this.A0L;
        C24750yX.A0F(c8Cs);
        if (c8Cs.A0K == null) {
            c8Cs.A0D = null;
            if (scaledTextureView == null) {
                return;
            } else {
                C8Cs.A00(c8Cs);
            }
        }
        AnonymousClass066.A00(c8Cs.A0K);
        if (scaledTextureView != c8Cs.A0D) {
            if (scaledTextureView != null) {
                C8D2.A02(scaledTextureView, c8Cs.A0K, EnumC52169Pdz.A02, null, C8DT.A04);
            }
            if (c8Cs.A0D != null) {
                c8Cs.A0K.A0K(c8Cs.A0D);
            }
        }
        c8Cs.A0D = scaledTextureView;
    }

    @Override // p000X.InterfaceC22250AiV
    public void D3U(C201209gf c201209gf) {
        C8Cs c8Cs = this.A0L;
        C24750yX.A0F(c8Cs);
        c8Cs.A02(c201209gf);
    }

    @Override // p000X.InterfaceC22250AiV
    public ListenableFuture DEN(C4LW c4lw) {
        EnumC174368Cd enumC174368Cd = this.A08;
        EnumC174368Cd enumC174368Cd2 = EnumC174368Cd.FRONT;
        if (enumC174368Cd == enumC174368Cd2) {
            enumC174368Cd2 = EnumC174368Cd.BACK;
        }
        this.A08 = enumC174368Cd2;
        return A02(AbstractC93754aD.A0N(this.A03), c4lw, true);
    }

    @Override // p000X.InterfaceC22250AiV
    public void DHn(int i) {
        C8Cs c8Cs = this.A0L;
        C24750yX.A0F(c8Cs);
        int i2 = c8Cs.A00;
        if (i != i2) {
            c8Cs.A00 = i;
            if (i2 < 2) {
                if (i < 2) {
                    return;
                }
            } else if (i >= 2) {
                return;
            }
            C9CD c9cd = c8Cs.A0C;
            if (c8Cs.A0K == null || c9cd == null) {
                return;
            }
            boolean zA1U = C18O.A1U(c8Cs.A00, 2);
            C8D2 c8d2 = c8Cs.A0K;
            if (zA1U) {
                c8d2.A0M(c9cd);
            } else {
                c8d2.A0b.A04(c9cd);
            }
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public void DIz(int i) {
        C9CD c9cd;
        C8D2 c8d2 = this.A0T;
        if (c8d2 != null) {
            this.A02 = i;
            c8d2.A0H(i);
        }
        C8Cs c8Cs = this.A0L;
        C24750yX.A0F(c8Cs);
        if (c8Cs.A0K == null || (c9cd = c8Cs.A0C) == null) {
            return;
        }
        C8CV c8cv = c8Cs.A0G;
        int i2 = c8cv.A02;
        int i3 = (i2 == 1 || i2 == 3) ? c8cv.A01 : c8cv.A00;
        int i4 = (i2 == 1 || i2 == 3) ? c8cv.A00 : c8cv.A01;
        c9cd.A0D = Integer.valueOf(i3);
        c9cd.A0C = Integer.valueOf(i4);
    }

    @Override // p000X.InterfaceC22250AiV
    public void destroy() {
        ListenableFuture listenableFutureAZj;
        C8Cs c8Cs = this.A0L;
        C24750yX.A0F(c8Cs);
        boolean zA1X = C18N.A1X((InterfaceC90164Io) ((C8J0) C1C7.A04(c8Cs.A0F, 66850)).A01.getValue(), 36326094656002994L);
        C8BY c8by = c8Cs.A0B;
        if (zA1X) {
            InterfaceC22240AiK interfaceC22240AiK = c8by.A0A;
            if (interfaceC22240AiK == null || (listenableFutureAZj = interfaceC22240AiK.AZj()) == null) {
                listenableFutureAZj = C1FJ.A01;
            }
            C187318rZ c187318rZ = new C187318rZ((Function1) C21811Aam.A00, 14);
            C1E5 c1e5 = C1E5.A01;
            C1E6.A0E(new C8sM(c8Cs, 1), AbstractRunnableC48392Bg.A00(new C187318rZ((Function1) C21810Aal.A00, 14), AbstractRunnableC48392Bg.A00(c187318rZ, listenableFutureAZj, InterruptedException.class, c1e5), ExecutionException.class, c1e5), c1e5);
        } else {
            InterfaceC22235AiE interfaceC22235AiEA04 = C8BY.A04(c8by);
            if (interfaceC22235AiEA04 != null) {
                interfaceC22235AiEA04.setCamera(null);
            }
        }
        c8Cs.A02(null);
        C8CV c8cv = c8Cs.A0G;
        synchronized (c8cv) {
            InterfaceC22263Aij interfaceC22263Aij = c8cv.A07;
            if (interfaceC22263Aij != null) {
                interfaceC22263Aij.destroy();
                c8cv.A07 = null;
            }
        }
        ((InterfaceC22260Aig) c8Cs.A08.get()).onStop();
        C8Cs.A01(c8Cs, C8I9.A02, false);
        ((C8I7) c8Cs.A04.get()).A0C(c8Cs.A0I);
        c8Cs.A0K = null;
        A00();
    }

    @Override // p000X.InterfaceC22250AiV
    public void start() {
        final C8Cs c8Cs = this.A0L;
        if (c8Cs == null) {
            C24750yX.A0F(c8Cs);
        }
        InterfaceC22263Aij interfaceC22263Aij = c8Cs.A0G.A07;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen()) {
            Runnable runnable = new Runnable() { // from class: X.8FJ
                public static final String __redex_internal_original_name = "MsqrdCameraViewCoordinator$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C8Cs c8Cs2 = c8Cs;
                    if (C8BY.A04(c8Cs2.A0B) == null) {
                        C18960nH.A02(C8Cs.class, "Null MediaCaptureSink when trying to start camera.");
                    } else {
                        C8Cs.A00(c8Cs2);
                    }
                }
            };
            if (C8BY.A0W(c8Cs.A0B)) {
                runnable.run();
            } else {
                ((ExecutorService) c8Cs.A05.get()).submit(runnable);
            }
        }
        InterfaceC22263Aij interfaceC22263Aij2 = this.A07;
        if (interfaceC22263Aij2 == null || !interfaceC22263Aij2.isOpen()) {
            FbUserSession fbUserSession = this.A0K;
            C8D2 c8d2 = this.A0T;
            if (c8d2 != null) {
                c8d2.A0E();
                if (this.A07 == null) {
                    InterfaceC22263Aij interfaceC22263AijA01 = A01();
                    this.A07 = interfaceC22263AijA01;
                    if (interfaceC22263AijA01.isOpen()) {
                        this.A07.AGH(new C9C0(fbUserSession, this, true, false), null, false);
                        return;
                    }
                }
                this.A07.CfF(new C175038Fa(fbUserSession, this, false));
            }
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public void stop() {
        final C8Cs c8Cs = this.A0L;
        if (c8Cs == null) {
            C24750yX.A0F(c8Cs);
        }
        InterfaceC22263Aij interfaceC22263Aij = c8Cs.A0G.A07;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen()) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.APH
            public static final String __redex_internal_original_name = "MsqrdCameraViewCoordinator$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                C8Cs c8Cs2 = c8Cs;
                if (C8BY.A04(c8Cs2.A0B) == null) {
                    C18960nH.A02(C8Cs.class, "Null MediaCaptureSink when trying to stop camera.");
                    return;
                }
                C8CV c8cv = c8Cs2.A0G;
                FbUserSession fbUserSession = c8Cs2.A0F;
                synchronized (c8cv) {
                    C24750yX.A0G(fbUserSession, 0);
                    c8cv.A03(fbUserSession, new C9C0(fbUserSession, c8cv, false, false));
                }
                ((InterfaceC22260Aig) c8Cs2.A08.get()).onStop();
            }
        };
        if (C8BY.A0W(c8Cs.A0B)) {
            runnable.run();
        } else {
            ((ExecutorService) c8Cs.A05.get()).submit(runnable);
        }
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestTargetFps(final FbUserSession fbUserSession, int i) {
        if (i >= 1) {
            C177158Rg c177158Rg = this.A0J;
            if (c177158Rg.A03() == null || c177158Rg.A03().intValue() != i) {
                c177158Rg.A06(Integer.valueOf(i));
                C18N.A14(this.A0I).execute(new Runnable() { // from class: X.ARP
                    public static final String __redex_internal_original_name = "CameraViewCoordinatorBase$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A02(fbUserSession, null, false);
                    }
                });
            }
        }
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public int suggestVideoCaptureSettings(int i, int i2, int i3) {
        C177158Rg c177158Rg = this.A0J;
        AbstractC93744aC.A17(FbInjector.A00());
        if (!C18N.A1X(C1CO.A08(), 36322748875689311L) && c177158Rg.A02() == i && c177158Rg.A01() == i2 && c177158Rg.A03() != null && c177158Rg.A03().intValue() == i3) {
            return 1;
        }
        c177158Rg.A05(i);
        c177158Rg.A04(i2);
        c177158Rg.A06(Integer.valueOf(i3));
        final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(this.A03, 65552));
        C18N.A14(this.A0I).execute(new Runnable() { // from class: X.ARQ
            public static final String __redex_internal_original_name = "CameraViewCoordinatorBase$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                this.A02(fbUserSessionA06, null, false);
            }
        });
        return 1;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestVideoResolution(int i, int i2) {
        C177158Rg c177158Rg = this.A0J;
        if (c177158Rg.A02() == i && c177158Rg.A01() == i2) {
            return;
        }
        c177158Rg.A05(i);
        c177158Rg.A04(i2);
        final FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this.A03);
        C18N.A14(this.A0I).execute(new Runnable() { // from class: X.ARO
            public static final String __redex_internal_original_name = "CameraViewCoordinatorBase$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                this.A02(fbUserSessionA0N, null, false);
            }
        });
    }
}
