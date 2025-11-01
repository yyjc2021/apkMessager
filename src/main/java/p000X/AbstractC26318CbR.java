package p000X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.events.creation.EventCreationState;
import java.util.Calendar;

/* renamed from: X.CbR */
/* loaded from: classes6.dex */
public abstract class AbstractC26318CbR {
    public static final boolean A00(Context context, EventCreationState eventCreationState) {
        C24750yX.A0G(eventCreationState, 0);
        String str = eventCreationState.A03;
        C24750yX.A0G(str, 0);
        if (!AbstractC18130li.A0Q(str) && str.length() <= 100) {
            D5P d5p = (D5P) C272118f.A01(82490);
            Calendar calendar = eventCreationState.A08;
            Calendar calendar2 = eventCreationState.A06;
            C24750yX.A0G(calendar, 0);
            if (d5p.A02(context, calendar) == null && d5p.A03(context, calendar, calendar2) == null) {
                return true;
            }
        }
        return false;
    }
}
