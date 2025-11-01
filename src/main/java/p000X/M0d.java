package p000X;

import android.view.View;
import android.widget.LinearLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.SortedMap;

/* loaded from: classes9.dex */
public final class M0d extends FbLinearLayout {
    public SortedMap A00;

    public static final void A00(M0d m0d) {
        m0d.removeAllViews();
        Iterator it = m0d.A00.keySet().iterator();
        while (it.hasNext()) {
            it.next();
            View c46429M0a = new C46429M0a(AbstractC93734aB.A0B(m0d));
            LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
            layoutParamsA0X.gravity = 8388613;
            m0d.addView(c46429M0a, layoutParamsA0X);
        }
        A01(m0d);
    }

    public static final void A01(M0d m0d) {
        int childCount = m0d.getChildCount();
        SortedMap sortedMap = m0d.A00;
        int i = 0;
        Preconditions.checkState(AnonymousClass001.A1P(childCount, sortedMap.size()));
        Iterator it = sortedMap.keySet().iterator();
        while (it.hasNext()) {
            int i2 = i + 1;
            String strA0h = AnonymousClass001.A0h(it);
            View childAt = m0d.getChildAt(i);
            C24750yX.A0K(childAt, "null cannot be cast to non-null type com.facebook.debug.perfoverlay.PerfMetricRow");
            C46429M0a c46429M0a = (C46429M0a) childAt;
            String strA0M = AbstractC10760Rg.A0M(strA0h, ':');
            String strA0c = AnonymousClass001.A0c(strA0h, sortedMap);
            if (strA0c == null) {
                strA0c = "";
            }
            C24750yX.A0G(strA0M, 0);
            c46429M0a.A00.setText(strA0M);
            c46429M0a.A01.setText(strA0c);
            c46429M0a.setTag(strA0h);
            i = i2;
        }
    }
}
