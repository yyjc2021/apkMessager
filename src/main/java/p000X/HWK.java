package p000X;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class HWK implements View.OnTouchListener {
    public static final C865641e A0A = C865641e.A02(10.0d, 20.0d);
    public Rect A01;
    public GestureDetector A02;
    public View A03;
    public InterfaceC44218Kt0 A04;
    public C113475Ty A05;
    public InterfaceC164477mF A06;
    public boolean A07;
    public final C113465Tw A09 = (C113465Tw) AbstractC272018e.A05(49282);
    public float A00 = 0.95f;
    public final View.OnAttachStateChangeListener A08 = new HUB(this, 3);

    public void A00(View view, InterfaceC44218Kt0 interfaceC44218Kt0) {
        boolean zA1T = AnonymousClass001.A1T(this.A03);
        if (!zA1T) {
            Preconditions.checkArgument(zA1T, "Bouncy listener should only be attached once");
        } else if (view != null) {
            this.A03 = view;
            if (interfaceC44218Kt0 != null) {
                this.A04 = interfaceC44218Kt0;
                this.A00 = 0.95f;
                this.A01 = AbstractC36435HSq.A0Y();
                C113475Ty c113475Ty = new C113475Ty(this.A09);
                c113475Ty.A09(A0A);
                c113475Ty.A03();
                c113475Ty.A02();
                this.A05 = c113475Ty;
                this.A06 = new HWL(this);
                this.A02 = new GestureDetector(this.A03.getContext(), new C37216HkY(this, 2));
                if (this.A03.getWindowToken() != null) {
                    this.A05.A0A(this.A06);
                }
                this.A03.addOnAttachStateChangeListener(this.A08);
                this.A03.setOnTouchListener(this);
                return;
            }
            Preconditions.checkNotNull(interfaceC44218Kt0);
        } else {
            Preconditions.checkNotNull(view);
        }
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Rect rect = this.A01;
        Preconditions.checkNotNull(rect);
        View view2 = this.A03;
        Preconditions.checkNotNull(view2);
        rect.set(0, 0, view2.getWidth(), this.A03.getHeight());
        boolean zA1R = C18P.A1R(this.A01, motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        C113475Ty c113475Ty = this.A05;
                        Preconditions.checkNotNull(c113475Ty);
                        c113475Ty.A05 = false;
                        c113475Ty.A04();
                        GestureDetector gestureDetector = this.A02;
                        Preconditions.checkNotNull(gestureDetector);
                        gestureDetector.onTouchEvent(motionEvent);
                    }
                } else if (!zA1R) {
                    C113475Ty c113475Ty2 = this.A05;
                    Preconditions.checkNotNull(c113475Ty2);
                    c113475Ty2.A05 = false;
                    c113475Ty2.A04();
                    return false;
                }
            } else if (zA1R) {
                GestureDetector gestureDetector2 = this.A02;
                Preconditions.checkNotNull(gestureDetector2);
                gestureDetector2.onTouchEvent(motionEvent);
                boolean z = this.A07;
                C113475Ty c113475Ty3 = this.A05;
                Preconditions.checkNotNull(c113475Ty3);
                c113475Ty3.A05 = false;
                if (z) {
                    c113475Ty3.A04();
                    return true;
                }
                c113475Ty3.A04();
                InterfaceC44218Kt0 interfaceC44218Kt0 = this.A04;
                Preconditions.checkNotNull(interfaceC44218Kt0);
                interfaceC44218Kt0.onClick(this.A03);
                return true;
            }
            return false;
        }
        this.A07 = false;
        C113475Ty c113475Ty4 = this.A05;
        Preconditions.checkNotNull(c113475Ty4);
        c113475Ty4.A05 = true;
        c113475Ty4.A07(this.A00);
        GestureDetector gestureDetector3 = this.A02;
        Preconditions.checkNotNull(gestureDetector3);
        gestureDetector3.onTouchEvent(motionEvent);
        return true;
    }
}
