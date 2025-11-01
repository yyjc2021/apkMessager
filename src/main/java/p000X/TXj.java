package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameDialogFragment;

/* loaded from: classes11.dex */
public final class TXj implements TextWatcher {
    public final /* synthetic */ SetNicknameDialogFragment A00;

    public TXj(SetNicknameDialogFragment setNicknameDialogFragment) {
        this.A00 = setNicknameDialogFragment;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        SetNicknameDialogFragment setNicknameDialogFragment = this.A00;
        SetNicknameDialogFragment.A06(setNicknameDialogFragment, charSequence);
        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C273418w.A0D(setNicknameDialogFragment.A0A);
        EditText editText = setNicknameDialogFragment.A00;
        C24750yX.A0F(editText);
        Editable text = editText.getText();
        C24750yX.A0C(text);
        EditText editText2 = setNicknameDialogFragment.A00;
        C24750yX.A0F(editText2);
        interfaceC77103i2.A7d(text, (int) editText2.getTextSize(), i, i3, false);
    }
}
