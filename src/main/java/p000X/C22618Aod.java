package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Aod, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22618Aod {
    public float A00;
    public float A01;
    public InterfaceC30146EAg A02;
    public final Context A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C0K4 A06;
    public final int A07;
    public final Function0 A08;

    public C22618Aod(Context context, InterfaceC30146EAg interfaceC30146EAg, Function0 function0) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A08 = function0;
        this.A02 = interfaceC30146EAg;
        this.A05 = C273318u.A01(context, 65552);
        this.A06 = C22387Akn.A00(C0RG.A0C, this, 26);
        this.A04 = C273518x.A00(100778);
        this.A07 = (int) Math.pow(ViewConfiguration.get(context).getScaledTouchSlop(), 2.0d);
        this.A00 = -1.0f;
        this.A01 = -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(int i) {
        boolean z;
        if (this.A00 == -1.0f) {
            z = this.A01 != -1.0f;
        }
        if (!z) {
            return false;
        }
        if (AbstractC49292Ff.A00(this.A03)) {
            C273418w.A0G(this.A04);
            if (!C22671ApX.A00(AbstractC165607oQ.A0C(this.A06))) {
                if (this.A00 <= i * 0.75f) {
                    return false;
                }
            } else if (this.A00 / i >= 0.25f) {
                return false;
            }
        }
        return true;
    }

    public final boolean A01(View view, MotionEvent motionEvent) {
        boolean zA00 = A00(view.getWidth());
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                float x = motionEvent.getX() - this.A00;
                float y = motionEvent.getY() - this.A01;
                if ((x * x) + (y * y) < this.A07 && motionEvent.getEventTime() - motionEvent.getDownTime() < 1000) {
                    boolean zA002 = A00(view.getWidth());
                    InterfaceC30146EAg interfaceC30146EAg = this.A02;
                    if (zA002) {
                        if (interfaceC30146EAg != null) {
                            interfaceC30146EAg.CMJ();
                        }
                    } else if (interfaceC30146EAg != null) {
                        interfaceC30146EAg.Buc();
                    }
                }
            } else if (actionMasked == 3) {
            }
            this.A00 = -1.0f;
            this.A01 = -1.0f;
            InterfaceC30146EAg interfaceC30146EAg2 = this.A02;
            if (interfaceC30146EAg2 != null) {
                interfaceC30146EAg2.CaW();
            }
        } else {
            this.A00 = motionEvent.getX();
            this.A01 = motionEvent.getY();
            InterfaceC30146EAg interfaceC30146EAg3 = this.A02;
            if (interfaceC30146EAg3 != null) {
                interfaceC30146EAg3.Cai();
            }
        }
        if (zA00 != A00(view.getWidth())) {
            this.A08.invoke();
        }
        InterfaceC30146EAg interfaceC30146EAg4 = this.A02;
        if (interfaceC30146EAg4 != null) {
            interfaceC30146EAg4.CaY(motionEvent);
        }
        return true;
    }
}
