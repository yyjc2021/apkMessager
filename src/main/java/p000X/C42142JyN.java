package p000X;

import android.text.Editable;
import android.text.TextWatcher;

/* renamed from: X.JyN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42142JyN implements TextWatcher {
    public boolean A00;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable == null) {
            throw C18N.A0k();
        }
        String string = editable.toString();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = string.length();
        for (int i = 0; i < length; i++) {
            AbstractC22364AkP.A19(string, sbA0k, i);
        }
        String string2 = sbA0k.toString();
        if (this.A00) {
            this.A00 = false;
            editable.delete(1, 2);
            return;
        }
        if (string2.length() > 1) {
            string2 = AbstractC93744aC.A0r(AbstractC10760Rg.A0b(C24750yX.A05(string2, 0, 2), AbstractC93734aB.A18(string2, 2), '/'));
        }
        if (C24750yX.areEqual(string2, editable.toString())) {
            return;
        }
        editable.replace(0, editable.length(), string2);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i2 != 1 || i3 != 0 || charSequence == null || i <= 0 || i >= charSequence.length() || charSequence.charAt(i) != '/') {
            return;
        }
        this.A00 = true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
