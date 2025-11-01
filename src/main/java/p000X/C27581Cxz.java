package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.communitymessaging.events.extension.eventrsvp.viewdata.uimodel.EventRsvpState;

/* renamed from: X.Cxz */
/* loaded from: classes6.dex */
public final class C27581Cxz {
    public final C273418w A01 = AbstractC22354AkF.A0F();
    public final MutableLiveData A00 = AbstractC22352AkD.A0B(new EventRsvpState(CLH.A07, null, ""));

    public final EventRsvpState A00() {
        Object value = this.A00.getValue();
        if (value != null) {
            return (EventRsvpState) value;
        }
        throw AnonymousClass001.A0O();
    }

    public final void A01(EventRsvpState eventRsvpState) {
        C24750yX.A0G(eventRsvpState, 0);
        AbstractC22357AkI.A0G(this.A01).A00(this.A00, eventRsvpState);
    }
}
