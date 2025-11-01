package p000X;

import android.app.Activity;
import android.content.Context;
import java.util.Set;

/* renamed from: X.EKd */
/* loaded from: classes7.dex */
public final class C30371EKd {
    public boolean A00;
    public final Set A03 = AnonymousClass001.A0x();
    public final C273418w A02 = C273518x.A00(67301);
    public boolean A01 = true;

    public final IFC A00(Context context) {
        C24750yX.A0G(context, 0);
        C0M4 c0m4 = this.A02.A00;
        int iA07 = ((HTD) c0m4.get()).A07();
        Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
        return new IFC(iA07, ((activity == null || activity.getWindow() == null || (activity.getWindow().getAttributes().flags & 134217728) != 134217728) && this.A01) ? ((HTD) c0m4.get()).A05() : ((HTD) c0m4.get()).A03(), 0);
    }

    public final void A01(Context context, InterfaceC36298HMz interfaceC36298HMz) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC36298HMz, context);
        if (!this.A00) {
            this.A00 = zA0Q;
            Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
            if (activity != null && activity.getWindow() != null) {
                activity.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC34513Gal(this, 0));
            }
        }
        this.A03.add(interfaceC36298HMz);
    }
}
