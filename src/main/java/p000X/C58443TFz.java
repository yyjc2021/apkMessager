package p000X;

import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* renamed from: X.TFz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58443TFz {
    public C0NH A00;
    public U9P A01;
    public U83 A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    private final void A00() throws NoSuchMethodException, SecurityException {
        C58894Tea c58894Tea;
        Method declaredMethod;
        Method declaredMethod2;
        if (this.A04) {
            return;
        }
        this.A04 = true;
        boolean z = this.A03;
        Choreographer choreographer = Choreographer.getInstance();
        if (z) {
            C24750yX.A0C(choreographer);
            C0NH c0nh = this.A00;
            C24750yX.A0G(c0nh, 3);
            C56325S0t c56325S0t = new C56325S0t();
            c56325S0t.A04 = this;
            c56325S0t.A02 = choreographer;
            c56325S0t.A03 = c0nh;
            c56325S0t.A00 = -1L;
            c56325S0t.A01 = -1L;
            try {
                declaredMethod = Choreographer.class.getDeclaredMethod("postCallback", Integer.TYPE, Runnable.class, Object.class);
            } catch (NoSuchMethodException e) {
                C56325S0t.A00(c56325S0t, e);
                declaredMethod = null;
            }
            c56325S0t.A07 = declaredMethod;
            try {
                declaredMethod2 = Choreographer.class.getDeclaredMethod("removeCallbacks", Integer.TYPE, Runnable.class, Object.class);
            } catch (NoSuchMethodException e2) {
                C56325S0t.A00(c56325S0t, e2);
                declaredMethod2 = null;
            }
            c56325S0t.A08 = declaredMethod2;
            Method declaredMethod3 = null;
            try {
                declaredMethod3 = Choreographer.class.getDeclaredMethod("getFrameTime", null);
            } catch (NoSuchMethodException e3) {
                C56325S0t.A00(c56325S0t, e3);
            }
            c56325S0t.A06 = declaredMethod3;
            c56325S0t.A05 = new RunnableC56324S0s(c56325S0t);
            c58894Tea = c56325S0t;
        } else {
            C24750yX.A0C(choreographer);
            C58894Tea c58894Tea2 = new C58894Tea();
            c58894Tea2.A04 = this;
            c58894Tea2.A03 = choreographer;
            c58894Tea2.A00 = -1L;
            c58894Tea2.A01 = -1L;
            c58894Tea2.A02 = new ChoreographerFrameCallbackC56304Rzw(c58894Tea2, 2);
            c58894Tea = c58894Tea2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C58894Tea c58894Tea3 = c58894Tea;
        U9P u9p = this.A01;
        if (u9p != null) {
            u9p.AOL();
        }
        this.A01 = c58894Tea3;
    }

    public final void A01() throws NoSuchMethodException, SecurityException {
        if (!C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            throw AnonymousClass001.A0P("this operation must run on UI thread");
        }
        A00();
        U9P u9p = this.A01;
        C24750yX.A0F(u9p);
        u9p.AOL();
    }

    public final void A02() {
        if (!C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            throw AnonymousClass001.A0P("this operation must run on UI thread");
        }
        A00();
        U9P u9p = this.A01;
        C24750yX.A0F(u9p);
        u9p.AQN();
    }
}
