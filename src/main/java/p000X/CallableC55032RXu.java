package p000X;

import android.graphics.Rect;
import android.hardware.Camera;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.RXu */
/* loaded from: classes10.dex */
public final class CallableC55032RXu implements Callable {

    /* renamed from: $t */
    public final int f3217$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public CallableC55032RXu(int i, Object obj, Object obj2, Object obj3) {
        this.f3217$t = i;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws InterruptedException {
        InterfaceC55937Rso interfaceC55937Rso;
        Camera.PictureCallback pictureCallback;
        switch (this.f3217$t) {
            case 0:
                return Boolean.valueOf(((AbstractC36549HYc) AbstractC29061Hl.A04(((QXU) this.A02).A00, ((QWQ) this.A01).A00, 114903)).A06((EffectItem) this.A00));
            case 1:
                final R8H r8h = (R8H) this.A00;
                final InterfaceC55914RsG interfaceC55914RsG = (InterfaceC55914RsG) this.A01;
                final C53719QZa c53719QZa = (C53719QZa) this.A02;
                AbstractC54007Qlg.A00(20, AbstractC50865Og0.A0D(AbstractC53883Qhv.A0i, r8h.BDS()), null);
                int iA05 = r8h.A08.A05(r8h.A00, r8h.A0Z);
                C51803P3i c51803P3iA00 = r8h.A0E.A00(r8h.A00);
                AbstractC53851QhI.A03(AbstractC53883Qhv.A0h, c51803P3iA00, Integer.valueOf(iA05));
                c51803P3iA00.A02();
                AbstractC53883Qhv abstractC53883QhvA02 = r8h.A0E.A02(r8h.A00);
                Rect rect = (Rect) AbstractC50863Ofy.A0l(AbstractC53883Qhv.A0q, abstractC53883QhvA02);
                int iA0D = AbstractC50865Og0.A0D(AbstractC53883Qhv.A0t, abstractC53883QhvA02);
                r8h.A0L.A05(new RN3(interfaceC55914RsG), r8h.A0K.A04);
                Camera.ShutterCallback shutterCallback = AbstractC50865Og0.A1b(C53719QZa.A04, c53719QZa) ? null : R8H.A0g;
                final C53731QZu c53731QZu = new C53731QZu((Rect) AbstractC50863Ofy.A0l(AbstractC53883Qhv.A0k, abstractC53883QhvA02), rect, iA05, r8h.A00);
                if (AbstractC50865Og0.A1b(C53719QZa.A06, c53719QZa)) {
                    pictureCallback = new Camera.PictureCallback() { // from class: X.QpZ
                        @Override // android.hardware.Camera.PictureCallback
                        public final void onPictureTaken(byte[] bArr, Camera camera) {
                            R8H r8h2 = r8h;
                            C53731QZu c53731QZu2 = c53731QZu;
                            C53719QZa c53719QZa2 = c53719QZa;
                            InterfaceC55914RsG interfaceC55914RsG2 = interfaceC55914RsG;
                            c53731QZu2.A01(C53732QZv.A0f, bArr);
                            InterfaceC56101Rvr interfaceC56101Rvr = r8h2.A0I;
                            C06D.A02(interfaceC56101Rvr);
                            r8h2.A0K(interfaceC56101Rvr, interfaceC55914RsG2, c53719QZa2, c53731QZu2, null);
                            QMY.A00(r8h2);
                        }
                    };
                } else {
                    QMY.A00(r8h);
                    pictureCallback = null;
                }
                C06D.A02(r8h.A0a);
                r8h.A0a.takePicture(shutterCallback, null, pictureCallback, new C54114Qpa(rect, r8h, interfaceC55914RsG, c53719QZa, c53731QZu, iA05, iA0D));
                QPK qpk = r8h.A0A.A00;
                ReentrantLock reentrantLock = qpk.A01;
                reentrantLock.lock();
                try {
                    qpk.A00 = 0;
                    reentrantLock.unlock();
                    C53958Qju.A01("Some how photo taking call is happening on the UI Thread!!");
                    try {
                        QMY qmy = r8h.A0C;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        Object obj = qmy.A00.get();
                        C06D.A02(obj);
                        ((CountDownLatch) obj).await(10000L, timeUnit);
                    } catch (InterruptedException e) {
                        Log.e("Camera1Device", "Interrupted while waiting on Camera.takePicture", e);
                    }
                    Object obj2 = r8h.A0C.A00.get();
                    C06D.A02(obj2);
                    if (((CountDownLatch) obj2).getCount() > 0) {
                        r8h.A0R.set(true);
                        throw new C55162Rba("Timed out waiting for photo result");
                    }
                    boolean zA1b = AbstractC50865Og0.A1b(C53719QZa.A07, c53719QZa);
                    C53958Qju.A01("Performing post photo capture on UI thread");
                    if (!r8h.isConnected()) {
                        return null;
                    }
                    if (zA1b) {
                        R8H.A0C(r8h);
                    }
                    r8h.A0C.A01(0);
                    return null;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            case 2:
                C54055QnF c54055QnF = ((C54471R7e) this.A00).A02;
                if (c54055QnF == null) {
                    throw new C55160RbY("Preview closed while capturing photo.");
                }
                InterfaceC55937Rso interfaceC55937Rso2 = c54055QnF.A0B;
                if (interfaceC55937Rso2 == null) {
                    throw new C55160RbY("Session closed while capturing photo.");
                }
                CaptureRequest captureRequestBuild = ((CaptureRequest.Builder) this.A01).build();
                C54481R7o c54481R7o = (C54481R7o) this.A02;
                interfaceC55937Rso2.AEL(captureRequestBuild, c54481R7o);
                return c54481R7o;
            case 3:
                C54471R7e c54471R7e = (C54471R7e) this.A00;
                C54055QnF c54055QnF2 = c54471R7e.A02;
                if (c54055QnF2 == null || !c54055QnF2.A0S || (interfaceC55937Rso = c54471R7e.A02.A0B) == null) {
                    return this.A01;
                }
                CaptureRequest.Builder builder = (CaptureRequest.Builder) this.A02;
                CaptureRequest.Key key = CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER;
                Integer numA10 = AbstractC93734aB.A10();
                builder.set(key, numA10);
                CaptureRequest captureRequestBuild2 = builder.build();
                C54482R7p c54482R7p = (C54482R7p) this.A01;
                interfaceC55937Rso.AEL(captureRequestBuild2, c54482R7p);
                AbstractC50863Ofy.A1F(builder, key, 1);
                interfaceC55937Rso.AEL(builder.build(), c54482R7p);
                builder.set(key, numA10);
                interfaceC55937Rso.D46(builder.build(), c54482R7p);
                return c54482R7p;
            case 4:
                C52888PvA c52888PvA = (C52888PvA) this.A00;
                c52888PvA.A04.A00("Cannot schedule reset focus task, not prepared");
                QFT qft = c52888PvA.A03;
                C06D.A02(qft);
                if (qft.A00.isConnected() && !c52888PvA.A0E && c52888PvA.A0D) {
                    c52888PvA.A0C = false;
                    c52888PvA.A00();
                    c52888PvA.A04(C0RG.A01, null);
                    C54482R7p c54482R7p2 = (C54482R7p) this.A01;
                    c54482R7p2.A08 = null;
                    c54482R7p2.A06 = null;
                    try {
                        c52888PvA.A01((CaptureRequest.Builder) this.A02, c54482R7p2);
                    } catch (Exception unused) {
                    }
                }
                return null;
            default:
                C52888PvA c52888PvA2 = (C52888PvA) this.A00;
                c52888PvA2.A04.A00("Cannot schedule reset focus task, not prepared");
                QFT qft2 = c52888PvA2.A03;
                C06D.A02(qft2);
                if (!qft2.A00.isConnected() || c52888PvA2.A0E) {
                    return null;
                }
                ((C54482R7p) this.A01).A06 = new C53389QFa(this);
                return null;
        }
    }
}
