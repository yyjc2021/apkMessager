package p000X;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.widget.EditText;

/* renamed from: X.JyV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42150JyV implements TextWatcher {
    public EditText A00;
    public L02 A01;
    public C118825ig A02;
    public InterfaceC44543KyP A03;
    public boolean A04;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        if (this.A04) {
            return;
        }
        this.A04 = true;
        if (this.A01 != null && this.A00 != null && this.A03 != null && this.A02 != null) {
            String string = editable.toString();
            L02 l02 = this.A01;
            InterfaceC44543KyP interfaceC44543KyP = this.A03;
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A04(string, 0);
            String str = (String) AbstractC36766Hcw.A01(l02, this.A02, C36443HSz.A00(c36443HSz), interfaceC44543KyP);
            if (str == null) {
                AbstractC36971HgL.A00(this.A02, "ExpressionMask", "Format expression returned null. Ignoring.", null);
            } else if (!C24750yX.areEqual(string, str)) {
                InputFilter[] filters = editable.getFilters();
                editable.setFilters(new InputFilter[0]);
                editable.replace(0, editable.length(), str);
                editable.setFilters(filters);
                EditText editText = this.A00;
                C24750yX.A0F(editText);
                editText.setSelection(editable.length());
            }
        }
        this.A04 = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
