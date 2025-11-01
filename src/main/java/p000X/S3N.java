package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes11.dex */
public final class S3N extends GestureDetector.SimpleOnGestureListener {
    public boolean A00;
    public final FbUserSession A01;
    public final /* synthetic */ C56628SMg A02;

    public S3N(FbUserSession fbUserSession, C56628SMg c56628SMg) {
        this.A02 = c56628SMg;
        this.A01 = fbUserSession;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        C56628SMg c56628SMg = this.A02;
        c56628SMg.A00.removeCallbacks(c56628SMg.A0K);
        c56628SMg.A0A = false;
        this.A00 = false;
        C56628SMg.A02(c56628SMg, 1.0d);
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C56628SMg c56628SMg = this.A02;
        if (!C18O.A1W(c56628SMg.A09, C0RG.A01) ? f > 0.0f : f < 0.0f) {
            c56628SMg.A0V();
            return true;
        }
        c56628SMg.A0U();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (motionEvent != null && motionEvent2 != null) {
            C56628SMg c56628SMg = this.A02;
            c56628SMg.A0A = true;
            if (!this.A00) {
                this.A00 = true;
                C56628SMg.A02(c56628SMg, 0.0d);
            }
            float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
            Integer num = c56628SMg.A09;
            Integer num2 = C0RG.A01;
            if (((C18O.A1W(c56628SMg.A09, num2) ? -1.0f : 1.0f) * rawX) / (num == num2 ? c56628SMg.A0G : c56628SMg.A0H).getWidth() >= 0.0f) {
                C56628SMg.A00(c56628SMg, 1.0f - r1);
                return true;
            }
        }
        return false;
    }
}
