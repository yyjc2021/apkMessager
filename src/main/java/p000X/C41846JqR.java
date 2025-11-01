package p000X;

import android.text.Layout;
import android.widget.AutoCompleteTextView;

/* renamed from: X.JqR */
/* loaded from: classes8.dex */
public final class C41846JqR {
    public static final int A01 = AbstractC36436HSr.A05(AbstractC22356AkH.A0D().density, 10.0f);
    public final C0M4 A00 = AbstractC93744aC.A0G();

    public static int A00(AutoCompleteTextView autoCompleteTextView) {
        Layout layout = autoCompleteTextView.getLayout();
        if (layout == null) {
            return 0;
        }
        int lineForOffset = layout.getLineForOffset(autoCompleteTextView.getSelectionStart());
        return layout.getLineBaseline(lineForOffset) + layout.getLineAscent(lineForOffset);
    }
}
