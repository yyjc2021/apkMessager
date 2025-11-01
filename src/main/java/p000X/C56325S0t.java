package p000X;

import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.S0t */
/* loaded from: classes11.dex */
public final class C56325S0t implements U9P {
    public long A00;
    public long A01;
    public Choreographer A02;
    public C0NH A03;
    public C58443TFz A04;
    public Runnable A05;
    public Method A06;
    public Method A07;
    public Method A08;
    public boolean A09;
    public boolean A0A;

    public static final void A00(C56325S0t c56325S0t, Exception exc) {
        c56325S0t.A03.DBS(AnonymousClass001.A0X(c56325S0t), "Choreographer reflection failed.", exc);
        c56325S0t.A0A = true;
    }

    public final void A01(Runnable runnable) {
        if (this.A0A) {
            return;
        }
        try {
            Method method = this.A07;
            if (method == null) {
                C24750yX.A0F(method);
            }
            method.invoke(this.A02, 0, runnable, null);
        } catch (Exception e) {
            A00(this, e);
        }
    }

    @Override // p000X.U9P
    public void AOL() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.A09 = false;
        Runnable runnable = this.A05;
        try {
            Method method = this.A08;
            C24750yX.A0F(method);
            method.invoke(this.A02, 0, runnable, null);
        } catch (Exception e) {
            A00(this, e);
        }
    }

    @Override // p000X.U9P
    public void AQN() {
        if (!this.A09) {
            this.A00 = -1L;
        }
        this.A09 = true;
        A01(this.A05);
    }
}
