package p000X;

import com.facebook.messaging.communitymessaging.events.creation.EventCreationState;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class DL9 implements E9K {
    public final /* synthetic */ C25207BsK A00;

    public DL9(C25207BsK c25207BsK) {
        this.A00 = c25207BsK;
    }

    @Override // p000X.E9K
    public void BzZ(Calendar calendar) {
        D9H d9h = this.A00.A06.A00.A03;
        if (d9h == null) {
            C24750yX.A0O("eventCreationUiModel");
            throw C0RU.createAndThrow();
        }
        d9h.A03(EventCreationState.A00(d9h.A02(), null, null, null, null, null, null, null, null, calendar, 4063, false));
    }

    @Override // p000X.E9K
    public void Bza(Calendar calendar) {
        D9H d9h = this.A00.A06.A00.A03;
        if (d9h == null) {
            C24750yX.A0O("eventCreationUiModel");
            throw C0RU.createAndThrow();
        }
        d9h.A03(EventCreationState.A00(d9h.A02(), null, null, null, null, null, null, null, calendar, null, 4079, false));
    }
}
