package p000X;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.facebook.resources.compat.RedexResourcesCompat;

/* renamed from: X.Hmx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37305Hmx extends FrameLayout {
    public int A00;
    public Animator.AnimatorListener A01;
    public Animator.AnimatorListener A02;
    public Handler A03;
    public GestureDetector A04;
    public InterfaceC44243KtP A05;
    public InterfaceC44244KtQ A06;
    public Integer A07;
    public Integer A08;
    public Runnable A09;
    public boolean A0A;
    public boolean A0B;

    public static final int A00(Context context) {
        int identifier = RedexResourcesCompat.getIdentifier(context.getResources(), C18M.A00(101), "dimen", "android");
        if (identifier > 0) {
            return AbstractC36437HSs.A09(context, identifier);
        }
        return 0;
    }

    public static final void A01(C37305Hmx c37305Hmx) {
        if (c37305Hmx.A00 != 0) {
            Handler handler = c37305Hmx.A03;
            if (handler == null) {
                handler = new Handler();
                c37305Hmx.A03 = handler;
            }
            Runnable runnable = c37305Hmx.A09;
            handler.removeCallbacks(runnable);
            Handler handler2 = c37305Hmx.A03;
            if (handler2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            handler2.postDelayed(runnable, c37305Hmx.A00);
        }
    }

    private final boolean A02() {
        if (!this.A0A) {
            if (getTranslationY() <= AbstractC36435HSq.A01(getHeight())) {
                A04(null, JCN.A00(this.A07));
                return true;
            }
            A03(JCN.A00(this.A08));
        }
        return true;
    }

    public final void A03(int i) {
        if (getContext() != null && isAttachedToWindow()) {
            animate().setDuration(i).translationY(getHeight() + A00(r3)).setInterpolator(EnumC39907Iwq.A03.value).alpha(0.0f).setListener(this.A01);
            return;
        }
        InterfaceC44243KtP interfaceC44243KtP = this.A05;
        if (interfaceC44243KtP != null) {
            interfaceC44243KtP.C18();
        }
    }

    public final void A04(Animator.AnimatorListener animatorListener, int i) {
        animate().setDuration(i).translationY(0.0f).setInterpolator(EnumC39907Iwq.A02.value).alpha(1.0f).setListener(animatorListener);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        int action = motionEvent.getAction();
        if (action == 0) {
            Handler handler = this.A03;
            if (handler != null) {
                handler.removeCallbacks(this.A09);
            }
        } else if (action == 1 || action == 3) {
            A01(this);
            A02();
        }
        return this.A04.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zA02;
        int i;
        int iA05 = C0DX.A05(1009828243);
        C24750yX.A0G(motionEvent, 0);
        boolean zOnTouchEvent = this.A04.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A0A = false;
            C0DX.A0B(-2109900857, iA05);
            return true;
        }
        if (action == 1 || action == 3) {
            A01(this);
            zA02 = A02();
            i = -566536513;
        } else {
            zA02 = zOnTouchEvent || super.onTouchEvent(motionEvent);
            i = -1298432180;
        }
        C0DX.A0B(i, iA05);
        return zA02;
    }
}
