package p000X;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: X.08B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C08B {
    public C0RY A00;
    public OnBackInvokedCallback A01;
    public OnBackInvokedDispatcher A02;
    public boolean A03;
    public boolean A04;
    public final C06E A05;
    public final Runnable A06;

    public final void A05(C0RY c0ry) {
        C24750yX.A0G(c0ry, 0);
        this.A05.add(c0ry);
        c0ry.A02.add(new C07640Br(c0ry, this));
        A01(this);
        c0ry.A00 = new C11220Tk(this, 1);
    }

    public final void A06(C0RY c0ry, LifecycleOwner lifecycleOwner) {
        C24750yX.A0G(c0ry, 1);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            c0ry.A02.add(new C08J(c0ry, this, lifecycle));
            A01(this);
            c0ry.A00 = new C11220Tk(this, 0);
        }
    }

    public static final void A00(C08B c08b) {
        Object objPrevious;
        C0RY c0ry = c08b.A00;
        if (c0ry == null) {
            C06E c06e = c08b.A05;
            ListIterator<E> listIterator = c06e.listIterator(c06e.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((C0RY) objPrevious).A01) {
                        break;
                    }
                }
            }
            c0ry = (C0RY) objPrevious;
        }
        c08b.A00 = null;
        if (c0ry != null) {
            c0ry.A00();
        }
    }

    public static final void A01(C08B c08b) {
        boolean z = c08b.A04;
        C06E c06e = c08b.A05;
        boolean z2 = false;
        if (!c06e.isEmpty()) {
            Iterator<E> it = c06e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C0RY) it.next()).A01) {
                    z2 = true;
                    break;
                }
            }
        }
        c08b.A04 = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        c08b.A02(z2);
    }

    private final void A02(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.A02;
        OnBackInvokedCallback onBackInvokedCallback = this.A01;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        boolean z2 = false;
        boolean z3 = this.A03;
        if (z) {
            if (z3) {
                return;
            }
            AbstractC07700Bx.A01(onBackInvokedDispatcher, onBackInvokedCallback);
            z2 = true;
        } else if (!z3) {
            return;
        } else {
            AbstractC07700Bx.A02(onBackInvokedDispatcher, onBackInvokedCallback);
        }
        this.A03 = z2;
    }

    public final void A03() {
        Object objPrevious;
        C0RY c0ry = this.A00;
        if (c0ry == null) {
            C06E c06e = this.A05;
            ListIterator<E> listIterator = c06e.listIterator(c06e.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((C0RY) objPrevious).A01) {
                        break;
                    }
                }
            }
            c0ry = (C0RY) objPrevious;
        }
        this.A00 = null;
        if (c0ry != null) {
            c0ry.A02();
            return;
        }
        Runnable runnable = this.A06;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void A04(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        this.A02 = onBackInvokedDispatcher;
        A02(this.A04);
    }

    public C08B(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackA00;
        this.A06 = runnable;
        this.A05 = new C06E();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                onBackInvokedCallbackA00 = C08G.A00(new C08E(this), new C08F(this), new C08C(this), new C08D(this));
            } else {
                onBackInvokedCallbackA00 = AbstractC07700Bx.A00(new C0F0(this));
            }
            this.A01 = onBackInvokedCallbackA00;
        }
    }

    public C08B() {
        this(null);
    }
}
