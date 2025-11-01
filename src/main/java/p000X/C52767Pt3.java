package p000X;

import android.widget.TextView;
import com.facebook.orca.R;
import java.util.List;

/* renamed from: X.Pt3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52767Pt3 {
    public C39024Iew A00;
    public List A01;
    public boolean A02;

    public void A00() {
        String str;
        C39024Iew c39024Iew = this.A00;
        TextView textView = c39024Iew.A04;
        C37236Hl2 c37236Hl2 = c39024Iew.A0B;
        TextView textView2 = c39024Iew.A06;
        if (textView2 == null) {
            str = "titleView";
        } else {
            TextView textView3 = c39024Iew.A05;
            if (textView3 != null) {
                if (textView == null || c37236Hl2 == null) {
                    return;
                }
                textView.setVisibility(0);
                c37236Hl2.setVisibility(8);
                textView3.setVisibility(0);
                textView2.setText(R.string._name_removed__res_0x7f14015f);
                textView3.setText(R.string._name_removed__res_0x7f14013e);
                return;
            }
            str = "subtitleView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
