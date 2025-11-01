package p000X;

import android.util.Log;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0nS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19070nS implements InterfaceC19040nP {
    public long A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public final Choreographer A04;
    public final InterfaceC09610Ls A05;
    public final Runnable A06;
    public final Method A07;
    public final Method A08;
    public final Method A09;

    public C19070nS(Choreographer choreographer, InterfaceC09610Ls interfaceC09610Ls) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        Method declaredMethod2;
        C24750yX.A0H(choreographer, 1, interfaceC09610Ls);
        this.A04 = choreographer;
        this.A05 = interfaceC09610Ls;
        this.A00 = -1L;
        this.A01 = -1L;
        try {
            declaredMethod = Choreographer.class.getDeclaredMethod("postCallback", Integer.TYPE, Runnable.class, Object.class);
        } catch (NoSuchMethodException e) {
            A00(this, e);
            declaredMethod = null;
        }
        this.A08 = declaredMethod;
        try {
            declaredMethod2 = Choreographer.class.getDeclaredMethod("removeCallbacks", Integer.TYPE, Runnable.class, Object.class);
        } catch (NoSuchMethodException e2) {
            A00(this, e2);
            declaredMethod2 = null;
        }
        this.A09 = declaredMethod2;
        Method declaredMethod3 = null;
        try {
            declaredMethod3 = Choreographer.class.getDeclaredMethod("getFrameTimeNanos", null);
        } catch (NoSuchMethodException e3) {
            A00(this, e3);
        }
        this.A07 = declaredMethod3;
        this.A06 = new Runnable() { // from class: X.0nR
            public static final String __redex_internal_original_name = "TouchCallbackTimingSource$frameCallback$1";

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                C19070nS c19070nS = this.A00;
                Method method = c19070nS.A07;
                long jLongValue = 0;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(c19070nS.A04, null);
                        if (objInvoke == null) {
                            throw AnonymousClass001.A0O();
                        }
                        jLongValue = ((Number) objInvoke).longValue();
                    } catch (IllegalAccessException | InvocationTargetException e4) {
                        C19070nS.A00(c19070nS, e4);
                    }
                }
                if (c19070nS.A00 == -1) {
                    c19070nS.A00 = jLongValue;
                    c19070nS.A01 = jLongValue;
                } else {
                    long j = jLongValue - c19070nS.A01;
                    c19070nS.A01 = jLongValue;
                    c19070nS.A05.C6z(j);
                }
                C19070nS.A01(c19070nS, c19070nS.A06);
            }
        };
    }

    @Override // p000X.InterfaceC19040nP
    public void disable() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.A02 = false;
        Runnable runnable = this.A06;
        Method method = this.A09;
        if (method != null) {
            try {
                method.invoke(this.A04, 0, runnable, null);
            } catch (IllegalAccessException | InvocationTargetException e) {
                A00(this, e);
            }
        }
    }

    @Override // p000X.InterfaceC19040nP
    public void enable() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!this.A02) {
            this.A00 = -1L;
        }
        this.A02 = true;
        A01(this, this.A06);
    }

    public static final void A01(C19070nS c19070nS, Runnable runnable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (c19070nS.A03) {
            return;
        }
        try {
            Method method = c19070nS.A08;
            if (method != null) {
                method.invoke(c19070nS.A04, 0, runnable, null);
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            A00(c19070nS, e);
        }
    }

    public static final void A00(C19070nS c19070nS, Exception exc) {
        Log.e(AnonymousClass001.A0X(c19070nS), "Choreographer reflection failed.", exc);
        c19070nS.A03 = true;
    }
}
