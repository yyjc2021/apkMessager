package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Avu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23041Avu extends GestureDetector.SimpleOnGestureListener {
    public final FbUserSession A00;
    public final /* synthetic */ DFZ A01;

    public C23041Avu(FbUserSession fbUserSession, DFZ dfz) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = dfz;
        this.A00 = fbUserSession;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DFZ dfz = this.A01;
        Integer num = dfz.A00;
        if (num == C0RG.A0N) {
            return false;
        }
        double d = f2;
        DFZ.A01(dfz, num == C0RG.A0C ? Math.min(d, -2000.0d) : Math.max(d, 2000.0d));
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DFZ dfz = this.A01;
        dfz.A00 = f2 > 0.0f ? C0RG.A0C : C0RG.A00;
        View view = dfz.A01;
        float fMax = (float) Math.max(0.0d, view.getTranslationY() - f2);
        DFZ.A02(dfz, fMax);
        if (Float.compare(fMax, 0.0f) == 0) {
            dfz.A00 = C0RG.A0N;
        }
        view.setTranslationY(fMax);
        return true;
    }
}
