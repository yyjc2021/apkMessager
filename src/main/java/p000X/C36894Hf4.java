package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import com.facebook.primitive.textinput.TextInputView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hf4 */
/* loaded from: classes8.dex */
public final class C36894Hf4 {
    public KeyListener A00;
    public C36895Hf5 A01 = new C36895Hf5();
    public TextInputView A02;
    public C22899AtX A03;
    public CharSequence A04;
    public CharSequence A05;
    public C03R A06;

    @NeverInline
    public C36894Hf4() {
    }

    public static Boolean A00(Object obj) {
        return Boolean.valueOf(!AbstractC18130li.A0Q(AbstractC18130li.A0A(((C36894Hf4) obj).A01())));
    }

    @NeverInline
    public final CharSequence A01() {
        CharSequence text;
        TextInputView textInputView = this.A02;
        if (textInputView == null || (text = textInputView.getText()) == null) {
            CharSequence charSequence = this.A05;
            if (charSequence != null) {
                return charSequence;
            }
            text = "";
        }
        return text;
    }

    @NeverInline
    public final void A02() {
        C2IO.A02(null);
        TextInputView textInputView = this.A02;
        if (textInputView == null) {
            this.A04 = "";
            return;
        }
        Editable text = textInputView.getText();
        if (text != null) {
            text.clear();
        }
        this.A04 = null;
    }

    @NeverInline
    public final void A03() {
        C2IO.A02(null);
        TextInputView textInputView = this.A02;
        if (textInputView != null) {
            textInputView.clearFocus();
            new C11490Un(textInputView).A00.A01();
        }
    }

    @NeverInline
    public final void A04(TextWatcher textWatcher) {
        C24750yX.A0G(textWatcher, 0);
        C2IO.A02(null);
        this.A01.A02.add(textWatcher);
    }

    @NeverInline
    public final void A05(TextWatcher textWatcher) {
        C24750yX.A0G(textWatcher, 0);
        C2IO.A02(null);
        this.A01.A02.remove(textWatcher);
    }

    public final void A06(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        C2IO.A02(null);
        TextInputView textInputView = this.A02;
        this.A04 = null;
        if (textInputView == null) {
            this.A04 = charSequence;
            return;
        }
        int iA0J = AbstractC36437HSs.A0J(textInputView) - textInputView.getSelectionEnd();
        boolean z = textInputView.getSelectionEnd() == 0;
        textInputView.setText(charSequence);
        if (z) {
            return;
        }
        int length = charSequence.length();
        int length2 = charSequence.length();
        if (length >= iA0J) {
            length2 -= iA0J;
        }
        textInputView.setSelection(length2);
    }

    public final boolean A07() {
        C2IO.A02(null);
        TextInputView textInputView = this.A02;
        if (textInputView == null || !textInputView.requestFocus()) {
            return false;
        }
        new C11490Un(textInputView).A00.A02();
        return true;
    }
}
