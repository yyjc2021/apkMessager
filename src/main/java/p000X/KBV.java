package p000X;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes8.dex */
public final class KBV implements C4ZP {
    public final /* synthetic */ TextWatcher A00;

    public KBV(TextWatcher textWatcher) {
        this.A00 = textWatcher;
    }

    @Override // p000X.C4ZP
    public void A85(Editable editable, boolean z) {
        this.A00.afterTextChanged(editable);
    }

    @Override // p000X.C4ZP
    public void ABG(CharSequence charSequence, int i, int i2, int i3) {
        this.A00.beforeTextChanged(charSequence, i, i2, i3);
    }

    @Override // p000X.C4ZP
    public void CZI(CharSequence charSequence, int i, int i2, int i3) {
        this.A00.onTextChanged(charSequence, i, i2, i3);
    }
}
