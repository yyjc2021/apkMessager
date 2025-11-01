package p000X;

import android.content.Context;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.99t */
/* loaded from: classes5.dex */
public final class C1932499t extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: $t */
    public final int f660$t;
    public final Object A00;
    public final Object A01;

    public C1932499t(Object obj, Object obj2, int i) {
        this.f660$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.f660$t) {
            case 1:
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ViewOnTouchListenerC54170Qxc viewOnTouchListenerC54170Qxc = (ViewOnTouchListenerC54170Qxc) this.A01;
                if (jElapsedRealtime - viewOnTouchListenerC54170Qxc.A00 < 200) {
                    return false;
                }
                viewOnTouchListenerC54170Qxc.A00 = jElapsedRealtime;
                C52836PuF c52836PuF = ((C53387QEy) this.A00).A00;
                if (!c52836PuF.A0D) {
                    return false;
                }
                c52836PuF.A01();
                return true;
            case 2:
                return false;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        if (2 - this.f660$t != 0) {
            return super.onDown(motionEvent);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        switch (this.f660$t) {
            case 0:
                C1924195i.A01((FbUserSession) this.A00, (C1924195i) this.A01);
                return true;
            case 1:
            default:
                return super.onSingleTapConfirmed(motionEvent);
            case 2:
                C9W1 c9w1 = (C9W1) this.A01;
                C6BA c6ba = c9w1.A02;
                if (c9w1.A0D || c6ba == null) {
                    return false;
                }
                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M((Context) this.A00);
                C9W1.A00(fbUserSessionA0M, c9w1).A05(fbUserSessionA0M, c6ba, false);
                return true;
        }
    }
}
