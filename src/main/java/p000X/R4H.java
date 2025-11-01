package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.state.gen.State;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.facebook.wearable.common.comms.hera.host.camera.HeraMessengerLiteCameraCoordinator;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes10.dex */
public final class R4H implements InterfaceC22250AiV {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public InterfaceC56148Rwn A03;
    public InterfaceC22092Afa A04;
    public QRk A05;
    public C52834PuD A06;
    public RD8 A07;
    public C52831PuA A08;
    public QJX A09;
    public QPU A0A;
    public InterfaceC22260Aig A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C8BY A0F;
    public InterfaceC22235AiE A0G;
    public AtomicBoolean A0H;
    public AtomicBoolean A0I;
    public SurfaceTextureHelper A0J;
    public boolean A0K;

    public static final void A00(R4H r4h) {
        if (r4h.A08.A01()) {
            return;
        }
        A02(r4h);
        InterfaceC22235AiE interfaceC22235AiE = r4h.A0G;
        if (interfaceC22235AiE != null) {
            interfaceC22235AiE.setCamera(null);
        }
        C52834PuD c52834PuD = r4h.A06;
        FbUserSession fbUserSession = r4h.A02;
        C24750yX.A0G(fbUserSession, 0);
        synchronized (c52834PuD.A08) {
            c52834PuD.A00().destroy();
            QYh qYh = c52834PuD.A06;
            C272118f.A01(66143);
            if (QYh.A00(qYh)) {
                HeraMessengerLiteCameraCoordinator.INSTANCE.onLiteCameraDestroyed(fbUserSession);
            }
        }
    }

    public static final void A01(R4H r4h) {
        SurfaceTextureHelper surfaceTextureHelper;
        AtomicBoolean atomicBoolean = r4h.A0H;
        QRk qRk = r4h.A05;
        qRk.A03("countDisableEncoding");
        if (!atomicBoolean.getAndSet(false) || (surfaceTextureHelper = r4h.A0J) == null) {
            return;
        }
        qRk.A03("countStopListening");
        if (C18N.A1X(C1CO.A08(), 36313587712138666L)) {
            ECH.A18(r4h.A0C).submit(new RM8(surfaceTextureHelper));
        } else {
            surfaceTextureHelper.stopListening();
        }
        ((InterfaceC56146Rwl) R7L.A03(r4h.A06, InterfaceC56146Rwl.A01)).CpJ(surfaceTextureHelper.surfaceTexture);
    }

    public static final void A02(R4H r4h) {
        String str;
        if ((!C18N.A1X(C1CO.A08(), 36313587712269740L) || !r4h.A0I.get()) && !r4h.A08.A01()) {
            QKn qKn = (QKn) C273418w.A0D(r4h.A0D);
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            qKn.A06 = num;
            C02M.A05("LiteCameraViewCoordinator.stop", 337252628);
            QJX qjx = r4h.A09;
            ContentResolver contentResolver = qjx.A00.getContentResolver();
            ContentObserver c51332Oqw = qjx.A01;
            if (c51332Oqw == null) {
                c51332Oqw = new C51332Oqw(qjx, 1);
                qjx.A01 = c51332Oqw;
            }
            contentResolver.unregisterContentObserver(c51332Oqw);
            QRk qRk = r4h.A05;
            if (!qRk.A00) {
                C52834PuD c52834PuD = r4h.A06;
                FbUserSession fbUserSession = r4h.A02;
                Q6E q6e = InterfaceC56158Rwx.A00;
                C24750yX.A0D(q6e);
                InterfaceC55689Rmq interfaceC55689RmqAfK = c52834PuD.A00().A00.AfK(q6e);
                C24750yX.A0C(interfaceC55689RmqAfK);
                InterfaceC56158Rwx interfaceC56158Rwx = (InterfaceC56158Rwx) interfaceC55689RmqAfK;
                HashMap mapA0w = AnonymousClass001.A0w();
                C52831PuA c52831PuA = r4h.A08;
                C24750yX.A0G(fbUserSession, 0);
                Context context = c52831PuA.A00;
                C24750yX.A0B(context);
                AbstractC186988qx abstractC186988qxA01 = ((C40561pr) C1C7.A02(context, fbUserSession, 68177)).A01();
                InterfaceC881448s interfaceC881448s = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                State state = (State) abstractC186988qxA01.A05(interfaceC881448s);
                if (state == null || (str = state.localCallId) == null) {
                    str = "";
                }
                mapA0w.put("localCallId", str);
                qRk.A04(mapA0w);
                interfaceC56158Rwx.BfJ("product_integration_log", "LiteCameraViewCoordinator", mapA0w, AbstractC165607oQ.A06(r4h));
                qRk.A00 = true;
            }
            A01(r4h);
            r4h.A0B.onStop();
            C52834PuD c52834PuD2 = r4h.A06;
            synchronized (c52834PuD2.A08) {
                c52834PuD2.A00().pause();
                c52834PuD2.A06.A02();
            }
            C02M.A00(-189545075);
            r4h.A0I.set(true);
        }
        QKn qKn2 = (QKn) C273418w.A0D(r4h.A0D);
        Integer num2 = C0RG.A0N;
        C24750yX.A0G(num2, 0);
        qKn2.A06 = num2;
    }

    public static final void A03(R4H r4h) {
        int i = ((AbstractC51679OxY) R7L.A00(r4h.A06.A00())).A00;
        ((QKn) C273418w.A0D(r4h.A0D)).A00 = i;
        C52831PuA c52831PuA = r4h.A08;
        FbUserSession fbUserSession = r4h.A02;
        C24750yX.A0G(fbUserSession, 0);
        Context context = c52831PuA.A00;
        C24750yX.A0B(context);
        ((C175338Gh) C1C7.A02(context, fbUserSession, 66073)).A00(i == 1 ? EnumC174368Cd.FRONT : EnumC174368Cd.BACK);
    }

    public static final void A04(R4H r4h) {
        int i;
        int i2;
        if (r4h.A0J != null) {
            QHC qhc = ((QKn) C273418w.A0D(r4h.A0D)).A07;
            int i3 = ((QKn) C273418w.A0D(r4h.A0D)).A04;
            int i4 = ((QKn) C273418w.A0D(r4h.A0D)).A03;
            QPU qpu = r4h.A0A;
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

    @Override // p000X.InterfaceC22250AiV
    public void AEn() {
    }

    @Override // p000X.InterfaceC22250AiV
    public Integer Adc() {
        return ((QKn) C273418w.A0D(this.A0D)).A00 == 1 ? C0RG.A01 : C0RG.A0C;
    }

    @Override // p000X.InterfaceC22250AiV
    public InterfaceC22260Aig Al9() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC22250AiV
    public Object BKT(View view) {
        InterfaceC56148Rwn interfaceC56148Rwn = this.A03;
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
        QYh qYh = this.A06.A06;
        C272118f.A01(66143);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(qYh.A03);
        return QYh.A01(qYh);
    }

    @Override // p000X.InterfaceC22250AiV
    public void Cye(ScaledTextureView scaledTextureView) {
        this.A08.A00("LiteCameraViewCoordinator.setEffectOverlayView called");
    }

    @Override // p000X.InterfaceC22250AiV
    public void D3U(C201209gf c201209gf) {
        C52834PuD c52834PuD = this.A06;
        FbUserSession fbUserSession = this.A02;
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36313587712073129L)) {
            c52834PuD.A01(c201209gf);
        } else {
            C273418w.A0E(c52834PuD.A07).execute(new RTH(fbUserSession, c52834PuD, c201209gf));
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public ListenableFuture DEN(C4LW c4lw) {
        this.A06.A00().A06();
        return new C1FJ("Camera swapped");
    }

    @Override // p000X.InterfaceC22250AiV
    public void DHn(int i) {
        QRk qRk = this.A05;
        qRk.A03("countUpdateConnectedParticipantCount");
        qRk.A01(i);
        int i2 = this.A00;
        this.A00 = i;
        if (i2 < 2) {
            if (i < 2) {
                return;
            }
        } else if (i >= 2) {
            return;
        }
        this.A05.A03("countOnParticipantTransition");
        this.A05.A03("countUpdateEncodingVideoStatus");
        ECH.A18(this.A0C).submit(new RMC(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void DIz(int i) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void destroy() {
        if (C18N.A1X(C1CO.A08(), 36313587712204203L)) {
            A00(this);
        } else {
            C273418w.A0E(this.A0C).execute(new RM7(this));
        }
    }

    @Override // p000X.InterfaceC22250AiV
    public void start() {
        C273418w.A0E(this.A0C).execute(new RMA(this));
    }

    @Override // p000X.InterfaceC22250AiV
    public void stop() {
        if (C18N.A1X(C1CO.A08(), 2342156596925570470L)) {
            A02(this);
        } else {
            C273418w.A0E(this.A0C).execute(new RMB(this));
        }
    }
}
