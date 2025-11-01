package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.ArrayList;

/* renamed from: X.JyJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42138JyJ implements TextWatcher {
    public EditText A00;
    public String A01;
    public ArrayList A02;
    public boolean A03;
    public boolean A04;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        EditText editText = this.A00;
        if (editText != null) {
            int selectionStart = editText.getSelectionStart();
            if (this.A04 || this.A03) {
                if (this.A03) {
                    return;
                }
                this.A03 = true;
                if (C18O.A1Z(this.A02, selectionStart)) {
                    while (true) {
                        if (selectionStart <= 0) {
                            break;
                        }
                        int i = selectionStart - 1;
                        if (this.A01.charAt(i) == '#') {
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
            } else {
                this.A03 = true;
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
                String str = this.A01;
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
                    sbA0k2.append(this.A01.charAt(i6));
                    if (i5 <= i3) {
                        i7++;
                    }
                }
                i6++;
            }
            String strA18 = AbstractC93734aB.A18(this.A01, i6);
            int length2 = strA18.length();
            if (length2 > 0 && !AbstractC18130li.A0V(strA18, "#", false)) {
                sbA0k2.append(strA18);
                if (i5 <= i3) {
                    i7 += length2;
                }
            }
            editText.setText(sbA0k2);
            editText.setSelection(i7);
            this.A03 = false;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.A04 = AbstractC22357AkI.A1W(i3, i2);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
