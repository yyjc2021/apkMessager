package p000X;

import android.os.Handler;
import android.os.Message;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0nO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19030nO {
    public static C19030nO A04;
    public static final Runnable A05 = new Runnable() { // from class: X.0nN
        public static final String __redex_internal_original_name = "ChoreographerEndFrameLogger$Companion$emptyRunnable$1";

        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public Method A00;
    public Handler A01;
    public Choreographer A02 = Choreographer.getInstance();
    public boolean A03;

    public final void A01(Runnable runnable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(runnable, 0);
        if (this.A03) {
            A00(runnable);
            return;
        }
        Handler handlerA09 = this.A01;
        if (handlerA09 == null) {
            handlerA09 = AnonymousClass001.A09();
            this.A01 = handlerA09;
        }
        handlerA09.sendMessageAtFrontOfQueue(Message.obtain(handlerA09, runnable));
    }

    private final boolean A00(Runnable runnable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object[] objArr;
        String str;
        try {
            Method method = this.A00;
            if (method != null) {
                method.invoke(this.A02, 3, runnable, null);
                return true;
            }
        } catch (IllegalAccessException e) {
            objArr = new Object[]{e};
            str = "Failed to invoke postCallback method due to access restrictions";
            AbstractC19000nL.A04("ChoreographerEndFrameLogger", str, objArr);
            return false;
        } catch (InvocationTargetException e2) {
            objArr = new Object[]{e2};
            str = "Failed to invoke postCallback method due to invocation error";
            AbstractC19000nL.A04("ChoreographerEndFrameLogger", str, objArr);
            return false;
        }
        return false;
    }

    public C19030nO() {
        boolean z = false;
        try {
            this.A00 = Choreographer.class.getMethod("postCallback", Integer.TYPE, Runnable.class, Object.class);
            if (A00(A05)) {
                z = true;
            }
        } catch (NoSuchMethodException e) {
            AbstractC19000nL.A04("ChoreographerEndFrameLogger", "Failed to create postCallback method via reflection", e);
        }
        this.A03 = z;
    }
}
