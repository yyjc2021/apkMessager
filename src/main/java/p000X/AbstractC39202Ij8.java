package p000X;

import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.Ij8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39202Ij8 extends CustomFrameLayout implements InterfaceC22007Ae4 {
    public InterfaceC187018r0 A00;
    public J7W A01;

    public static final void A02(AbstractC39202Ij8 abstractC39202Ij8) {
        J7W j7w = (J7W) AbstractC272018e.A07(AbstractC93734aB.A0B(abstractC39202Ij8), 66742);
        abstractC39202Ij8.A01 = j7w;
        if (j7w == null) {
            throw AnonymousClass001.A0O();
        }
        j7w.A02 = new KEA(abstractC39202Ij8, 1);
    }

    public void A0U(InterfaceC187018r0 interfaceC187018r0) {
        if (this instanceof C38843Ib1) {
            C38843Ib1 c38843Ib1 = (C38843Ib1) this;
            AbstractC36440HSv.A10(AbstractC36439HSu.A0I(c38843Ib1), interfaceC187018r0, c38843Ib1.A02);
        }
    }

    @Override // p000X.InterfaceC22007Ae4
    public void D6v(FbUserSession fbUserSession, InterfaceC187018r0 interfaceC187018r0) {
        this.A00 = interfaceC187018r0;
        A0U(interfaceC187018r0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        J7W j7w = this.A01;
        if (j7w != null) {
            return j7w.A00(motionEvent) || super.onInterceptTouchEvent(motionEvent);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1410815177);
        C24750yX.A0G(motionEvent, 0);
        J7W j7w = this.A01;
        if (j7w == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0B(-616847539, iA05);
            throw illegalStateExceptionA0O;
        }
        if (motionEvent.getAction() == 0) {
            j7w.A03 = false;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(92879787, iA05);
        return zOnTouchEvent;
    }
}
