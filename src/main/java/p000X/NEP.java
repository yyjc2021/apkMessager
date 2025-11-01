package p000X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.common.activitycleaner.ActivityStackManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class NEP {
    public static final NEP A00 = new NEP();

    public final void A00(int i) {
        C18P.A0v();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        String strBGD = mobileConfigUnsafeContext.BGD(72904943840985506L);
        if (AbstractC44810L6p.A01(strBGD) != 0) {
            List listA0w = C18O.A0w(strBGD, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = listA0w.iterator();
            while (it.hasNext()) {
                Integer numA0e = AbstractC18180ln.A0e(AbstractC93744aC.A0r(AnonymousClass001.A0h(it)));
                if (numA0e != null) {
                    arrayListA0t.add(numA0e);
                }
            }
            if (!arrayListA0t.contains(Integer.valueOf(i))) {
                return;
            }
        }
        Activity activityA00 = ((ActivityStackManager) C272118f.A01(16698)).A00();
        ArrayList arrayListA00 = new N0C().A00();
        View viewA00 = (arrayListA00 == null || arrayListA00.size() <= 1) ? AbstractC47007Maa.A00(activityA00) : ((MQQ) AbstractC12100Xa.A0W(arrayListA00)).A00;
        if (viewA00 == null || !(viewA00 instanceof ViewGroup)) {
            return;
        }
        float fAkJ = (float) mobileConfigUnsafeContext.AkJ(73186418817761553L);
        TextView textView = new TextView(activityA00);
        textView.setBackgroundColor(-16776961);
        textView.setAlpha(fAkJ);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        textView.setText("TTRC MARKER END");
        textView.setTextSize(12.0f);
        textView.setTextColor(-1);
        if (!C24750yX.areEqual(AbstractC36437HSs.A15(), Thread.currentThread())) {
            AnonymousClass001.A09().post(new OA1(viewA00, textView));
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewA00;
        viewGroup.addView(textView);
        viewGroup.postDelayed(new OA2(viewGroup, textView), 2000L);
    }
}
