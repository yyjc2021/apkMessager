package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* renamed from: X.84t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1727184t {
    public int A00;
    public int A01;
    public InterfaceC162457il A02;
    public List A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Context A08;
    public final FbUserSession A09;
    public final Activity.ScreenCaptureCallback A0E;
    public final Activity A0F;
    public final Consumer A0H;
    public final C273418w A0C = C273518x.A00(68798);
    public final C273418w A0B = C273518x.A00(65777);
    public final C273418w A0D = C273518x.A00(16398);
    public final C273418w A0A = C273518x.A00(66042);
    public final C143666nZ A0G = new C143666nZ();

    public AbstractC1727184t(Activity activity, Context context, FbUserSession fbUserSession) {
        this.A08 = context;
        this.A09 = fbUserSession;
        this.A0F = activity;
        int i = Build.VERSION.SDK_INT;
        this.A0E = i >= 34 ? new Activity.ScreenCaptureCallback() { // from class: X.6na
            @Override // android.app.Activity.ScreenCaptureCallback
            public final void onScreenCaptured() {
                this.A00.A06();
            }
        } : null;
        this.A0H = i >= 35 ? new C187708sO(this, 0) : null;
    }

    public static final void A00(FbUserSession fbUserSession, AbstractC1727184t abstractC1727184t) {
        if (AbstractC31971Xk.A00(abstractC1727184t.A08)) {
            C5Vq c5Vq = (C5Vq) C273418w.A0D(abstractC1727184t.A0A);
            Intent intentA00 = C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_SET_SCREENSHOT_PERMISSION");
            intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_SCREENSHOT_BLOCKED", false);
            C5Vq.A01(intentA00, fbUserSession, c5Vq);
        } else {
            C143666nZ c143666nZ = abstractC1727184t.A0G;
            Activity activity = abstractC1727184t.A0F;
            Window window = activity != null ? activity.getWindow() : null;
            if (c143666nZ.A00 && window != null) {
                window.clearFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                window.toString();
                c143666nZ.A00 = false;
            }
        }
        abstractC1727184t.A07 = false;
    }

    public static final void A01(FbUserSession fbUserSession, AbstractC1727184t abstractC1727184t) {
        if (AbstractC31971Xk.A00(abstractC1727184t.A08)) {
            C5Vq c5Vq = (C5Vq) C273418w.A0D(abstractC1727184t.A0A);
            Intent intentA00 = C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_SET_SCREENSHOT_PERMISSION");
            intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_SCREENSHOT_BLOCKED", true);
            C5Vq.A01(intentA00, fbUserSession, c5Vq);
        } else {
            C143666nZ c143666nZ = abstractC1727184t.A0G;
            Activity activity = abstractC1727184t.A0F;
            c143666nZ.A00(activity != null ? activity.getWindow() : null);
        }
        abstractC1727184t.A07 = true;
    }

    public static final boolean A02(AbstractC1727184t abstractC1727184t) {
        return Build.VERSION.SDK_INT >= 34 && !AbstractC31971Xk.A00(abstractC1727184t.A08) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314927744164967L);
    }

    public final void A03() {
        Consumer consumer;
        Activity.ScreenCaptureCallback screenCaptureCallback;
        if (A02(this) && (screenCaptureCallback = this.A0E) != null) {
            this.A04 = true;
            Activity activity = this.A0F;
            if (activity != null) {
                activity.registerScreenCaptureCallback((Executor) this.A0D.A00.get(), screenCaptureCallback);
            }
        }
        if (Build.VERSION.SDK_INT < 35 || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314927744230504L) || (consumer = this.A0H) == null) {
            return;
        }
        Object systemService = this.A08.getSystemService("window");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            throw C0RU.createAndThrow();
        }
        consumer.accept(Integer.valueOf(((WindowManager) systemService).addScreenRecordingCallback((Executor) this.A0D.A00.get(), consumer)));
    }

    public final void A04() {
        Consumer consumer;
        Activity.ScreenCaptureCallback screenCaptureCallback;
        Activity activity;
        if (A02(this) && (screenCaptureCallback = this.A0E) != null && (activity = this.A0F) != null) {
            activity.unregisterScreenCaptureCallback(screenCaptureCallback);
        }
        if (Build.VERSION.SDK_INT < 35 || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314927744230504L) || (consumer = this.A0H) == null) {
            return;
        }
        Object systemService = this.A08.getSystemService("window");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            throw C0RU.createAndThrow();
        }
        ((WindowManager) systemService).removeScreenRecordingCallback(consumer);
        consumer.accept(0);
        this.A05 = false;
    }

    public abstract void A05();

    public abstract void A06();

    public abstract boolean A07();
}
