package p000X;

import com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity;
import com.google.android.gms.common.api.Status;

/* loaded from: classes9.dex */
public final class O2M implements OVH {
    public final /* synthetic */ O28 A00;

    public O2M(O28 o28) {
        this.A00 = o28;
    }

    @Override // p000X.OVH
    public /* bridge */ /* synthetic */ void CQO(C4JL c4jl) {
        if (((Status) c4jl).A00 <= 0) {
            CalendarExportUpsellActivity calendarExportUpsellActivity = this.A00.A00;
            C10E c10eA0n = AbstractC44812L6r.A0n(calendarExportUpsellActivity.A0F);
            L7H l7h = calendarExportUpsellActivity.A06;
            c10eA0n.A0A(calendarExportUpsellActivity, NKI.A00(l7h.A02(), ((C46495M8k) l7h.A04(AbstractC47624MlT.A01)).A00), 1);
        }
    }
}
