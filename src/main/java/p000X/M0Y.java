package p000X;

import android.view.View;
import android.widget.TextView;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.SortedMap;

/* loaded from: classes9.dex */
public final class M0Y extends FbLinearLayout {
    public SortedMap A00;

    public static final void A00(M0Y m0y) {
        int childCount = m0y.getChildCount();
        SortedMap sortedMap = m0y.A00;
        int i = 0;
        Preconditions.checkState(AnonymousClass001.A1P(childCount, sortedMap.size()));
        Iterator it = sortedMap.keySet().iterator();
        while (it.hasNext()) {
            int i2 = i + 1;
            String strA0h = AnonymousClass001.A0h(it);
            View childAt = m0y.getChildAt(i);
            C24750yX.A0K(childAt, "null cannot be cast to non-null type com.facebook.debug.connectionoverlay.NetworkTypeRow");
            C46430M0b c46430M0b = (C46430M0b) childAt;
            String strA0M = AbstractC10760Rg.A0M(strA0h, ':');
            String strA0c = AnonymousClass001.A0c(strA0h, sortedMap);
            if (strA0c == null) {
                strA0c = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            C24750yX.A0G(strA0M, 0);
            TextView textView = c46430M0b.A00;
            textView.setText(strA0M);
            textView.setTextColor(AbstractC22353AkE.A03(c46430M0b.getContext(), EnumC41571rt.A05));
            c46430M0b.A00(strA0c);
            c46430M0b.setTag(strA0h);
            i = i2;
        }
    }
}
