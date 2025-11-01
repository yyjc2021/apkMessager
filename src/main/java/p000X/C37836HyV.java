package p000X;

import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* renamed from: X.HyV */
/* loaded from: classes8.dex */
public final class C37836HyV extends AbstractC1932299r {
    public final FbUserSession A00;
    public final /* synthetic */ AbstractC37306Hn0 A01;

    public C37836HyV(FbUserSession fbUserSession, AbstractC37306Hn0 abstractC37306Hn0) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = abstractC37306Hn0;
        this.A00 = fbUserSession;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        Set<InterfaceC44512Kxu> set = this.A01.A0D;
        if (set.isEmpty()) {
            return false;
        }
        for (InterfaceC44512Kxu interfaceC44512Kxu : set) {
            if (set.contains(interfaceC44512Kxu)) {
                interfaceC44512Kxu.C1T();
            }
        }
        return true;
    }

    @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C24750yX.A0G(motionEvent2, 1);
        AbstractC37306Hn0 abstractC37306Hn0 = this.A01;
        Set<InterfaceC44253Kta> set = abstractC37306Hn0.A08;
        if (set.isEmpty()) {
            return false;
        }
        for (InterfaceC44253Kta interfaceC44253Kta : set) {
            if (set.contains(interfaceC44253Kta)) {
                interfaceC44253Kta.C6I(motionEvent, motionEvent2, f, f2, abstractC37306Hn0.A0G);
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // p000X.AbstractC1932299r, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C24750yX.A0G(motionEvent2, 1);
        AbstractC37306Hn0 abstractC37306Hn0 = this.A01;
        Integer num = abstractC37306Hn0.A06;
        Integer num2 = C0RG.A0N;
        if (num == num2) {
            abstractC37306Hn0.A06 = C0RG.A00;
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent2);
            motionEventObtainNoHistory.setAction(1);
            AbstractC37306Hn0.A00(motionEventObtainNoHistory, abstractC37306Hn0);
            motionEventObtainNoHistory.recycle();
        } else {
            Integer num3 = abstractC37306Hn0.A07;
            if (num3 != num2 && num3 != C0RG.A00) {
                return false;
            }
            Set<InterfaceC44432Kwa> set = abstractC37306Hn0.A0C;
            if (!set.isEmpty() && motionEvent != null) {
                for (InterfaceC44432Kwa interfaceC44432Kwa : set) {
                    if (set.contains(interfaceC44432Kwa)) {
                        interfaceC44432Kwa.CS9(motionEvent, motionEvent2, f, f2, abstractC37306Hn0.A0G);
                    }
                }
                abstractC37306Hn0.A07 = num2;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        Set<InterfaceC44512Kxu> set = this.A01.A0D;
        if (set.isEmpty()) {
            return false;
        }
        for (InterfaceC44512Kxu interfaceC44512Kxu : set) {
            if (set.contains(interfaceC44512Kxu)) {
                interfaceC44512Kxu.CUh();
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        Set<InterfaceC44512Kxu> set = this.A01.A0D;
        if (set.isEmpty()) {
            return false;
        }
        for (InterfaceC44512Kxu interfaceC44512Kxu : set) {
            if (set.contains(interfaceC44512Kxu)) {
                interfaceC44512Kxu.CUi(motionEvent);
            }
        }
        return true;
    }
}
