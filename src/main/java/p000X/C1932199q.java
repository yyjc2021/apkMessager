package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.99q */
/* loaded from: classes5.dex */
public final class C1932199q extends GestureDetector.SimpleOnGestureListener {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
        if (((C131596Hk) AbstractC165627oS.A12(AbstractC165607oQ.A07(interfaceC76673fl), 67679)).A04) {
            return false;
        }
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(AbstractC165607oQ.A07(interfaceC76673fl));
        C138636eT c138636eT = (C138636eT) C273418w.A0D(this.A02);
        Context context = this.A00;
        C24750yX.A0B(context);
        C24750yX.A0G(fbUserSessionA0M, 0);
        C138636eT.A00(context, c138636eT, 5505234);
        C138636eT.A00(context, c138636eT, 5509037);
        return false;
    }
}
