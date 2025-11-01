package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMF {
    public TVk A00;
    public TDd A01;
    public WeakReference A02;
    public final List A03;

    public TMF(int i) {
    }

    public void A00(WeakReference weakReference) {
        WeakReference weakReference2;
        this.A02 = weakReference;
        TVk tVk = this.A00;
        if (tVk != null) {
            HandlerThread handlerThread = tVk.A05;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                tVk.A05 = null;
            }
            this.A00 = null;
        }
        if (!this.A01.A06 || (weakReference2 = this.A02) == null || weakReference2.get() == null) {
            return;
        }
        TVk tVk2 = new TVk();
        tVk2.A04 = AnonymousClass001.A09();
        tVk2.A0Q = false;
        tVk2.A0D = new C58799Tcs(tVk2);
        tVk2.A0C = this;
        tVk2.A0P = AnonymousClass001.A0x();
        tVk2.A0E = new TDd(false, false, false, false, false, false, false);
        tVk2.A0J = AnonymousClass001.A0w();
        tVk2.A0K = AnonymousClass001.A0w();
        tVk2.A0I = AnonymousClass001.A0w();
        tVk2.A0L = AnonymousClass001.A0w();
        tVk2.A0H = new LinkedList();
        tVk2.A0G = new LinkedList();
        tVk2.A0N = AnonymousClass001.A0x();
        tVk2.A0O = AnonymousClass001.A0x();
        tVk2.A0M = new LinkedHashSet();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tVk2;
        WeakReference weakReference3 = this.A02;
        if (weakReference3.get() != null) {
            tVk2.A0F = weakReference3;
            Context applicationContext = AbstractC36435HSq.A0h(weakReference3).getContext().getApplicationContext();
            TVk.A02(tVk2);
            TVk.A03(tVk2);
            tVk2.A03 = 1L;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                if (tVk2.A05 == null) {
                    HandlerThread handlerThread2 = new HandlerThread(AnonymousClass001.A0X(tVk2));
                    AbstractC11190Tg.A00(handlerThread2);
                    tVk2.A05 = handlerThread2;
                    handlerThread2.start();
                }
                looperMyLooper = tVk2.A05.getLooper();
                Preconditions.checkNotNull(looperMyLooper);
            }
            Handler handler = new Handler(looperMyLooper);
            C58427TEv c58427TEv = new C58427TEv(tVk2);
            tVk2.A09 = c58427TEv;
            TSB tsb = new TSB();
            tsb.A05 = AnonymousClass001.A09();
            tsb.A0A = false;
            tsb.A0B = false;
            tsb.A09 = AnonymousClass001.A0K();
            tsb.A0C = false;
            tsb.A0I = new Tt5(tsb);
            GestureDetector gestureDetector = new GestureDetector(applicationContext, new TXm(tsb), handler);
            tsb.A06 = gestureDetector;
            gestureDetector.setIsLongpressEnabled(false);
            tsb.A08 = c58427TEv;
            int scaledTouchSlop = ViewConfiguration.get(applicationContext).getScaledTouchSlop();
            tsb.A04 = scaledTouchSlop * scaledTouchSlop;
            tsb.A0J = AnonymousClass001.A0w();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tVk2.A0B = tsb;
            TXo tXo = new TXo(tVk2);
            tVk2.A08 = tXo;
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(applicationContext, tXo, handler);
            tVk2.A06 = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            C58393TCu c58393TCu = new C58393TCu(tVk2);
            tVk2.A07 = c58393TCu;
            C57214Six c57214Six = new C57214Six();
            c57214Six.A09 = c58393TCu;
            c57214Six.A07 = -1;
            c57214Six.A08 = -1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tVk2.A0A = c57214Six;
            tVk2.A02 = 0L;
        }
        TVk tVk3 = this.A00;
        tVk3.A0E = this.A01;
        TVk.A03(tVk3);
    }

    public TMF() {
        this.A00 = null;
        this.A03 = AnonymousClass001.A0t();
        this.A01 = new TDd(false, false, false, false, false, false, false);
    }
}
