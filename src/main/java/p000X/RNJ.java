package p000X;

import android.widget.TextView;
import com.facebook.orca.R;

/* loaded from: classes10.dex */
public final class RNJ implements Runnable {
    public static final String __redex_internal_original_name = "NoFaceTrackerChallenge$countdown$3";
    public final /* synthetic */ C53481QJg A00;

    public RNJ(C53481QJg c53481QJg) {
        this.A00 = c53481QJg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C53481QJg c53481QJg = this.A00;
        C39024Iew c39024Iew = c53481QJg.A03.B25().A00;
        TextView textView = c39024Iew.A04;
        C37236Hl2 c37236Hl2 = c39024Iew.A0B;
        TextView textView2 = c39024Iew.A06;
        if (textView2 == null) {
            str = "titleView";
        } else {
            TextView textView3 = c39024Iew.A05;
            if (textView3 != null) {
                if (textView != null && c37236Hl2 != null) {
                    textView.setVisibility(8);
                    c37236Hl2.setVisibility(0);
                    textView3.setVisibility(8);
                    textView2.setText(R.string._name_removed__res_0x7f140142);
                }
                C53481QJg.A00(c53481QJg);
                return;
            }
            str = "subtitleView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
