package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes9.dex */
public abstract class N6Y {
    public static final void A00(View view) {
        Context context;
        if (view == null || (context = view.getContext()) == null) {
            return;
        }
        InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(context);
        IBinder windowToken = view.getWindowToken();
        if (windowToken != null) {
            inputMethodManagerA07.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public static final void A01(View view) {
        Context context;
        if (view == null || (context = view.getContext()) == null) {
            return;
        }
        Configuration configurationA0A = AbstractC165617oR.A0A(context);
        InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(context);
        if (configurationA0A.keyboard == 1 || configurationA0A.hardKeyboardHidden != 1) {
            inputMethodManagerA07.showSoftInput(view, 2);
        }
    }
}
