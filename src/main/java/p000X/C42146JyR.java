package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;

/* renamed from: X.JyR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42146JyR implements TextWatcher {
    public final EditText A00;
    public final EditText A01;
    public final /* synthetic */ SplitFieldCodeInputView A02;

    public C42146JyR(EditText editText, EditText editText2, SplitFieldCodeInputView splitFieldCodeInputView) {
        this.A02 = splitFieldCodeInputView;
        this.A01 = editText;
        this.A00 = editText2;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        InterfaceC44349KvC interfaceC44349KvC;
        EditText editText;
        if (charSequence.length() == 1 && (editText = this.A01) != null) {
            editText.setText("");
            editText.setFocusableInTouchMode(true);
            this.A00.setFocusableInTouchMode(false);
            SplitFieldCodeInputView splitFieldCodeInputView = this.A02;
            splitFieldCodeInputView.A0C.execute(new KTO(this));
            splitFieldCodeInputView.A00++;
        }
        SplitFieldCodeInputView splitFieldCodeInputView2 = this.A02;
        if (charSequence.length() == 1 && this.A01 == null && (interfaceC44349KvC = splitFieldCodeInputView2.A07) != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            for (int i4 = 0; i4 < splitFieldCodeInputView2.A02; i4++) {
                sbA0k.append((CharSequence) ((EditText) splitFieldCodeInputView2.A0A.get(i4)).getText());
            }
            interfaceC44349KvC.Bov(sbA0k.toString());
        }
        C40190J4e c40190J4e = charSequence.length() > 0 ? splitFieldCodeInputView2.A09 : splitFieldCodeInputView2.A08;
        if (c40190J4e != null) {
            EditText editText2 = this.A00;
            editText2.setGravity(c40190J4e.A01);
            splitFieldCodeInputView2.setTextColor(c40190J4e.A02.B7S());
            int i5 = c40190J4e.A00;
            if (i5 != 0) {
                editText2.setBackgroundResource(i5);
            }
        }
    }
}
