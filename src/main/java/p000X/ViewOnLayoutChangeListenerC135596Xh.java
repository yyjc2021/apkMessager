package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.Iterator;

/* renamed from: X.6Xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ViewOnLayoutChangeListenerC135596Xh implements View.OnLayoutChangeListener, LifecycleObserver {
    public int A00 = -1;
    public int A01 = -1;
    public Fragment A02;
    public C135586Xg A03;

    public void A00() {
        Lifecycle lifecycle;
        View view;
        Fragment fragment = this.A02;
        if (fragment != null && (view = fragment.mView) != null) {
            view.removeOnLayoutChangeListener(this);
        }
        Fragment fragment2 = this.A02;
        if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.A02 = null;
        C135586Xg c135586Xg = this.A03;
        if (c135586Xg != null) {
            C6Xc c6Xc = c135586Xg.A01;
            synchronized (c6Xc) {
                long jNow = c6Xc.A02.now();
                C135566Xe c135566Xe = c6Xc.A03;
                synchronized (c135566Xe) {
                    Iterator it = c135566Xe.A0D.keySet().iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        String strA03 = C135566Xe.A03(c135566Xe, strA0h);
                        C24750yX.A0G(strA0h, 0);
                        c135566Xe.A08.get(strA0h);
                        c6Xc.A05(new C28042DJn(CKK.A05, strA0h, strA03, C17700kr.A00, null, 0, jNow));
                    }
                }
            }
        }
        this.A03 = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        A00();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.A01 == i3 && this.A00 == i4) {
            return;
        }
        this.A01 = i3;
        this.A00 = i4;
        C135586Xg c135586Xg = this.A03;
        if (c135586Xg == null || i4 == -1 || i3 == -1) {
            return;
        }
        synchronized (c135586Xg.A01) {
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        View view;
        Fragment fragment = this.A02;
        if (fragment == null || (view = fragment.mView) == null) {
            return;
        }
        view.addOnLayoutChangeListener(this);
    }
}
