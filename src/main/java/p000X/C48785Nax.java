package p000X;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;

/* renamed from: X.Nax */
/* loaded from: classes9.dex */
public final class C48785Nax implements TextWatcher {
    public char A00 = '-';
    public int A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @Override // android.text.TextWatcher
    public synchronized void afterTextChanged(Editable editable) {
        int i;
        int i2;
        if (!this.A04) {
            this.A04 = true;
            if (this.A03 && (i2 = this.A01) > 0) {
                if (this.A02 && i2 - 1 < editable.length()) {
                    int i3 = this.A01;
                    editable.delete(i3 - 1, i3);
                } else if (this.A01 < editable.length()) {
                    int i4 = this.A01;
                    editable.delete(i4, i4 + 1);
                }
            }
            char c = this.A00;
            C24750yX.A0G(editable, 0);
            FbPaymentCardType fbPaymentCardTypeA02 = NMg.A02(editable.toString());
            int length = editable.length();
            FbPaymentCardType fbPaymentCardType = FbPaymentCardType.A01;
            if (length <= (fbPaymentCardTypeA02 != fbPaymentCardType ? 19 : 17) && length >= 5) {
                String string = editable.toString();
                C24750yX.A0G(string, 0);
                String strA15 = AbstractC44812L6r.A15(string, "[^\\d+]");
                int length2 = strA15.length();
                StringBuilder sbA0o = AnonymousClass001.A0o(strA15);
                if (fbPaymentCardTypeA02 != fbPaymentCardType) {
                    if (length2 > 4) {
                        sbA0o.insert(4, c);
                        if (length2 > 8) {
                            sbA0o.insert(9, c);
                            if (length2 > 12) {
                                i = 14;
                                sbA0o.insert(i, c);
                            }
                        }
                    }
                    editable.replace(0, length, sbA0o.toString());
                } else {
                    if (length2 > 4) {
                        sbA0o.insert(4, c);
                        if (length2 > 10) {
                            i = 11;
                            sbA0o.insert(i, c);
                        }
                    }
                    editable.replace(0, length, sbA0o.toString());
                }
            }
            this.A04 = false;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.A04) {
            return;
        }
        int selectionStart = Selection.getSelectionStart(charSequence);
        int selectionEnd = Selection.getSelectionEnd(charSequence);
        if (charSequence.length() <= 1 || i2 != 1 || i3 != 0 || charSequence.charAt(i) != this.A00 || selectionStart != selectionEnd) {
            this.A03 = false;
            return;
        }
        this.A03 = true;
        this.A01 = i;
        if (selectionStart == i + 1) {
            this.A02 = true;
        } else {
            this.A02 = false;
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
