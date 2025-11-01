package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.widget.text.BetterEditTextView;

/* renamed from: X.JyP */
/* loaded from: classes8.dex */
public final class C42144JyP implements TextWatcher {
    public final /* synthetic */ BetterEditTextView A00;

    public C42144JyP(BetterEditTextView betterEditTextView) {
        this.A00 = betterEditTextView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        BetterEditTextView betterEditTextView = this.A00;
        BetterEditTextView.A03(betterEditTextView, charSequence);
        if (betterEditTextView.A09) {
            betterEditTextView.A09 = false;
            return;
        }
        InterfaceC44351KvE interfaceC44351KvE = betterEditTextView.A05;
        if (interfaceC44351KvE != null) {
            interfaceC44351KvE.CHW(charSequence);
        }
    }
}
