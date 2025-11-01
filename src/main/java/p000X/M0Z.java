package p000X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.SortedMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M0Z extends FbLinearLayout {
    public SortedMap A00;

    public static final void A00(M0Z m0z) {
        m0z.removeAllViews();
        Iterator it = m0z.A00.keySet().iterator();
        while (it.hasNext()) {
            it.next();
            Context contextA0B = AbstractC93734aB.A0B(m0z);
            M0X m0x = new M0X(contextA0B, null, 0);
            View.inflate(contextA0B, C01932._name_removed__res_0x7f1e06e8, m0x);
            m0x.setOrientation(1);
            m0x.A00 = ECF.A0D(m0x, R.id._name_removed__res_0x7f0b13c2);
            m0x.A01 = ECF.A0D(m0x, R.id._name_removed__res_0x7f0b13c3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            m0z.addView(m0x, layoutParams);
        }
        int childCount = m0z.getChildCount();
        SortedMap sortedMap = m0z.A00;
        Preconditions.checkState(AnonymousClass001.A1P(childCount, sortedMap.size()));
        Iterator it2 = sortedMap.keySet().iterator();
        int i = 0;
        while (it2.hasNext()) {
            int i2 = i + 1;
            String strA0h = AnonymousClass001.A0h(it2);
            View childAt = m0z.getChildAt(i);
            C24750yX.A0K(childAt, "null cannot be cast to non-null type com.facebook.debug.saddataoverlay.SadDataColumn");
            M0X m0x2 = (M0X) childAt;
            C24750yX.A0F(strA0h);
            int iA03 = C18P.A03(C18N.A0m(strA0h, sortedMap));
            C24750yX.A0G(strA0h, 0);
            m0x2.A00.setText(strA0h);
            int iMax = Math.max(Math.min(iA03, 99), 0);
            m0x2.A01.setText(iMax < 10 ? AbstractC10760Rg.A08('0', iMax) : String.valueOf(iMax));
            m0x2.setTag(strA0h);
            i = i2;
        }
    }
}
