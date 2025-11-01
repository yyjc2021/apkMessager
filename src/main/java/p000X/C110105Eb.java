package p000X;

import android.content.Intent;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5Eb */
/* loaded from: classes4.dex */
public final class C110105Eb implements C4H4 {
    public final C273418w A02 = C273518x.A00(98443);
    public final C273418w A01 = C273318u.A00(16396);
    public final C273418w A00 = C273518x.A00(114689);
    public final AbstractC56277RzT A04 = new AbstractC56277RzT() { // from class: X.5Ec
        @Override // p000X.AbstractC56277RzT
        public void A04(long j) {
            C110105Eb c110105Eb = this.A00;
            AbstractC93754aD.A0I(c110105Eb.A01).postAtFrontOfQueue(c110105Eb.A03);
        }
    };
    public final Runnable A03 = new Runnable() { // from class: X.5Ed
        public static final String __redex_internal_original_name = "TTRCDialogListener$endOfFrameCallback$1";

        @Override // java.lang.Runnable
        public final void run() {
            C110185Ej c110185Ej = (C110185Ej) C272118f.A01(66253);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
            c110185Ej.A01 = ((C0Js) c110185Ej.A04.A00.get()).now();
            C110185Ej.A00(c110185Ej);
            MessageQueue messageQueueMyQueue = Looper.myQueue();
            MessageQueue.IdleHandler idleHandler = c110185Ej.A02;
            messageQueueMyQueue.removeIdleHandler(idleHandler);
            Looper.myQueue().addIdleHandler(idleHandler);
        }
    };

    @Override // p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
    }

    @Override // p000X.C4H4
    public void C0d(AbstractC48312Ay abstractC48312Ay) {
        C24750yX.A0G(abstractC48312Ay, 0);
        View view = abstractC48312Ay.mView;
        if (view == null) {
            ((UAL) C273418w.A0D(this.A00)).Chx(this.A04);
        } else {
            View rootView = view.getRootView();
            rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC190928yp(rootView, this, 1));
        }
    }

    @Override // p000X.C4H4
    public void CaY(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        this.A02.A00.get();
    }

    @Override // p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
    }
}
