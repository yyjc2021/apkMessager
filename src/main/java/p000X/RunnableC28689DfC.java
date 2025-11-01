package p000X;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* renamed from: X.DfC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28689DfC implements Runnable {
    public static final String __redex_internal_original_name = "MSGNoviDatePickerComponentBinderUtils$3";
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C118825ig A01;

    public RunnableC28689DfC(EditText editText, C118825ig c118825ig) {
        this.A01 = c118825ig;
        this.A00 = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.A01.A00.getSystemService("input_method");
        if (inputMethodManager != null) {
            AbstractC22359AkK.A1A(this.A00, inputMethodManager);
        }
    }
}
