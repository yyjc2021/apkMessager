package p000X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes9.dex */
public final class OEY implements Runnable {
    public static final String __redex_internal_original_name = "OsKeyboardController$showKeyboardWithDelay$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ NG9 A03;

    public OEY(View view, NG9 ng9, int i, long j) {
        this.A02 = view;
        this.A03 = ng9;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0A1 c0a1A00;
        View view = this.A02;
        NG9 ng9 = this.A03;
        Context context = ng9.A00;
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        C24750yX.A0K(systemService, AbstractC22351AkC.A00(3));
        ((InputMethodManager) systemService).showSoftInput(view, 1);
        View view2 = ng9.A02;
        if (view2 != null && (c0a1A00 = AbstractC09630Lu.A00(view2)) != null) {
            boolean zA0J = c0a1A00.A00.A0J(8);
            if (Boolean.valueOf(zA0J) != null && zA0J) {
                return;
            }
        }
        int i = this.A00;
        if (i > 0) {
            long j = this.A01;
            view.postDelayed(new OEY(view, ng9, i - 1, j), j);
        }
    }
}
