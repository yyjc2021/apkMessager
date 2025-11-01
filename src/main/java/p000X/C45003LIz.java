package p000X;

import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.LIz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45003LIz extends GestureDetector.SimpleOnGestureListener {
    public float A00;
    public int A01;
    public final FbUserSession A02;
    public final ViewOnTouchListenerC45174LUs A03;
    public final OZ4 A04;
    public final /* synthetic */ C45180LUy A05;

    public C45003LIz(FbUserSession fbUserSession, C45180LUy c45180LUy, ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs, OZ4 oz4) {
        C24750yX.A0G(fbUserSession, 2);
        this.A05 = c45180LUy;
        this.A02 = fbUserSession;
        this.A04 = oz4;
        this.A03 = viewOnTouchListenerC45174LUs;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        this.A00 = motionEvent.getRawY();
        this.A01 = this.A05.A01;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) throws Resources.NotFoundException {
        C24750yX.A0G(motionEvent2, 1);
        double dAbs = Math.abs(f2);
        C45180LUy c45180LUy = this.A05;
        if (dAbs >= c45180LUy.A02) {
            c45180LUy.A01 = (int) Math.max(0.0d, Math.min(10000.0d, this.A01 + ((int) (((motionEvent2.getRawY() - this.A00) * 10000.0f) / c45180LUy.A00))));
            boolean zA1T = C18O.A1T((f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1)));
            ViewOnTouchListenerC45174LUs viewOnTouchListenerC45174LUs = this.A03;
            if (viewOnTouchListenerC45174LUs != null) {
                viewOnTouchListenerC45174LUs.A02.A01(viewOnTouchListenerC45174LUs, zA1T ? C0RG.A00 : C0RG.A01);
            }
            OZ4 oz4 = this.A04;
            if (oz4 != null && C18N.A1X(C1CO.A08(), 36322882020789719L)) {
                oz4.CwC(zA1T, (int) c45180LUy.A03.getResources().getDimension(C01882._name_removed__res_0x7f190043));
            }
        }
        if (motionEvent != null) {
            return super.onFling(motionEvent, motionEvent2, f, f2);
        }
        throw AnonymousClass001.A0O();
    }
}
