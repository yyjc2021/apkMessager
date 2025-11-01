package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.login.p006ui.GenericFirstPartySsoViewGroup;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;

/* loaded from: classes9.dex */
public abstract class MWJ {
    public void A00() {
        if (this instanceof C46457M2o) {
            C46457M2o c46457M2o = (C46457M2o) this;
            if (c46457M2o.f2786$t == 0) {
                GenericFirstPartySsoViewGroup.access$100((GenericFirstPartySsoViewGroup) c46457M2o.A00);
                throw C0RU.createAndThrow();
            }
            return;
        }
        M2n m2n = (M2n) this;
        Context context = m2n.A00.getContext();
        if (context != null) {
            BugReportFragment bugReportFragment = m2n.A01;
            if (bugReportFragment.A09 == null || ((GSD) bugReportFragment.A0N.get()).A05(context, bugReportFragment.A09)) {
                return;
            }
            Intent intentA0D = AbstractC93734aB.A0D(C0C4.A04(bugReportFragment.A09));
            boolean zBooleanValue = bugReportFragment.A08.booleanValue();
            C06I c06iA10 = AbstractC36435HSq.A10(bugReportFragment.A0Q);
            (zBooleanValue ? c06iA10.A06() : c06iA10.A03()).A0B(context, intentA0D);
        }
    }
}
