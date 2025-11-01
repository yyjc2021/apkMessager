package p000X;

import com.facebook.messaging.locationsharing.dialog.LocationSharingReminderEditTimeDialogFragment;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class H5T implements InterfaceC44343Kv4 {
    public final /* synthetic */ C5Z2 A00;
    public final /* synthetic */ LocationSharingReminderEditTimeDialogFragment A01;

    public H5T(C5Z2 c5z2, LocationSharingReminderEditTimeDialogFragment locationSharingReminderEditTimeDialogFragment) {
        this.A01 = locationSharingReminderEditTimeDialogFragment;
        this.A00 = c5z2;
    }

    @Override // p000X.InterfaceC44343Kv4
    public final void BzY(Calendar calendar) {
        C5Z2 c5z2;
        int i;
        int i2;
        C24750yX.A0G(calendar, 0);
        long timeInMillis = calendar.getTimeInMillis();
        LocationSharingReminderEditTimeDialogFragment locationSharingReminderEditTimeDialogFragment = this.A01;
        C0M4 c0m4 = locationSharingReminderEditTimeDialogFragment.A03.A00;
        if (timeInMillis > C18P.A0F(c0m4) + 31536000000L) {
            c5z2 = this.A00;
            C273418w.A0G(locationSharingReminderEditTimeDialogFragment.A05);
            i = 2132030565;
            i2 = 2132034637;
        } else {
            if (timeInMillis > C18P.A0F(c0m4)) {
                Calendar calendar2 = locationSharingReminderEditTimeDialogFragment.A01;
                if (calendar2 != null) {
                    calendar2.setTimeInMillis(timeInMillis);
                    C33857Fx0 c33857Fx0 = locationSharingReminderEditTimeDialogFragment.A00;
                    C24750yX.A0F(c33857Fx0);
                    Calendar calendar3 = locationSharingReminderEditTimeDialogFragment.A01;
                    if (calendar3 != null) {
                        F2l f2l = c33857Fx0.A00.A00;
                        if (f2l.A08.getTimeInMillis() != calendar3.getTimeInMillis()) {
                            f2l.A08.setTimeInMillis(calendar3.getTimeInMillis());
                            f2l.A00 = f2l.A08.getTimeInMillis();
                            f2l.A1Z();
                            return;
                        }
                        return;
                    }
                }
                C24750yX.A0O("potentialTime");
                throw C0RU.createAndThrow();
            }
            c5z2 = this.A00;
            i = 2132030567;
            AbstractC165607oQ.A0I(locationSharingReminderEditTimeDialogFragment.A05).get();
            i2 = 2132030566;
        }
        C125865w9 c125865w9 = (C125865w9) C273418w.A0D(locationSharingReminderEditTimeDialogFragment.A04);
        GD1 gd1A00 = GRP.A00(c5z2);
        gd1A00.A01(i);
        gd1A00.A00(i2);
        gd1A00.A02 = DialogInterfaceOnClickListenerC34469GTy.A00;
        GRP.A01(gd1A00, c125865w9);
    }
}
