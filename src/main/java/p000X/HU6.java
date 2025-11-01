package p000X;

import android.graphics.Rect;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class HU6 implements Runnable, ViewTreeObserver.OnGlobalLayoutListener {
    public static C4C8 A06 = null;
    public static final String __redex_internal_original_name = "SoftKeyboardStateHelper";
    public AtomicBoolean A00;
    public final HandlerC36475HUr A01;
    public final WeakReference A02;
    public final List A03;
    public final int A04;
    public final AtomicBoolean A05;

    public HU6(View view, boolean z) {
        C4C8 c24q;
        this.A03 = Collections.synchronizedList(C18N.A11());
        this.A05 = AbstractC36435HSq.A1K(false);
        this.A02 = AbstractC93734aB.A1C(view);
        this.A00 = AbstractC36435HSq.A1K(false);
        this.A04 = C0CS.A00(view.getContext(), 100.0f);
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.A01 = new HandlerC36475HUr(this);
        if (A06 == null) {
            if (C00F.A00(C18P.A0H()).AAx) {
                c24q = (C4C8) AbstractC272018e.A05(16425);
            } else {
                HandlerThread handlerThread = new HandlerThread(__redex_internal_original_name);
                AbstractC11190Tg.A00(handlerThread);
                handlerThread.start();
                c24q = new C24Q(AbstractC36437HSs.A0W(handlerThread));
            }
            A06 = c24q;
        }
    }

    public static int A00(View view) {
        WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
        return windowManager == null ? view.getRootView().getHeight() : windowManager.getCurrentWindowMetrics().getBounds().height();
    }

    public static int A01(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null || !rootWindowInsets.isVisible(WindowInsets.Type.ime())) {
            return 0;
        }
        return rootWindowInsets.getInsets(WindowInsets.Type.ime()).bottom;
    }

    private void A02() {
        int iA07;
        Message messageObtain;
        View viewA0h = AbstractC36435HSq.A0h(this.A02);
        if (this.A05.get() || viewA0h == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 35 || viewA0h.getContext().getApplicationInfo().targetSdkVersion < 35 || (iA07 = A01(viewA0h)) < 0) {
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            viewA0h.getWindowVisibleDisplayFrame(rectA0Y);
            iA07 = ((Build.VERSION.SDK_INT < 35 || viewA0h.getContext().getApplicationInfo().targetSdkVersion < 35) ? AbstractC36439HSu.A07(viewA0h, viewA0h.getContext().getSystemService("window")) : A00(viewA0h)) - rectA0Y.bottom;
        }
        AtomicBoolean atomicBoolean = this.A00;
        if (!atomicBoolean.get() && iA07 > this.A04) {
            atomicBoolean.set(true);
            messageObtain = Message.obtain();
            messageObtain.what = 0;
        } else {
            if (!atomicBoolean.get() || iA07 <= this.A04) {
                if (!atomicBoolean.get() || iA07 >= this.A04) {
                    return;
                }
                atomicBoolean.set(false);
                messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.arg1 = -1;
                this.A01.sendMessage(messageObtain);
            }
            messageObtain = Message.obtain();
            messageObtain.what = 1;
        }
        messageObtain.arg1 = iA07;
        this.A01.sendMessage(messageObtain);
    }

    public void A03() {
        C4C8 c4c8 = A06;
        if (c4c8 != null) {
            c4c8.CoO(this);
            this.A05.set(true);
        }
        List list = this.A03;
        synchronized (list) {
            list.clear();
        }
        View viewA0h = AbstractC36435HSq.A0h(this.A02);
        if (viewA0h != null) {
            AbstractC36436HSr.A1B(viewA0h, this);
        }
    }

    public void A04(InterfaceC44536KyI interfaceC44536KyI) {
        if (interfaceC44536KyI != null) {
            List list = this.A03;
            synchronized (list) {
                list.add(interfaceC44536KyI);
            }
        }
    }

    @NeverInline
    public void A05(InterfaceC44536KyI interfaceC44536KyI) {
        List list = this.A03;
        synchronized (list) {
            list.remove(interfaceC44536KyI);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C4C8 c4c8 = A06;
        if (c4c8 != null) {
            c4c8.Chn(this);
        } else {
            A02();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            A02();
        } catch (NullPointerException e) {
            if (Process.myTid() == Process.myPid()) {
                throw e;
            }
        }
    }

    public HU6(View view) {
        this(view, false);
    }
}
