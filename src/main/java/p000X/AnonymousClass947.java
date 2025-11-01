package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.947 */
/* loaded from: classes5.dex */
public abstract class AnonymousClass947 extends AbstractViewOnTouchListenerC187858sh {
    public float A00;
    public float A01;
    public GestureDetector A02;
    public View A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.AbstractViewOnTouchListenerC187858sh
    public void A00(View view, MotionEvent motionEvent) {
        this.A00 = motionEvent.getRawX();
        this.A01 = motionEvent.getRawY();
        this.A05 = true;
        A03(view);
    }

    public void A01(MotionEvent motionEvent) {
        InterfaceC21990Adn interfaceC21990Adn = this instanceof AnonymousClass965 ? ((AnonymousClass965) this).A01 : ((C179458c5) this).A01;
        if (interfaceC21990Adn != null) {
            interfaceC21990Adn.AVa(motionEvent);
        }
    }

    public void A02(MotionEvent motionEvent) {
        Message message;
        if (this instanceof C179458c5) {
            C179458c5 c179458c5 = (C179458c5) this;
            InterfaceC22326Ajn interfaceC22326Ajn = c179458c5.A01;
            if (interfaceC22326Ajn != null) {
                C181488gO c181488gO = c179458c5.A03;
                if (c181488gO == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC22326Ajn.C1S(c181488gO);
                return;
            }
            return;
        }
        AnonymousClass965 anonymousClass965 = (AnonymousClass965) this;
        InterfaceC22325Ajm interfaceC22325Ajm = anonymousClass965.A01;
        if (interfaceC22325Ajm != null) {
            InterfaceC22329Ajq interfaceC22329AjqAue = anonymousClass965.A02;
            if (interfaceC22329AjqAue == null && ((message = anonymousClass965.A00) == null || (interfaceC22329AjqAue = interfaceC22325Ajm.Aue(message)) == null)) {
                return;
            }
            interfaceC22325Ajm.C1S(interfaceC22329AjqAue);
        }
    }

    public void A03(View view) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    public void A04(View view) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.Ajn] */
    public void A05(View view, MotionEvent motionEvent) {
        C181488gO c181488gO;
        InterfaceC22325Ajm interfaceC22325Ajm;
        if (this instanceof C179458c5) {
            C179458c5 c179458c5 = (C179458c5) this;
            InterfaceC21999Adw interfaceC21999Adw = c179458c5.A02;
            if (interfaceC21999Adw != null) {
                C181488gO c181488gO2 = c179458c5.A03;
                C0CO.A02(c181488gO2);
                C24750yX.A0C(c181488gO2);
                interfaceC21999Adw.Buw(c181488gO2);
                return;
            }
            ?? r2 = c179458c5.A01;
            if (r2 == 0) {
                return;
            }
            c181488gO = c179458c5.A03;
            interfaceC22325Ajm = r2;
            if (c181488gO == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            AnonymousClass965 anonymousClass965 = (AnonymousClass965) this;
            InterfaceC22325Ajm interfaceC22325Ajm2 = anonymousClass965.A01;
            if (interfaceC22325Ajm2 == null) {
                return;
            }
            InterfaceC22030AeS interfaceC22030AeSAue = anonymousClass965.A02;
            if (interfaceC22030AeSAue == null) {
                Message message = anonymousClass965.A00;
                interfaceC22030AeSAue = message != null ? interfaceC22325Ajm2.Aue(message) : null;
            }
            if (!(interfaceC22030AeSAue instanceof C181488gO)) {
                return;
            }
            c181488gO = (C181488gO) interfaceC22030AeSAue;
            interfaceC22325Ajm = interfaceC22325Ajm2;
            if (c181488gO == null) {
                return;
            }
        }
        interfaceC22325Ajm.Buu(motionEvent, view, c181488gO);
    }

    public boolean A06() {
        if (this instanceof C179458c5) {
            return ((C179458c5) this).A04;
        }
        return true;
    }

    @Override // p000X.AbstractViewOnTouchListenerC187858sh, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zOnTouch;
        boolean zA0Q = C24750yX.A0Q(0, view, motionEvent);
        this.A03 = view;
        GestureDetector gestureDetector = this.A02;
        if (gestureDetector == null) {
            gestureDetector = new GestureDetector(view.getContext(), new C37216HkY(this, 8));
        }
        this.A02 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        if (gestureDetector.onTouchEvent(motionEvent)) {
            return zA0Q;
        }
        if (this.A04) {
            A01(motionEvent);
            zOnTouch = false;
        } else {
            if (this.A05) {
                int iA00 = C0CS.A00(AbstractC93734aB.A0B(view), 20.0f);
                if (motionEvent.getAction() == 2) {
                    float fA01 = AbstractC165607oQ.A01(motionEvent.getRawX(), this.A00);
                    float fA012 = AbstractC165607oQ.A01(motionEvent.getRawY(), this.A01);
                    float f = iA00;
                    if (fA01 > f || fA012 > f) {
                        this.A04 = zA0Q;
                    }
                }
            }
            zOnTouch = super.onTouch(view, motionEvent);
        }
        if (motionEvent.getAction() == zA0Q || motionEvent.getAction() == 3) {
            this.A04 = false;
            A04(view);
            this.A05 = false;
        }
        return zOnTouch;
    }
}
