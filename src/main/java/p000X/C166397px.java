package p000X;

import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.xapp.messaging.threadpre.events.events.common.qplevent.UiIdle;

/* renamed from: X.7px */
/* loaded from: classes5.dex */
public final class C166397px {
    public Runnable A00;
    public boolean A01;
    public final C273418w A05 = C273518x.A00(65725);
    public final C273418w A04 = C273518x.A00(147528);
    public final C273418w A03 = C273518x.A00(16424);
    public final MessageQueue.IdleHandler A02 = new MessageQueue.IdleHandler() { // from class: X.7py
        public C166407py() {
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x002b  */
        @Override // android.os.MessageQueue.IdleHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean queueIdle() {
            boolean z;
            final C166397px c166397px = this.A00;
            C0M4 c0m4 = c166397px.A04.A00;
            if (((InterfaceC88614Az) c0m4.get()).BYM() && ((InterfaceC88614Az) c0m4.get()).BVQ()) {
                z = true;
                if (((InterfaceC88614Az) c0m4.get()).BcA()) {
                }
            } else {
                z = false;
            }
            if (!z || ((C1GO) c166397px.A05.A00.get()).A0E() == TriState.UNSET) {
                return true;
            }
            c166397px.A00 = new Runnable() { // from class: X.7zr
                public static final String __redex_internal_original_name = "CancelIncompleteMarkersIdleScheduler$CancelIncompleteMarkersIdleHandler$queueIdle$1";

                @Override // java.lang.Runnable
                public final void run() {
                    c166397px.A00 = null;
                    C25W.A01(null, new UiIdle(0));
                }
            };
            C1CI c1ci = (C1CI) c166397px.A03.A00.get();
            Runnable runnable = c166397px.A00;
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            c1ci.A08(runnable, ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36598885212033755L, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
            c166397px.A01 = false;
            return false;
        }
    };
    public final Runnable A06 = new Runnable() { // from class: X.7pz
        public static final String __redex_internal_original_name = "CancelIncompleteMarkersIdleScheduler$ScheduleRunnable";

        public RunnableC166417pz() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C166397px c166397px = this.A00;
            C0M4 c0m4 = c166397px.A03.A00;
            ((C1CI) c0m4.get()).A01();
            if (c166397px.A00 != null) {
                ((C1CI) c0m4.get()).A05(c166397px.A00);
            }
            Looper.myQueue().addIdleHandler(c166397px.A02);
            c166397px.A01 = true;
        }
    };

    public final void A00() {
        if (this.A01) {
            return;
        }
        ((C1CI) this.A03.A00.get()).A06(this.A06);
    }
}
