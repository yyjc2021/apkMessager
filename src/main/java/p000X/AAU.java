package p000X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.cameracore.camerasdk.common.CameraStateException;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes5.dex */
public final class AAU implements InterfaceC22250AiV, RtcCameraViewCoordinator {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public WindowManager A06;
    public C53568QOk A07;
    public InterfaceC22263Aij A08;
    public EnumC174368Cd A09;
    public C208129uN A0A;
    public C174378Ce A0B;
    public C174348Cb A0C;
    public C8CX A0D;
    public C0Js A0E;
    public InterfaceC22092Afa A0F;
    public C174508Cu A0G;
    public C8CW A0H;
    public C201209gf A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C177158Rg A0N;
    public C8BY A0O;
    public C9CD A0P;
    public InterfaceC21928Acm A0Q;
    public final FbUserSession A0R;
    public final InterfaceC21928Acm A0S;
    public final C0M4 A0T;
    public final InterfaceC56158Rwx A0U;
    public final FbUserSession A0V;

    public AAU(Context context, FbUserSession fbUserSession, InterfaceC22092Afa interfaceC22092Afa, C8BY c8by, int i) {
        EnumC174368Cd enumC174368Cd = EnumC174368Cd.FRONT;
        this.A0T = AbstractC93744aC.A0G();
        this.A05 = context;
        this.A0R = fbUserSession;
        C177158Rg c177158Rg = (C177158Rg) AbstractC272018e.A07(context, 66397);
        this.A0N = c177158Rg;
        this.A0H = new C8CW(c177158Rg);
        this.A0G = new C174508Cu(this.A0N);
        this.A06 = (WindowManager) C28231Dh.A01(this.A05, 131208);
        this.A0D = (C8CX) AbstractC272018e.A05(66327);
        this.A0M = C271818c.A00(16398);
        this.A0L = C271818c.A00(16494);
        this.A0K = C271818c.A00(65755);
        C8CY.A00.A00(this.A05);
        this.A0C = new C174348Cb((InterfaceC22331Ajs) this.A0D.A00.get(), true);
        this.A01 = C8CW.A01(this.A0H, this.A02);
        this.A00 = C8CW.A00(this.A0H, this.A02);
        this.A0O = c8by;
        this.A09 = enumC174368Cd;
        this.A0F = interfaceC22092Afa;
        String strA0e = C18O.A0e();
        this.A0B = new C174378Ce(A05(), A04());
        this.A02 = this.A06.getDefaultDisplay().getRotation();
        AtomicLong atomicLong = C174388Cf.A03;
        this.A0U = new C174388Cf(new AFO(fbUserSession, this, 0), "messenger_rtc", strA0e, false);
        this.A03 = i;
        InterfaceC22235AiE interfaceC22235AiEA04 = C8BY.A04(this.A0O);
        if (interfaceC22235AiEA04 != null) {
            interfaceC22235AiEA04.setCamera(this);
        }
        this.A0S = new A9U(this);
        this.A0V = fbUserSession;
        this.A0E = (C0Js) C272118f.A01(65750);
        this.A0J = new C271918d(this.A05, 67630);
    }

    public static void A00(final AAU aau) {
        InterfaceC22263Aij interfaceC22263Aij = aau.A08;
        if (interfaceC22263Aij == null || aau.A07 == null) {
            return;
        }
        if (interfaceC22263Aij.BaF()) {
            aau.A08.DDK();
        }
        aau.A08.DCZ(aau.A07, new A9L() { // from class: X.9Bx
            @Override // p000X.InterfaceC22158Agm
            public void onError(Throwable th) {
                AAU aau2 = this.A00;
                aau2.A07(th);
                C193669By c193669By = new C193669By(aau2, false);
                InterfaceC22263Aij interfaceC22263Aij2 = aau2.A08;
                if (interfaceC22263Aij2 != null) {
                    interfaceC22263Aij2.AGH(c193669By, null, false);
                }
            }

            @Override // p000X.InterfaceC22158Agm
            public void onSuccess() {
                this.A00.A0F.Btj();
            }
        }, false);
    }

    public static void A01(AAU aau) {
        C208129uN c208129uN;
        ScaledTextureView scaledTextureView;
        InterfaceC22263Aij interfaceC22263Aij;
        InterfaceC22263Aij interfaceC22263Aij2 = aau.A08;
        if (interfaceC22263Aij2 == null || !interfaceC22263Aij2.isOpen()) {
            return;
        }
        try {
            interfaceC22263Aij = aau.A08;
        } catch (C51784P2p e) {
            aau.A07(e);
            c208129uN = null;
        }
        if (interfaceC22263Aij == null) {
            throw new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, "FbCameraDevice is null");
        }
        C8CW c8cw = aau.A0H;
        int i = aau.A02;
        InterfaceC22253AiZ interfaceC22253AiZAdV = interfaceC22263Aij.AdV();
        C174378Ce c174378CeA02 = C8CW.A02(c8cw, interfaceC22253AiZAdV != null ? interfaceC22253AiZAdV.B78() : null, i);
        aau.A0B = c174378CeA02;
        aau.A01 = c174378CeA02.A01;
        aau.A00 = c174378CeA02.A00;
        C18N.A14(aau.A0M).execute(new APG(aau));
        int i2 = aau.A02;
        InterfaceC22263Aij interfaceC22263Aij3 = aau.A08;
        C24750yX.A0G(interfaceC22263Aij3, 1);
        InterfaceC22253AiZ interfaceC22253AiZAdV2 = interfaceC22263Aij3.AdV();
        C174378Ce c174378CeA022 = C8CW.A02(c8cw, interfaceC22253AiZAdV2 != null ? interfaceC22253AiZAdV2.B5a() : null, i2);
        int i3 = aau.A02;
        InterfaceC22263Aij interfaceC22263Aij4 = aau.A08;
        C24750yX.A0G(interfaceC22263Aij4, 1);
        InterfaceC22253AiZ interfaceC22253AiZAdV3 = interfaceC22263Aij4.AdV();
        C174378Ce c174378CeA023 = C8CW.A02(c8cw, interfaceC22253AiZAdV3 != null ? interfaceC22253AiZAdV3.BNY() : null, i3);
        c208129uN = new C208129uN(null, c174378CeA022.A01, c174378CeA022.A00, c174378CeA023.A01, c174378CeA023.A00, aau.A06.getDefaultDisplay().getRotation());
        aau.A0A = c208129uN;
        if (c208129uN != null) {
            C201209gf c201209gf = aau.A0I;
            if (c201209gf != null && (scaledTextureView = c201209gf.A07) != null) {
                SurfaceTexture surfaceTexture = scaledTextureView.getSurfaceTexture();
                AnonymousClass066.A00(surfaceTexture);
                C174378Ce c174378Ce = aau.A0B;
                c208129uN.A08 = new C207269sa(surfaceTexture, c174378Ce.A01, c174378Ce.A00);
            }
            aau.A08.Cx7(aau.A0A);
        }
    }

    public static void A02(AAU aau) {
        InterfaceC22253AiZ interfaceC22253AiZAdV;
        InterfaceC22263Aij interfaceC22263Aij = aau.A08;
        C9CD c9cd = aau.A0P;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen() || c9cd == null || (interfaceC22253AiZAdV = interfaceC22263Aij.AdV()) == null) {
            return;
        }
        aau.A02 = interfaceC22263Aij.Ajs();
        int iBD3 = interfaceC22253AiZAdV.BD3();
        aau.A04 = iBD3;
        c9cd.A00 = aau.A02 * 90;
        c9cd.A01 = iBD3;
    }

    public static void A03(AAU aau) {
        InterfaceC22263Aij interfaceC22263Aij = aau.A08;
        if (interfaceC22263Aij == null || aau.A0P == null) {
            return;
        }
        InterfaceC21928Acm interfaceC21928Acm = aau.A0Q;
        if (interfaceC21928Acm != null) {
            interfaceC22263Aij.Coj(interfaceC21928Acm);
            aau.A0Q = null;
        }
        if (aau.A03 >= 2) {
            A9V a9v = new A9V(aau);
            aau.A0Q = a9v;
            aau.A08.A61(a9v);
        }
    }

    public int A04() {
        int i = this.A02;
        return (i == 1 || i == 3) ? this.A00 : this.A01;
    }

    public int A05() {
        int i = this.A02;
        return (i == 1 || i == 3) ? this.A01 : this.A00;
    }

    public InterfaceC22263Aij A06() {
        return C8FK.A00(this.A05, this.A09, this.A0C, this.A0U, null, C0RG.A0C);
    }

    public void A07(Throwable th) {
        if (!(th instanceof CameraStateException) || ((AbstractC52316PkX) th).mErrorCode != 10008) {
            this.A0F.BtU();
            return;
        }
        InterfaceC22263Aij interfaceC22263AijA06 = A06();
        this.A08 = interfaceC22263AijA06;
        interfaceC22263AijA06.CfF(new A9A(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void AEn() {
        int rotation = this.A06.getDefaultDisplay().getRotation();
        if (this.A02 != rotation) {
            DIz(rotation);
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public Integer Adc() {
        return this.A09.ordinal() != 0 ? C0RG.A0C : C0RG.A01;
    }

    @Override // p000X.InterfaceC22250AiV
    public InterfaceC22260Aig Al9() {
        return null;
    }

    @Override // p000X.InterfaceC22250AiV
    public Object BKT(View view) {
        return null;
    }

    @Override // p000X.InterfaceC22250AiV
    public /* synthetic */ boolean Bch() {
        return false;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void CwQ(AudioGraphClientProvider audioGraphClientProvider) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void Cye(ScaledTextureView scaledTextureView) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void D3U(C201209gf c201209gf) {
        if (c201209gf != null) {
            AnonymousClass066.A01(c201209gf.A07, "BasicCameraViewCoordinator requires using a TextureView for preview");
        }
        if (this.A0I != c201209gf) {
            this.A0I = c201209gf;
            if (c201209gf != null) {
                A01(this);
            }
            C18N.A14(this.A0M).execute(new APG(this));
        }
        InterfaceC22263Aij interfaceC22263Aij = this.A08;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen() || this.A0I == null) {
            return;
        }
        A00(this);
    }

    @Override // p000X.InterfaceC22250AiV
    public ListenableFuture DEN(C4LW c4lw) {
        EnumC174368Cd enumC174368Cd = this.A09;
        EnumC174368Cd enumC174368Cd2 = EnumC174368Cd.FRONT;
        if (enumC174368Cd == enumC174368Cd2) {
            enumC174368Cd2 = EnumC174368Cd.BACK;
        }
        this.A09 = enumC174368Cd2;
        InterfaceC22263Aij interfaceC22263Aij = this.A08;
        return interfaceC22263Aij != null ? interfaceC22263Aij.AGH(new C193669By(this, true), null, true) : AbstractC165617oR.A0h(new CameraStateException(10004, "Camera device is null"));
    }

    @Override // p000X.InterfaceC22250AiV
    public void DHn(int i) {
        int i2 = this.A03;
        if (i != i2) {
            this.A03 = i;
            if (i2 < 2) {
                if (i < 2) {
                    return;
                }
            } else if (i >= 2) {
                return;
            }
            A03(this);
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public void DIz(int i) {
        this.A02 = i;
        InterfaceC22263Aij interfaceC22263Aij = this.A08;
        if (interfaceC22263Aij != null) {
            interfaceC22263Aij.D4D(new A9E(this, 3), i);
        }
        A02(this);
    }

    @Override // p000X.InterfaceC22250AiV
    public void destroy() {
        InterfaceC22235AiE interfaceC22235AiEA04 = C8BY.A04(this.A0O);
        if (interfaceC22235AiEA04 != null) {
            interfaceC22235AiEA04.setCamera(null);
        }
        D3U(null);
        InterfaceC22263Aij interfaceC22263Aij = this.A08;
        if (interfaceC22263Aij != null) {
            interfaceC22263Aij.destroy();
            this.A08 = null;
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public void start() {
        InterfaceC22263Aij interfaceC22263Aij = this.A08;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen()) {
            if (C8BY.A04(this.A0O) == null) {
                C18960nH.A02(AAU.class, "Null MediaCaptureSink when trying to start camera.");
                return;
            }
            if (this.A08 == null) {
                InterfaceC22263Aij interfaceC22263AijA06 = A06();
                this.A08 = interfaceC22263AijA06;
                if (interfaceC22263AijA06.isOpen()) {
                    this.A08.AGH(new C193669By(this, true), null, false);
                    return;
                }
            }
            this.A08.CfF(new A9A(this));
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public void stop() {
        InterfaceC22263Aij interfaceC22263Aij = this.A08;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen()) {
            return;
        }
        C193669By c193669By = new C193669By(this, false);
        InterfaceC22263Aij interfaceC22263Aij2 = this.A08;
        if (interfaceC22263Aij2 != null) {
            interfaceC22263Aij2.AGH(c193669By, null, false);
        }
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public /* synthetic */ void suggestTargetFps(FbUserSession fbUserSession, int i) {
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public /* synthetic */ int suggestVideoCaptureSettings(int i, int i2, int i3) {
        return 0;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestVideoResolution(int i, int i2) {
        C177158Rg c177158Rg = this.A0N;
        if (c177158Rg.A02() == i && c177158Rg.A01() == i2) {
            return;
        }
        c177158Rg.A05(i);
        c177158Rg.A04(i2);
        C18N.A14(this.A0M).execute(new Runnable() { // from class: X.APF
            public static final String __redex_internal_original_name = "BasicCameraViewCoordinatorBase$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                AAU aau = this.A00;
                InterfaceC22263Aij interfaceC22263Aij = aau.A08;
                if (interfaceC22263Aij != null) {
                    interfaceC22263Aij.AGH(new C193669By(aau, true), null, false);
                } else {
                    AbstractC165617oR.A0h(new CameraStateException(10004, "Camera device is null"));
                }
            }
        });
    }
}
