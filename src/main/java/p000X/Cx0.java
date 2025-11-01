package p000X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class Cx0 {
    public int A00;
    public View A01;
    public Function0 A02;
    public boolean A03;
    public final C0K4 A04 = C29684Dwd.A00(C0RG.A0C, this, 22);

    public final void A00(Function0 function0) {
        if (!this.A03) {
            function0.invoke();
            return;
        }
        View view = this.A01;
        if (view != null) {
            Context context = view.getContext();
            InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
            if (inputMethodManager != null) {
                AbstractC22359AkK.A1A(view, inputMethodManager);
            }
        }
        this.A02 = C29692Dwl.A00(this, function0, 26);
    }
}
