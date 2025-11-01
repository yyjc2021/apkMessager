package p000X;

import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes6.dex */
public final class CHP extends TextInputLayout {
    public View.OnFocusChangeListener A00;

    @Override // android.view.View
    public View.OnFocusChangeListener getOnFocusChangeListener() {
        return this.A00;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        EditText editText = this.A0V;
        if (editText != null) {
            editText.setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.A00 = onFocusChangeListener;
        EditText editText = this.A0V;
        if (editText != null) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
    }
}
