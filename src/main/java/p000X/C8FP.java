package p000X;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import java.util.Timer;

/* renamed from: X.8FP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8FP {
    public static final LinearLayout.LayoutParams A05 = new LinearLayout.LayoutParams(-1, -1);
    public View A00;
    public Timer A01;
    public boolean A02;
    public final Handler A03 = new Handler(Looper.getMainLooper());
    public final InterfaceC56158Rwx A04;

    public C8FP(InterfaceC56158Rwx interfaceC56158Rwx) {
        this.A04 = interfaceC56158Rwx;
    }

    public static void A00(InterfaceC22085AfS interfaceC22085AfS, C8FP c8fp, int i) {
        View view = c8fp.A00;
        if (view == null || c8fp.A02) {
            return;
        }
        if (view.getContext() instanceof Activity) {
            c8fp.A02 = true;
            view.setVisibility(0);
            Window window = ((Activity) c8fp.A00.getContext()).getWindow();
            C06D.A02(window);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = 1.0f;
            window.setAttributes(attributes);
            try {
                window.addContentView(c8fp.A00, A05);
            } catch (IllegalStateException e) {
                interfaceC22085AfS.CV5(e);
            }
        } else {
            c8fp.A04.BfI(new C51784P2p("View provided for front flash doesn't have an Activity context.", AnonymousClass001.A0L("Front flash view doesn't have an Activity context.")), "camera_error", "FrontFlashController", "low", "startFlashImpl", null, AbstractC165607oQ.A06(c8fp));
        }
        c8fp.A03.postDelayed(new ARF(interfaceC22085AfS, c8fp), 100L);
        if (c8fp.A02) {
            Timer timer = new Timer();
            c8fp.A01 = timer;
            timer.schedule(new C21683AWh(c8fp), i);
        }
    }

    public static void A01(C8FP c8fp) {
        View view = c8fp.A00;
        if (view == null || !c8fp.A02) {
            return;
        }
        view.setVisibility(8);
        Window window = ((Activity) c8fp.A00.getContext()).getWindow();
        C06D.A02(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = -1.0f;
        window.setAttributes(attributes);
        ViewParent parent = c8fp.A00.getParent();
        C06D.A02(parent);
        ((ViewGroup) parent).removeView(c8fp.A00);
        c8fp.A00 = null;
        c8fp.A02 = false;
    }

    public void A02() {
        Timer timer = this.A01;
        if (timer != null) {
            timer.cancel();
            this.A01 = null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            A01(this);
        } else {
            this.A03.post(new AP5(this));
        }
    }

    public void A03(InterfaceC22085AfS interfaceC22085AfS, int i) {
        Timer timer = this.A01;
        if (timer != null) {
            timer.cancel();
            this.A01 = null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            A00(interfaceC22085AfS, this, i);
        } else {
            this.A03.post(new ATT(interfaceC22085AfS, this, i));
        }
    }
}
