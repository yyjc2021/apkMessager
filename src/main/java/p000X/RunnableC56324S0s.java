package p000X;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.S0s */
/* loaded from: classes11.dex */
public final class RunnableC56324S0s implements Runnable {
    public static final String __redex_internal_original_name = "TouchCallbackTimingSource$frameCallback$1";
    public final /* synthetic */ C56325S0t A00;

    public RunnableC56324S0s(C56325S0t c56325S0t) {
        this.A00 = c56325S0t;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long jLongValue;
        Object objInvoke;
        C56325S0t c56325S0t = this.A00;
        try {
            Method method = c56325S0t.A06;
            if (method == null) {
                C24750yX.A0F(method);
            }
            objInvoke = method.invoke(c56325S0t.A02, null);
        } catch (Exception e) {
            C56325S0t.A00(c56325S0t, e);
            jLongValue = 0;
        }
        if (objInvoke == null) {
            C24750yX.A0K(objInvoke, "null cannot be cast to non-null type kotlin.Long");
            throw C0RU.createAndThrow();
        }
        jLongValue = ((Long) objInvoke).longValue();
        if (c56325S0t.A00 == -1) {
            c56325S0t.A00 = jLongValue;
            c56325S0t.A01 = jLongValue;
        } else {
            long j = jLongValue - c56325S0t.A01;
            c56325S0t.A01 = jLongValue;
            int i = (int) j;
            U83 u83 = c56325S0t.A04.A02;
            if (u83 == null) {
                C24750yX.A0F(u83);
            }
            u83.C6y(i);
        }
        c56325S0t.A01(c56325S0t.A05);
    }
}
