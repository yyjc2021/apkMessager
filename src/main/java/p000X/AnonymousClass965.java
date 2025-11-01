package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.965, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass965 extends AnonymousClass947 {
    public final Message A00;
    public final InterfaceC22325Ajm A01;
    public final C181488gO A02;

    public AnonymousClass965(Message message, InterfaceC22325Ajm interfaceC22325Ajm, C181488gO c181488gO) {
        this.A01 = interfaceC22325Ajm;
        this.A00 = message;
        this.A02 = c181488gO;
    }

    @Override // p000X.AnonymousClass947, p000X.AbstractViewOnTouchListenerC187858sh
    public void A00(View view, MotionEvent motionEvent) {
        Message message;
        super.A00(view, motionEvent);
        InterfaceC22325Ajm interfaceC22325Ajm = this.A01;
        if (interfaceC22325Ajm != null) {
            InterfaceC22329Ajq interfaceC22329AjqAue = this.A02;
            if (interfaceC22329AjqAue == null && ((message = this.A00) == null || (interfaceC22329AjqAue = interfaceC22325Ajm.Aue(message)) == null)) {
                return;
            }
            interfaceC22325Ajm.CDR(motionEvent, view, interfaceC22329AjqAue);
        }
    }
}
