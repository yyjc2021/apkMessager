package p000X;

import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.messaging.accountswitch.fragment.LoginApprovalDialogFragment;
import com.facebook.messaging.accountswitch.fragment.SwitchSavedAccountDialogFragment;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameLiveDialogFragment;
import com.facebook.messaging.users.displayname.EditDisplayNameEditText;

/* renamed from: X.Ga0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34472Ga0 implements NoCopySpan, TextWatcher {

    /* renamed from: $t */
    public final int f1778$t;
    public final Object A00;

    public C34472Ga0(Object obj, int i) {
        this.f1778$t = i;
        this.A00 = obj;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (4 - this.f1778$t == 0) {
            C24750yX.A0G(editable, 0);
            EAF eaf = (EAF) this.A00;
            if (eaf != null) {
                eaf.CNd(editable.toString());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Button button;
        boolean z;
        TextView textView;
        String str;
        switch (this.f1778$t) {
            case 0:
                LoginApprovalDialogFragment.A06((LoginApprovalDialogFragment) this.A00);
                return;
            case 1:
                SwitchSavedAccountDialogFragment.A06((SwitchSavedAccountDialogFragment) this.A00);
                return;
            case 2:
                C24750yX.A0G(charSequence, 0);
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = (DialogInterfaceC37358Hog) ((C09Z) this.A00).mDialog;
                if (dialogInterfaceC37358Hog == null || (button = dialogInterfaceC37358Hog.A00.A0K) == null) {
                    return;
                }
                button.setEnabled(!AbstractC29281Ij.A09(charSequence));
                return;
            case 3:
                C24750yX.A0G(charSequence, 0);
                SetNicknameLiveDialogFragment setNicknameLiveDialogFragment = (SetNicknameLiveDialogFragment) this.A00;
                SetNicknameLiveDialogFragment.A06(setNicknameLiveDialogFragment, charSequence);
                if (setNicknameLiveDialogFragment.A00 == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC77103i2 interfaceC77103i2A0y = AbstractC165627oS.A0y(setNicknameLiveDialogFragment.A0D);
                EditText editText = setNicknameLiveDialogFragment.A00;
                C24750yX.A0F(editText);
                Editable text = editText.getText();
                C24750yX.A0C(text);
                EditText editText2 = setNicknameLiveDialogFragment.A00;
                C24750yX.A0F(editText2);
                interfaceC77103i2A0y.A7d(text, (int) editText2.getTextSize(), i, i3, false);
                return;
            case 4:
                return;
            default:
                EditDisplayNameEditText editDisplayNameEditText = (EditDisplayNameEditText) this.A00;
                C33954Fyn c33954Fyn = editDisplayNameEditText.A02;
                if (c33954Fyn != null) {
                    EditText editText3 = editDisplayNameEditText.A01;
                    if (editText3 == null) {
                        str = "firstNameEditText";
                    } else {
                        Editable text2 = editText3.getText();
                        if (text2 == null || AbstractC18130li.A0Q(text2)) {
                            z = false;
                            textView = c33954Fyn.A00.A00;
                            if (textView == null) {
                                textView.setEnabled(z);
                                return;
                            }
                            str = "changeNameButton";
                        } else {
                            EditText editText4 = editDisplayNameEditText.A00;
                            if (editText4 == null) {
                                str = "familyNameEditText";
                            } else {
                                Editable text3 = editText4.getText();
                                if (text3 != null) {
                                    z = true;
                                    if (AbstractC18130li.A0Q(text3)) {
                                    }
                                    textView = c33954Fyn.A00.A00;
                                    if (textView == null) {
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
        }
    }
}
