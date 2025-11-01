package p000X;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.audio.event.RequestPlaybackPlay;

/* renamed from: X.961 */
/* loaded from: classes5.dex */
public final class AnonymousClass961 implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f649$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public AnonymousClass961(int i, Object obj, Object obj2, Object obj3) {
        this.f649$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static void A00(MotionEvent motionEvent, C54003QlR c54003QlR, C8tL c8tL) {
        RectF rectFA00 = AbstractC204269ml.A00(c8tL.A02);
        if (rectFA00.contains(motionEvent.getRawX(), motionEvent.getRawY())) {
            C8tL.A00(c54003QlR, null, c8tL, (motionEvent.getRawX() - rectFA00.left) / rectFA00.width(), false);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Object obj;
        C207779tY c207779tY;
        if (this.f649$t != 0) {
            A2I a2i = (A2I) this.A02;
            if (a2i.A01 == null || motionEvent == null) {
                return false;
            }
            C8tL c8tL = (C8tL) this.A01;
            if (!c8tL.A01(motionEvent) || a2i.A04 == EnumC139026fD.A05) {
                return false;
            }
            if (motionEvent.getAction() == 1) {
                C54003QlR c54003QlR = a2i.A01;
                if (c54003QlR != null && !c54003QlR.A0E() && c54003QlR.A0D() && !c8tL.A00) {
                    A00(motionEvent, c54003QlR, c8tL);
                    return false;
                }
                if (c8tL.A00) {
                    return false;
                }
                if ((c54003QlR != null && c54003QlR.A0D() && !c54003QlR.A0E()) || (c207779tY = a2i.A03) == null) {
                    return false;
                }
                C41681s6 c41681s6 = c207779tY.A00;
                InterfaceC22236AiG interfaceC22236AiG = c207779tY.A01;
                C137236bs c137236bs = c207779tY.A03;
                C209579xs c209579xs = c207779tY.A02;
                interfaceC22236AiG.CKK();
                if (c137236bs != null) {
                    AbstractC167517se.A02(c137236bs, RequestPlaybackPlay.A03);
                }
                EnumC139026fD enumC139026fD = EnumC139026fD.A03;
                C9Q6.A06(c41681s6, c209579xs, enumC139026fD);
                C9Q6.A06(c41681s6, c209579xs, enumC139026fD);
                return false;
            }
            obj = this.A00;
        } else {
            C24750yX.A0G(motionEvent, 1);
            C1924195i c1924195i = (C1924195i) this.A02;
            C8tL c8tL2 = c1924195i.A0A;
            if (c8tL2 == null || !c8tL2.A01(motionEvent)) {
                return false;
            }
            if (motionEvent.getAction() == 1) {
                ViewParent parent = c1924195i.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                C54003QlR c54003QlR2 = c1924195i.A08;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                if (c54003QlR2 != null && !c54003QlR2.A0E() && c54003QlR2.A0D() && !c8tL2.A00) {
                    A00(motionEvent, c54003QlR2, c8tL2);
                    return false;
                }
                if (c8tL2.A00) {
                    return false;
                }
                if ((c54003QlR2 != null && c54003QlR2.A0D() && !c54003QlR2.A0E()) || !(c1924195i.A0P instanceof View) || c1924195i.A0D) {
                    return false;
                }
                C1924195i.A01(fbUserSession, c1924195i);
                return false;
            }
            obj = this.A01;
        }
        return ((GestureDetector) obj).onTouchEvent(motionEvent);
    }
}
