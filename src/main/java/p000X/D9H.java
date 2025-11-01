package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.communitymessaging.events.creation.EventCreationState;
import com.facebook.messaging.location.model.NearbyPlace;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class D9H {
    public final MutableLiveData A00;
    public final C273418w A01 = AbstractC22354AkF.A0F();

    public D9H() {
        Calendar calendarA00 = D5P.A00((D5P) C271818c.A00(82490).get());
        calendarA00.add(12, 60 - calendarA00.get(12));
        this.A00 = AbstractC22352AkD.A0B(new EventCreationState(null, C0RG.A00, "", null, "", calendarA00, null, null, null, true, true, false));
    }

    public static EventCreationState A00(B4N b4n) {
        return b4n.A1X().A02();
    }

    public static final void A01(D9H d9h, NearbyPlace nearbyPlace, String str) {
        d9h.A03(EventCreationState.A00(d9h.A02(), nearbyPlace, null, null, str, null, null, null, null, null, 3903, false));
    }

    public final EventCreationState A02() {
        Object value = this.A00.getValue();
        if (value != null) {
            return (EventCreationState) value;
        }
        throw AnonymousClass001.A0O();
    }

    public final void A03(EventCreationState eventCreationState) {
        C24750yX.A0G(eventCreationState, 0);
        AbstractC22357AkI.A0G(this.A01).A00(this.A00, eventCreationState);
    }

    public void A04(String str) {
        C24750yX.A0G(str, 0);
        A03(EventCreationState.A00(A02(), null, null, null, null, str, null, null, null, null, 2047, false));
    }

    public void A05(String str) {
        A03(EventCreationState.A00(A02(), null, null, str, null, null, null, null, null, null, 4094, false));
    }

    public void A06(Calendar calendar) {
        A03(EventCreationState.A00(A02(), null, C0RG.A00 == A02().A01 ? C0RG.A01 : A02().A01, null, null, null, calendar, null, null, null, 4085, false));
    }

    public void A07(boolean z) {
        A03(EventCreationState.A00(A02(), null, null, null, null, null, null, null, null, null, 3071, z));
    }
}
