package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Avt */
/* loaded from: classes6.dex */
public final class C23040Avt extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ C23348B4t A00;

    public C23040Avt(C23348B4t c23348B4t) {
        this.A00 = c23348B4t;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C23348B4t c23348B4t = this.A00;
        View view = c23348B4t.mView;
        if (view == null) {
            return true;
        }
        C23348B4t.A01(c23348B4t);
        C273418w.A0G(c23348B4t.A09);
        C18P.A0L(c23348B4t);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        if (interfaceC875145mA00.Baj()) {
            interfaceC875145mA00.Coh("message_search_scrim_screen_fragment_content_tag");
        }
        View view2 = c23348B4t.mView;
        if (view2 == null) {
            return true;
        }
        AbstractC22359AkK.A1A(view2, AbstractC22361AkM.A07(c23348B4t.requireContext()));
        view2.requestFocus();
        return true;
    }
}
