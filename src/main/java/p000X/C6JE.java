package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.exoserviceclient.FbVpsController;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6JE */
/* loaded from: classes4.dex */
public final class C6JE {
    public final C273418w A00;
    public final Object A01 = new Object();
    public final C115585c8 A02;
    public final Set A03;
    public volatile Looper A04;

    public C6JE() {
        boolean zAcD;
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        this.A02 = c115585c8A00;
        this.A00 = C273518x.A00(49291);
        this.A03 = new HashSet();
        if (c115585c8A00.A21) {
            zAcD = c115585c8A00.A20;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c115585c8A00.A4q).AcD(C1DO.A09, 36312995029391655L);
            c115585c8A00.A20 = zAcD;
            c115585c8A00.A21 = true;
        }
        if (zAcD) {
            ((FbVpsController) this.A00.A00.get()).A01.set(new Object() { // from class: X.6JF
            });
        }
    }

    private final HandlerThread A00(int i) {
        C115585c8 c115585c8;
        final HandlerThread handlerThread;
        synchronized (this.A01) {
            c115585c8 = this.A02;
            if (!c115585c8.A4Q) {
                c115585c8.A09 = (int) ((MobileConfigUnsafeContext) c115585c8.A4q).AxU(C1DO.A09, 36594470006032630L);
                c115585c8.A4Q = true;
            }
            handlerThread = new HandlerThread("VideoPlayerServiceThread", i);
            AbstractC11190Tg.A00(handlerThread);
            this.A03.add(new Object(handlerThread) { // from class: X.6JI
                public final HandlerThread A00;

                {
                    this.A00 = handlerThread;
                }
            });
        }
        handlerThread.start();
        if (c115585c8.A04() > 0) {
            C158007b3 c158007b3 = C158007b3.A02;
            int threadId = handlerThread.getThreadId();
            Context context = ((FbVpsController) C273418w.A0D(this.A00)).A02;
            long jA04 = c115585c8.A04();
            if (jA04 > 0) {
                if (C158007b3.A00 == null) {
                    synchronized (c158007b3) {
                        if (C158007b3.A00 == null) {
                            HandlerThread handlerThreadA08 = C158007b3.A01;
                            if (handlerThreadA08 == null) {
                                handlerThreadA08 = AbstractC93744aC.A08("SmartPlayerBooster", 10);
                                handlerThreadA08.start();
                                C158007b3.A01 = handlerThreadA08;
                            }
                            Looper looper = handlerThreadA08.getLooper();
                            C158007b3.A00 = looper != null ? new Handler(looper) : null;
                        }
                    }
                }
                Handler handler = C158007b3.A00;
                if (handler != null) {
                    handler.post(new RU0(context, threadId, jA04));
                }
            }
        }
        return handlerThread;
    }

    public final Looper A01(FbUserSession fbUserSession, C115155bM c115155bM) {
        Looper looper;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c115155bM, 1);
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342951666656578L)) {
            Looper looper2 = A00((int) ((MobileConfigUnsafeContext) c115155bM.A00).AxI(36593104206955757L)).getLooper();
            C24750yX.A0C(looper2);
            return looper2;
        }
        Looper looper3 = this.A04;
        if (looper3 != null) {
            return looper3;
        }
        synchronized (this.A01) {
            looper = this.A04;
            if (looper == null) {
                looper = A00((int) ((MobileConfigUnsafeContext) c115155bM.A00).AxI(36593104206955757L)).getLooper();
                this.A04 = looper;
                if (looper == null) {
                    C24750yX.A0F(looper);
                }
            }
        }
        return looper;
    }
}
