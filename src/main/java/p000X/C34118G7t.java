package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;

/* renamed from: X.G7t */
/* loaded from: classes7.dex */
public final class C34118G7t {
    public InterfaceC36348HOz A00;

    public final void A00(Context context, C0X0 c0x0) {
        Resources resources = context.getResources();
        C1518378o c1518378o = new C1518378o();
        c1518378o.A00 = 2132031632;
        GSX gsxA01 = GSX.A01();
        gsxA01.A02 = 0;
        gsxA01.A03 = 2132031630;
        gsxA01.A06 = "report to admins";
        ECI.A1P(gsxA01, c1518378o);
        GSX gsxA02 = GSX.A02(1);
        gsxA02.A05 = AbstractC93744aC.A0l(resources, ECG.A0w(resources), 2132031631);
        gsxA02.A06 = "report to Facebook";
        ECI.A1P(gsxA02, c1518378o);
        MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
        menuDialogFragmentA06.A02 = new C35099GkZ(this, 1);
        menuDialogFragmentA06.A0x(c0x0, "FeedbackAndReportToGroupAdminHandler");
    }
}
