package p000X;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;

/* renamed from: X.JyI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42137JyI implements TextWatcher {
    public C41681s6 A00;
    public String A01;
    public boolean A02;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        if (this.A02) {
            return;
        }
        this.A02 = true;
        String str = this.A01;
        C24750yX.A0G(str, 1);
        boolean zA1P = AnonymousClass001.A1P(Selection.getSelectionStart(editable), Selection.getSelectionEnd(editable));
        int length = str.length();
        int iMin = Math.min(Selection.getSelectionStart(editable), length);
        int i = 0;
        int i2 = 0;
        while (i < editable.length() && i2 < length) {
            char cCodePointAt = (char) str.codePointAt(i2);
            if (!D0Q.A01(editable.charAt(i))) {
                char cCharAt = editable.charAt(i);
                if (cCodePointAt == '#') {
                    if (cCharAt != '-') {
                        editable.delete(i, i + 1);
                    }
                } else if (cCodePointAt != cCharAt) {
                    editable.replace(i, i + 1, C24750yX.A05(str, i2, i2 + 1));
                }
            } else if (cCodePointAt != '#') {
                editable.insert(i, C24750yX.A05(str, i2, i2 + 1));
            }
            i++;
            i2++;
        }
        if (editable.length() > length) {
            editable.delete(length, editable.length());
        } else if (editable.length() < length) {
            for (int length2 = editable.length(); length2 < length; length2++) {
                char cCodePointAt2 = (char) str.codePointAt(length2);
                if (cCodePointAt2 == '#') {
                    editable.append('-');
                } else {
                    editable.append(cCodePointAt2);
                }
            }
            if (zA1P) {
                Selection.setSelection(editable, iMin);
            }
        }
        this.A02 = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
