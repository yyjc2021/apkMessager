package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.SurfaceTexture;
import android.provider.Settings;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.state.gen.State;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.facebook.wearable.common.comms.hera.host.camera.HeraMessengerLiteCameraCoordinator;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.webrtc.legacy.SurfaceTextureHelper;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R4I implements InterfaceC22250AiV, RtcCameraViewCoordinator, InterfaceC21937Acw {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public ContentObserver A06;
    public FbUserSession A07;
    public InterfaceC56148Rwn A08;
    public QHC A09;
    public R7L A0A;
    public InterfaceC22092Afa A0B;
    public QRk A0C;
    public QPU A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C273418w A0I;
    public C8BY A0J;
    public InterfaceC22235AiE A0K;
    public Integer A0L;
    public Object A0M;
    public AtomicBoolean A0N;
    public SurfaceTextureHelper A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.R4I) */
    /* JADX WARN: Multi-variable type inference failed */
    public static final synchronized R7L A00(R4I r4i) {
        R7L r7lA01;
        C54487R7u c54487R7u;
        C54487R7u c54487R7u2;
        synchronized (r4i) {
            r7lA01 = r4i.A0A;
            if (r7lA01 == null) {
                C54353R2a c54353R2a = new C54353R2a(r4i);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36313587712466350L)) {
                    Object obj = r4i.A0G.get();
                    C24750yX.A0C(obj);
                    C177158Rg c177158Rg = (C177158Rg) obj;
                    C24750yX.A0G(c177158Rg, 1);
                    C54485R7s c54485R7s = new C54485R7s();
                    c54485R7s.A00 = c177158Rg;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c54487R7u2 = c54485R7s;
                } else if (mobileConfigUnsafeContext.Ac4(36313587712007592L)) {
                    Object obj2 = r4i.A0G.get();
                    C24750yX.A0C(obj2);
                    c54487R7u2 = new C54487R7u((C177158Rg) obj2);
                } else {
                    c54487R7u = null;
                    C53879Qhq c53879Qhq = C53879Qhq.A00;
                    FbUserSession fbUserSession = r4i.A07;
                    r7lA01 = c53879Qhq.A01(r4i.A05, fbUserSession, r4i.A09, c54353R2a, c54487R7u, InterfaceC56097Rvm.A00);
                    r4i.A0A = r7lA01;
                }
                c54487R7u = c54487R7u2;
                C53879Qhq c53879Qhq2 = C53879Qhq.A00;
                FbUserSession fbUserSession2 = r4i.A07;
                r7lA01 = c53879Qhq2.A01(r4i.A05, fbUserSession2, r4i.A09, c54353R2a, c54487R7u, InterfaceC56097Rvm.A00);
                r4i.A0A = r7lA01;
            }
            C24750yX.A0F(r7lA01);
        }
        return r7lA01;
    }

    public static final void A01(R4I r4i) {
        AtomicBoolean atomicBoolean = r4i.A0N;
        QRk qRk = r4i.A0C;
        qRk.A03("countDisableEncoding");
        if (!atomicBoolean.getAndSet(false) || r4i.A0O == null) {
            return;
        }
        qRk.A03("countStopListening");
        SurfaceTextureHelper surfaceTextureHelper = r4i.A0O;
        C24750yX.A0F(surfaceTextureHelper);
        surfaceTextureHelper.stopListening();
        InterfaceC56146Rwl interfaceC56146Rwl = (InterfaceC56146Rwl) R7L.A01(A00(r4i), InterfaceC56146Rwl.A01);
        SurfaceTextureHelper surfaceTextureHelper2 = r4i.A0O;
        C24750yX.A0F(surfaceTextureHelper2);
        interfaceC56146Rwl.CpJ(surfaceTextureHelper2.surfaceTexture);
    }

    public static final void A02(R4I r4i) {
        String str;
        if (AbstractC50864Ofz.A05(r4i.A05) == 0) {
            C02M.A05("LiteCameraViewCoordinator.stop", -672517042);
            ContentResolver contentResolver = r4i.A05.getContentResolver();
            ContentObserver c51332Oqw = r4i.A06;
            if (c51332Oqw == null) {
                c51332Oqw = new C51332Oqw(r4i, 0);
                r4i.A06 = c51332Oqw;
            }
            contentResolver.unregisterContentObserver(c51332Oqw);
            QRk qRk = r4i.A0C;
            if (!qRk.A00) {
                InterfaceC55689Rmq interfaceC55689RmqAfK = A00(r4i).A00.AfK(InterfaceC56158Rwx.A00);
                C24750yX.A0C(interfaceC55689RmqAfK);
                InterfaceC56158Rwx interfaceC56158Rwx = (InterfaceC56158Rwx) interfaceC55689RmqAfK;
                HashMap mapA0w = AnonymousClass001.A0w();
                AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC29061Hl.A04(r4i.A05, r4i.A07, 68177)).A01();
                InterfaceC881448s interfaceC881448s = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                State state = (State) abstractC186988qxA01.A05(interfaceC881448s);
                if (state == null || (str = state.localCallId) == null) {
                    str = "";
                }
                mapA0w.put("localCallId", str);
                qRk.A04(mapA0w);
                interfaceC56158Rwx.BfJ("product_integration_log", "LiteCameraViewCoordinator", mapA0w, AbstractC165607oQ.A06(r4i));
                qRk.A00 = true;
            }
            A00(r4i).pause();
            C272118f.A01(66143);
            if (A09(r4i)) {
                HeraMessengerLiteCameraCoordinator.INSTANCE.onLiteCameraStopped(r4i.A07);
            }
            ((InterfaceC22260Aig) r4i.A0E.get()).onStop();
            A01(r4i);
            C02M.A00(-1267799963);
        }
    }

    public static final void A03(R4I r4i) {
        r4i.A0L = Integer.valueOf(((AbstractC51679OxY) R7L.A00(A00(r4i))).A00);
        C175338Gh c175338Gh = (C175338Gh) AbstractC29061Hl.A04(r4i.A05, r4i.A07, 66073);
        Integer num = r4i.A0L;
        c175338Gh.A00((num == null || num.intValue() != 1) ? EnumC174368Cd.BACK : EnumC174368Cd.FRONT);
    }

    public static final void A04(R4I r4i) {
        InterfaceC56033Ruf interfaceC56033Ruf = ((C51678OxX) ((L6K) R7L.A02(A00(r4i), L6K.A00))).A0i;
        C24750yX.A0C(interfaceC56033Ruf);
        if (!interfaceC56033Ruf.isConnected() || interfaceC56033Ruf.BDS().A05(AbstractC53883Qhv.A0r) == null) {
            return;
        }
        interfaceC56033Ruf.BD3();
        A05(r4i);
    }

    public static final void A05(R4I r4i) {
        int i;
        int i2;
        if (r4i.A0O != null) {
            int i3 = r4i.A04;
            int i4 = r4i.A03;
            QPU qpu = r4i.A0D;
            QHC qhc = r4i.A09;
            if (i3 > i4) {
                i = qhc.A00;
                i2 = qhc.A01;
            } else {
                i = qhc.A01;
                i2 = qhc.A00;
            }
            qpu.A02(i, i2);
        }
    }

    public static final void A06(R4I r4i) {
        SurfaceTextureHelper surfaceTextureHelper = r4i.A0O;
        if (surfaceTextureHelper != null) {
            SurfaceTexture surfaceTexture = surfaceTextureHelper.surfaceTexture;
            C24750yX.A0C(surfaceTexture);
            C53777Qau c53777Qau = (C53777Qau) ((C51666OxJ) ((InterfaceC56146Rwl) R7L.A01(A00(r4i), InterfaceC56146Rwl.A01))).A04.get(surfaceTexture);
            if (c53777Qau != null) {
                c53777Qau.A0D = true;
            }
            A05(r4i);
        }
    }

    public static final void A07(R4I r4i) {
        ((InterfaceC56152Rwr) R7L.A02(A00(r4i), InterfaceC56152Rwr.A00)).CyR(AbstractC165627oS.A1V(Settings.System.getInt(r4i.A05.getContentResolver(), "accelerometer_rotation", 0)));
    }

    public static final void A08(R4I r4i, String str) {
        ((C0NX) r4i.A0H.get()).ACl(str, 817901002).report();
    }

    public static final boolean A09(R4I r4i) {
        C51176Olb c51176OlbA00;
        C95764e4 c95764e4 = (C95764e4) C273418w.A0D(r4i.A0I);
        if (c95764e4 == null || c95764e4.A00() == null) {
            return false;
        }
        C95764e4 c95764e42 = (C95764e4) C273418w.A0D(r4i.A0I);
        return c95764e42 == null || (c51176OlbA00 = c95764e42.A00()) == null || c51176OlbA00.A06();
    }

    @Override // p000X.InterfaceC22250AiV
    public void AEn() {
    }

    @Override // p000X.InterfaceC22250AiV
    public Integer Adc() {
        Integer numA0m = this.A0L;
        if (numA0m == null) {
            this.A0G.get();
            numA0m = AbstractC36436HSr.A0m();
            this.A0L = numA0m;
        }
        return numA0m.intValue() == 1 ? C0RG.A01 : C0RG.A0C;
    }

    @Override // p000X.InterfaceC22250AiV
    public InterfaceC22260Aig Al9() {
        return (InterfaceC22260Aig) this.A0E.get();
    }

    @Override // p000X.InterfaceC22250AiV
    public Object BKT(View view) {
        InterfaceC56148Rwn interfaceC56148Rwn = this.A08;
        if (interfaceC56148Rwn == null) {
            return null;
        }
        QRD qrd = ((P2N) interfaceC56148Rwn).A04;
        if (qrd != null) {
            return qrd.A04;
        }
        C24750yX.A0O("arEngineHelper");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22250AiV
    public boolean Bch() {
        C51176Olb c51176OlbA00;
        IHeraCallManager callManager;
        C272118f.A01(66143);
        if (A09(this)) {
            C95764e4 c95764e4 = (C95764e4) C273418w.A0D(this.A0I);
            if (c95764e4 == null || (c51176OlbA00 = c95764e4.A00()) == null || !c51176OlbA00.A06()) {
                WarpLog.Companion.m486w("LiteCameraViewCoordinator457", "WARP Plugin not initialized", (Throwable) null);
            } else {
                IHeraHost iHeraHostA02 = c51176OlbA00.A02();
                if (iHeraHostA02 != null && (callManager = iHeraHostA02.getCallManager()) != null && callManager.isWearableCameraActive()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC21937Acw
    public void CvW(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        boolean z;
        A06(this);
        if (this.A08 != null) {
            synchronized (this.A0M) {
                z = this.A0P;
            }
            if (z && interfaceC55821RqH != null) {
                InterfaceC56148Rwn interfaceC56148Rwn = this.A08;
                C24750yX.A0F(interfaceC56148Rwn);
                interfaceC56148Rwn.CPI(interfaceC55820RqG, interfaceC55821RqH);
                return;
            }
        }
        A08(this, "failed to renderer event");
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void CwQ(AudioGraphClientProvider audioGraphClientProvider) {
        ((InterfaceC22260Aig) this.A0E.get()).CwQ(audioGraphClientProvider);
    }

    @Override // p000X.InterfaceC22250AiV
    public void Cye(ScaledTextureView scaledTextureView) {
        A08(this, "LiteCameraViewCoordinator.setEffectOverlayView called");
    }

    @Override // p000X.InterfaceC22250AiV
    public void D3U(C201209gf c201209gf) {
        C18N.A14(this.A0F).execute(new RQU(this, c201209gf));
    }

    @Override // p000X.InterfaceC22250AiV
    public ListenableFuture DEN(C4LW c4lw) {
        A00(this).A06();
        return new C1FJ("Camera swapped");
    }

    @Override // p000X.InterfaceC22250AiV
    public void DHn(int i) {
        QRk qRk = this.A0C;
        qRk.A03("countUpdateConnectedParticipantCount");
        qRk.A01(i);
        int i2 = this.A02;
        this.A02 = i;
        if (i2 < 2) {
            if (i < 2) {
                return;
            }
        } else if (i >= 2) {
            return;
        }
        this.A0C.A03("countOnParticipantTransition");
        this.A0C.A03("countUpdateEncodingVideoStatus");
        ((ExecutorService) this.A0F.get()).submit(new RMI(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void DIz(int i) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void destroy() {
        C18N.A14(this.A0F).execute(new RMD(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void start() {
        C18N.A14(this.A0F).execute(new RMF(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void stop() {
        if (C18N.A1X(C1CO.A08(), 2342156596925570470L)) {
            A02(this);
        } else {
            C18N.A14(this.A0F).execute(new RMH(this));
        }
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestTargetFps(FbUserSession fbUserSession, int i) {
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public int suggestVideoCaptureSettings(int i, int i2, int i3) {
        boolean z;
        Integer numA03;
        if (C18N.A1X(C1CO.A08(), 36313587711942055L)) {
            Integer numValueOf = Integer.valueOf(i3);
            C177158Rg c177158Rg = (C177158Rg) this.A0G.get();
            if (c177158Rg.A02() == i && c177158Rg.A01() == i2) {
                z = false;
            } else {
                c177158Rg.A05(i);
                c177158Rg.A04(i2);
                int iMax = Math.max(i, i2);
                this.A0D.A01(iMax);
                QHC qhc = this.A09;
                qhc.A00 = iMax;
                qhc.A01 = Math.min(i, i2);
                z = true;
            }
            if (i3 > 0 && ((numA03 = c177158Rg.A03()) == null || numA03.intValue() != i3)) {
                c177158Rg.A06(numValueOf);
            } else if (z) {
            }
            C51678OxX c51678OxX = (C51678OxX) ((L6K) R7L.A02(A00(this), L6K.A00));
            if (c51678OxX.A0S) {
                C51678OxX.A04(c51678OxX);
                C51678OxX.A03(c51678OxX);
            }
        }
        return 1;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestVideoResolution(int i, int i2) {
        int iMax = Math.max(i, i2);
        this.A0D.A01(iMax);
        QHC qhc = this.A09;
        qhc.A00 = iMax;
        qhc.A01 = Math.min(i, i2);
    }
}
