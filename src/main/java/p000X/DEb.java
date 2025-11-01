package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class DEb implements TextWatcher {
    public boolean A00;
    public boolean A01;
    public final String A02;
    public final ArrayList A03 = AnonymousClass001.A0t();
    public final EditText A04;

    @NeverInline
    public DEb(EditText editText, String str) {
        this.A04 = editText;
        this.A02 = str;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != '#') {
                AnonymousClass001.A1J(this.A03, i);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        EditText editText = this.A04;
        int selectionStart = editText.getSelectionStart();
        if (this.A01) {
            return;
        }
        this.A01 = true;
        if (this.A00 && this.A03.contains(Integer.valueOf(selectionStart))) {
            while (true) {
                if (selectionStart <= 0) {
                    break;
                }
                int i = selectionStart - 1;
                if (this.A02.charAt(i) == '#') {
                    editable.delete(i, selectionStart);
                    selectionStart = i;
                    break;
                } else {
                    int i2 = selectionStart - 1;
                    editable.delete(i2, selectionStart);
                    selectionStart = i2;
                }
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = editable.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (Character.isDigit(editable.charAt(i4))) {
                sbA0k.append(editable.charAt(i4));
                if (i4 < selectionStart) {
                    i3++;
                }
            }
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < sbA0k.length()) {
            String str = this.A02;
            if (i6 >= str.length()) {
                break;
            }
            if (str.charAt(i6) == '#') {
                sbA0k2.append(sbA0k.charAt(i5));
                if (i5 < i3) {
                    i7++;
                }
                i5++;
            } else {
                sbA0k2.append(str.charAt(i6));
                if (i5 <= i3) {
                    i7++;
                }
            }
            i6++;
        }
        String strA18 = AbstractC93734aB.A18(this.A02, i6);
        int length2 = strA18.length();
        if (length2 > 0 && !AbstractC18130li.A0V(strA18, String.valueOf('#'), false)) {
            sbA0k2.append(strA18);
            if (i5 <= i3) {
                i7 += length2;
            }
        }
        editable.replace(0, editable.length(), sbA0k2);
        editText.setSelection(i7);
        this.A01 = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.A00 = AbstractC22357AkI.A1W(i3, i2);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
