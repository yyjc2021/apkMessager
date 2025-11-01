package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.primitive.textinput.TextInputView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.JyW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42151JyW implements TextWatcher {
    public float A00;
    public int A01;
    public final TextInputView A02;
    public final Function2 A03;

    public C42151JyW(TextInputView textInputView, Function2 function2) {
        this.A02 = textInputView;
        this.A03 = function2;
        this.A01 = textInputView.getLineCount();
        this.A00 = textInputView.getTextSize();
    }

    public static final void A00(C42151JyW c42151JyW) {
        TextInputView textInputView = c42151JyW.A02;
        if (textInputView.getLineCount() == c42151JyW.A01 && textInputView.getTextSize() == c42151JyW.A00) {
            return;
        }
        c42151JyW.A03.invoke(Integer.valueOf(c42151JyW.A01), Integer.valueOf(textInputView.getLineCount()));
        c42151JyW.A01 = textInputView.getLineCount();
        c42151JyW.A00 = textInputView.getTextSize();
    }

    @Override // android.text.TextWatcher
    @NeverInline
    public void afterTextChanged(Editable editable) {
        TextInputView textInputView = this.A02;
        if (textInputView.getLayout() == null) {
            K0K.A00(textInputView, this, 8);
        } else {
            A00(this);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
