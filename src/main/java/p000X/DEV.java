package p000X;

import android.content.res.Resources;
import android.os.Message;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import android.view.View;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.users.username.EditUsernameEditText;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DEV implements NoCopySpan, TextWatcher {

    /* renamed from: $t */
    public final int f1171$t;
    public final Object A00;

    @NeverInline
    public DEV(Object obj, int i) {
        this.f1171$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x002e  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
        String str;
        View view;
        int i;
        String string;
        switch (this.f1171$t) {
            case 0:
                if (editable == null || (string = editable.toString()) == null) {
                    return;
                }
                ((C24829Bm6) this.A00).A09.invoke(string);
                return;
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            default:
                return;
            case 4:
                GeneratedThemeCreationFragment.A0N((GeneratedThemeCreationFragment) this.A00, true);
                return;
            case 9:
                C24750yX.A0G(editable, 0);
                EditUsernameEditText editUsernameEditText = (EditUsernameEditText) this.A00;
                EditUsernameEditText.A01(AbstractC93734aB.A0B(editUsernameEditText), editUsernameEditText);
                String string2 = editable.toString();
                if (string2.length() == 0 || !C24750yX.areEqual(editUsernameEditText.A09, string2)) {
                    int length = editable.length();
                    int i2 = editUsernameEditText.A01;
                    C27022CnY c27022CnY = editUsernameEditText.A06;
                    if (length < i2) {
                        if (c27022CnY != null) {
                            String str2 = editUsernameEditText.A0A;
                            if (str2 == null) {
                                str = "tooShortErrorMessageStr";
                            } else {
                                C25716C6n c25716C6n = c27022CnY.A00;
                                C25716C6n.A04(c25716C6n);
                                c25716C6n.A0G = false;
                                if (c25716C6n.A05 == null) {
                                    str = "fbUserSession";
                                } else if (C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151897318L) || (str2 = c25716C6n.A0F) != null) {
                                    c25716C6n.A0E = str2;
                                    c25716C6n.A1d();
                                } else {
                                    str = "simpleGenericErrorMessageStr";
                                }
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                    } else if (c27022CnY != null) {
                        C25716C6n c25716C6n2 = c27022CnY.A00;
                        C25716C6n.A04(c25716C6n2);
                        c25716C6n2.A0G = false;
                        c25716C6n2.A0I = true;
                        c25716C6n2.A0E = null;
                        c25716C6n2.A1d();
                        HandlerC23024Avd handlerC23024Avd = c25716C6n2.A0O;
                        Message message = new Message();
                        message.obj = string2;
                        message.what = 100;
                        handlerC23024Avd.sendMessageDelayed(message, 1500L);
                    }
                }
                editUsernameEditText.A09 = string2;
                return;
            case 10:
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 11:
                view = ((C27804D5e) this.A00).A06;
                break;
            case 12:
                view = ((C27804D5e) this.A00).A03;
                break;
        }
        if (editable != null) {
            i = editable.length() == 0 ? 8 : 0;
        }
        view.setVisibility(i);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x005e  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        boolean z;
        F4K f4k;
        String string2;
        switch (this.f1171$t) {
            case 1:
                C24750yX.A0G(charSequence, 0);
                SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment = (SetCommunityNicknameDialogFragment) this.A00;
                setCommunityNicknameDialogFragment.A05 = charSequence.toString();
                SetCommunityNicknameDialogFragment.A06(setCommunityNicknameDialogFragment);
                return;
            case 2:
                ((C27580Cxy) AbstractC22353AkE.A0u(this.A00, 82547)).A01.A02 = String.valueOf(charSequence);
                return;
            case 3:
                ((C27580Cxy) AbstractC22353AkE.A0u(this.A00, 82547)).A01.A06 = String.valueOf(charSequence);
                return;
            case 4:
            default:
                return;
            case 5:
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                C27152Cpj c27152Cpj = ((C25167BrY) this.A00).A01;
                int length = string.length();
                int i4 = i3 - i2;
                boolean z2 = length - i4 > 80 ? length <= 80 : length > 80;
                String strA0r = AbstractC93744aC.A0r(string);
                if (strA0r != null) {
                    int length2 = strA0r.length();
                    int i5 = length2 - i4;
                    if (length2 == 0 || (length2 >= 1 && i5 <= 0)) {
                        z = true;
                        f4k = c27152Cpj.A01;
                        f4k.A04 = string;
                        break;
                    } else {
                        z = false;
                        if (z2) {
                        }
                        f4k = c27152Cpj.A01;
                        f4k.A04 = string;
                    }
                }
                break;
            case 6:
                if (charSequence == null || (string2 = charSequence.toString()) == null) {
                    string2 = "";
                }
                C27152Cpj c27152Cpj2 = ((C25167BrY) this.A00).A01;
                int length3 = string2.length();
                z = length3 - (i3 - i2) > 500 ? length3 <= 500 : length3 > 500;
                f4k = c27152Cpj2.A01;
                f4k.A05 = string2;
                break;
            case 7:
                C27854DAh.A05((C27854DAh) this.A00);
                return;
            case 8:
                C24750yX.A0G(charSequence, 0);
                ((C27612Cya) this.A00).A00 = charSequence.toString();
                return;
        }
        if (z) {
            F4K.A01(f4k);
        }
    }
}
