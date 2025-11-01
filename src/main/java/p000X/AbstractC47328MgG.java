package p000X;

import android.R;
import android.widget.EditText;

/* renamed from: X.MgG */
/* loaded from: classes9.dex */
public abstract class AbstractC47328MgG {
    public static void A00(EditText editText, C48719NNc c48719NNc, boolean z) {
        int iA04;
        int iA07;
        int[][] iArr = {new int[]{R.attr.state_focused}, new int[]{R.attr.state_enabled}};
        if (z) {
            iA04 = c48719NNc.A06();
            iA07 = c48719NNc.A06();
        } else {
            iA04 = c48719NNc.A04();
            iA07 = c48719NNc.A07();
        }
        editText.setBackgroundTintList(AbstractC36438HSt.A0O(iArr, iA04, iA07));
    }
}
