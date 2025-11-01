package p000X;

import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;

/* renamed from: X.JyH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42136JyH implements TextWatcher {
    public String A00;
    public boolean A01;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        if (this.A01) {
            return;
        }
        this.A01 = true;
        String strA01 = AbstractC22352AkD.A0y("\\D").A01(editable.toString(), "");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < strA01.length()) {
            String str = this.A00;
            if (i2 >= AbstractC22358AkJ.A06(str)) {
                break;
            }
            char cCodePointAt = (char) strA01.codePointAt(i);
            char cCodePointAt2 = (char) str.codePointAt(i2);
            if (cCodePointAt2 == '#') {
                spannableStringBuilder.append(cCodePointAt);
                i++;
            } else {
                spannableStringBuilder.append(cCodePointAt2);
            }
            i2++;
        }
        editable.setFilters(new InputFilter[]{new InputFilter.LengthFilter(AbstractC22358AkJ.A06(this.A00))});
        editable.clear();
        editable.append((CharSequence) spannableStringBuilder.toString());
        this.A01 = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
