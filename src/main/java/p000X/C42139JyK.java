package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.text.NumberFormat;

/* renamed from: X.JyK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42139JyK implements TextWatcher {
    public int A00;
    public JTC A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i;
        EditText editText;
        C24750yX.A0G(editable, 0);
        if (this.A05) {
            return;
        }
        this.A05 = true;
        if (this.A04 && (editText = this.A01.A03) != null) {
            int selectionStart = editText.getSelectionStart();
            while (true) {
                if (selectionStart <= 0) {
                    break;
                }
                int i2 = selectionStart - 1;
                if (Character.isDigit(editable.charAt(i2))) {
                    editable.delete(i2, selectionStart);
                    break;
                } else {
                    editable.delete(i2, selectionStart);
                    selectionStart = i2;
                }
            }
        }
        String str = "";
        String strA01 = AbstractC22352AkD.A0y("\\D").A01(editable.toString(), "");
        Number numberValueOf = strA01.length() > 0 ? Double.valueOf(Double.parseDouble(strA01)) : 0;
        Number number = numberValueOf;
        if (number.doubleValue() >= 1.0E17d) {
            JTC jtc = this.A01;
            EditText editText2 = jtc.A03;
            if (editText2 != null) {
                editText2.setText(this.A02);
            }
            EditText editText3 = jtc.A03;
            if (editText3 != null) {
                editText3.setSelection(this.A02.length() - this.A00);
            }
        } else if (number.doubleValue() > 0.0d) {
            JTC jtc2 = this.A01;
            NumberFormat numberFormat = jtc2.A04;
            if (numberFormat != null) {
                str = numberFormat.format(numberValueOf);
                EditText editText4 = jtc2.A03;
                if (editText4 != null) {
                    editText4.setText(str);
                } else {
                    AbstractC36971HgL.A02("TextInputCurrencyFormatterExtensionBinderUtils", "EditText is null");
                }
            }
            boolean z = this.A03;
            int iA06 = AbstractC22358AkJ.A06(str);
            if (z) {
                while (true) {
                    iA06--;
                    if (-1 >= iA06) {
                        i = 0;
                        break;
                    } else {
                        i = iA06 + 1;
                        if (Character.isDigit(str.charAt(iA06))) {
                            break;
                        }
                    }
                }
            } else {
                i = iA06 - this.A00;
            }
            EditText editText5 = jtc2.A03;
            if (editText5 != null) {
                if (i < 0) {
                    i = 0;
                }
                editText5.setSelection(i);
                jtc2.A01 = editText5.getSelectionStart();
                jtc2.A00 = editText5.getSelectionEnd();
            }
        } else {
            editable.clear();
            JTC jtc3 = this.A01;
            jtc3.A01 = 0;
            jtc3.A00 = 0;
        }
        this.A05 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        C24750yX.A0G(charSequence, 0);
        if (this.A05) {
            return;
        }
        this.A02 = charSequence.toString();
        this.A00 = (charSequence.length() - i) - (i3 == 0 ? i2 : 0);
        if (i3 < i2) {
            z = Character.isDigit(charSequence.charAt(i)) ? false : true;
        }
        this.A04 = z;
        this.A03 = charSequence.length() == 0;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
