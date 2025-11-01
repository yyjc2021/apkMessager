package p000X;

import android.content.Context;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.8sf */
/* loaded from: classes5.dex */
public abstract class AbstractC187838sf {
    public C137526cQ A00;
    public boolean A01;
    public C137916d8 A02;
    public final C0M4 A03 = C271918d.A00(69432);
    public final C0M4 A04;

    public AbstractC187838sf(Context context) {
        this.A04 = new C27801Bb(context, 69378);
    }

    public C137916d8 A00() {
        C137526cQ c137526cQ;
        C137916d8 c137916d8 = this.A02;
        if (c137916d8 != null || (c137526cQ = this.A00) == null) {
            return c137916d8;
        }
        C137916d8 c137916d8A00 = c137526cQ.A00();
        this.A02 = c137916d8A00;
        return c137916d8A00;
    }

    public abstract void A01();

    public abstract void A02();

    public abstract boolean A03();

    public abstract boolean A04(View view, int i);

    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A05(View view, MotionEvent motionEvent) {
        boolean zA04;
        if (!A03() && ((zA04 = A04(view, (int) motionEvent.getRawX())) || this.A01)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.A01 != zA04) {
                    this.A01 = zA04;
                    A01();
                    AbstractC185038n3.A00((Vibrator) C273418w.A0D(((C199439bb) this.A04.get()).A00), 180, 50L);
                    return true;
                }
            } else if (action != 1) {
                if (action != 2) {
                    return false;
                }
                if (this.A01 != zA04) {
                }
            } else if (this.A01) {
                A02();
                this.A01 = false;
                return true;
            }
        }
        return false;
    }
}
