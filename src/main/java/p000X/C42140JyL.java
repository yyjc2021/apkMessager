package p000X;

import android.text.Editable;
import android.text.TextWatcher;

/* renamed from: X.JyL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42140JyL implements TextWatcher {
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C03L c03lA0y;
        String str;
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
        C24750yX.A0G(string2, 0);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        int length2 = string2.length();
        for (int i2 = 0; i2 < length2; i2++) {
            AbstractC22364AkP.A19(string2, sbA0k2, i2);
        }
        String string3 = sbA0k2.toString();
        if (MIC.A00.A01(string3) == MIC.A03) {
            c03lA0y = AbstractC22352AkD.A0y("(\\d{4})(\\d{0,6})(\\d{0,5})");
            str = "$1 $2 $3";
        } else {
            c03lA0y = AbstractC22352AkD.A0y("(\\d{4})(\\d{0,4})(\\d{0,4})(\\d{0,7})");
            str = "$1 $2 $3 $4";
        }
        String strA0r = AbstractC93744aC.A0r(c03lA0y.A01(string3, str));
        if (C24750yX.areEqual(strA0r, editable.toString())) {
            return;
        }
        editable.replace(0, editable.length(), strA0r);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
