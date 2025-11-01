package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.99u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1932599u extends GestureDetector.SimpleOnGestureListener {
    public View A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ InterfaceC164647mX A03;
    public final /* synthetic */ Photo A04;
    public final /* synthetic */ InterfaceC21908AcS A05;
    public final /* synthetic */ JX1 A06;

    public C1932599u(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC164647mX interfaceC164647mX, Photo photo, InterfaceC21908AcS interfaceC21908AcS, JX1 jx1) {
        this.A05 = interfaceC21908AcS;
        this.A02 = c41681s6;
        this.A06 = jx1;
        this.A01 = fbUserSession;
        this.A03 = interfaceC164647mX;
        this.A04 = photo;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        InterfaceC21908AcS interfaceC21908AcS;
        InterfaceC22136AgM interfaceC22136AgM;
        JX1 jx1 = this.A06;
        if (jx1 == null || (interfaceC21908AcS = this.A05) == null || (interfaceC22136AgM = jx1.A00) == null || !interfaceC22136AgM.BVO(interfaceC21908AcS)) {
            return false;
        }
        interfaceC22136AgM.C1R(interfaceC21908AcS);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        C5WZ c5wz;
        C24750yX.A0G(motionEvent, 0);
        InterfaceC21908AcS interfaceC21908AcS = this.A05;
        InterfaceC164647mX interfaceC164647mX = interfaceC21908AcS != null ? ((C131016Ek) interfaceC21908AcS).A00 : null;
        if (!(interfaceC164647mX instanceof C5WZ) || (c5wz = (C5WZ) interfaceC164647mX) == null) {
            return;
        }
        c5wz.A00 = this.A04;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        JX1 jx1 = this.A06;
        if (jx1 == null) {
            return false;
        }
        AbstractC165607oQ.A1O(this.A02);
        jx1.A00(this.A03, this.A04);
        return true;
    }

    public C1932599u() {
    }
}
