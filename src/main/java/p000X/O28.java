package p000X;

import android.os.Bundle;
import com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity;

/* loaded from: classes9.dex */
public final class O28 implements C4H9 {
    public final /* synthetic */ CalendarExportUpsellActivity A00;

    public O28(CalendarExportUpsellActivity calendarExportUpsellActivity) {
        this.A00 = calendarExportUpsellActivity;
    }

    @Override // p000X.C44r
    public void BxP(Bundle bundle) {
        CalendarExportUpsellActivity calendarExportUpsellActivity = this.A00;
        calendarExportUpsellActivity.A06.A09(calendarExportUpsellActivity.A0H);
        calendarExportUpsellActivity.A06.A05().A05(new O2M(this));
    }

    @Override // p000X.C44r
    public void Bxf(int i) {
    }
}
