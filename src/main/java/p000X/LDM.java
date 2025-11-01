package p000X;

import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bloks.foa.screen.tracker.ActivityLifecycleTracker;

/* loaded from: classes9.dex */
public final class LDM extends LDI {
    public final /* synthetic */ LDJ A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LDM(LDJ ldj) {
        super(ldj.A02, ldj.A03, new LDK(ldj, 1), ldj.A01);
        this.A00 = ldj;
    }

    @Override // p000X.AbstractC12040Wu
    public void A04(Bundle bundle, Fragment fragment) {
        LDJ ldj = this.A00;
        if (fragment.equals(ldj.A02)) {
            bundle.putInt("key_bloks_navigation_tracker_backstack_size", ldj.A01);
            Integer num = ldj.A07;
            if (num != null) {
                bundle.putInt("key_bloks_navigation_tracker_parent_backstack_size", num.intValue());
            }
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A09(Fragment fragment) {
        LDJ ldj = this.A00;
        Fragment fragment2 = ldj.A02;
        if (fragment.equals(fragment2)) {
            ActivityLifecycleTracker activityLifecycleTracker = ldj.A04;
            if (activityLifecycleTracker != null && !activityLifecycleTracker.A00) {
                activityLifecycleTracker.A00 = true;
                Application application = activityLifecycleTracker.A01.getApplication();
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(activityLifecycleTracker);
                }
            }
            LDI ldi = ldj.A05;
            if (ldi != null && !ldi.A00) {
                ldi.A00 = true;
                C0X0 c0x0 = ldi.A04;
                c0x0.A1I(ldi, false);
                c0x0.A1J(ldi);
            }
            if (C24750yX.areEqual(AbstractC44813L6s.A0W(ldj.A03), fragment2)) {
                LDJ.A00(ldj, LDR.A02);
            }
        }
    }

    @Override // p000X.LDI, p000X.AbstractC12040Wu
    public void A0C(Fragment fragment, C0X0 c0x0) {
        C24750yX.A0I(c0x0, fragment);
        super.A0C(fragment, c0x0);
        LDJ ldj = this.A00;
        if (fragment.equals(ldj.A02)) {
            LDM ldm = ldj.A06;
            if (((LDI) ldm).A00) {
                ((LDI) ldm).A00 = false;
                C0X0 c0x02 = ldm.A04;
                c0x02.A1H(ldm);
                c0x02.A0A.remove(ldm);
            }
            ActivityLifecycleTracker activityLifecycleTracker = ldj.A04;
            if (activityLifecycleTracker != null && activityLifecycleTracker.A00) {
                activityLifecycleTracker.A00 = false;
                Application application = activityLifecycleTracker.A01.getApplication();
                if (application != null) {
                    application.unregisterActivityLifecycleCallbacks(activityLifecycleTracker);
                }
            }
            LDI ldi = ldj.A05;
            if (ldi == null || !ldi.A00) {
                return;
            }
            ldi.A00 = false;
            C0X0 c0x03 = ldi.A04;
            c0x03.A1H(ldi);
            c0x03.A0A.remove(ldi);
        }
    }
}
