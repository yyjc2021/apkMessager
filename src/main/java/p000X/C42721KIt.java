package p000X;

import android.widget.AutoCompleteTextView;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.KIt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42721KIt implements InterfaceC44367KvV {
    public final /* synthetic */ C39325Imz A00;

    public C42721KIt(C39325Imz c39325Imz) {
        this.A00 = c39325Imz;
    }

    @Override // p000X.InterfaceC44367KvV
    public void C2w(TextInputLayout textInputLayout, int i) {
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.A0V;
        if (autoCompleteTextView == null || i != 3) {
            return;
        }
        autoCompleteTextView.post(new RunnableC43030KVe(autoCompleteTextView, this));
        if (autoCompleteTextView.getOnFocusChangeListener() == this.A00.A05) {
            autoCompleteTextView.setOnFocusChangeListener(null);
        }
        autoCompleteTextView.setOnTouchListener(null);
        autoCompleteTextView.setOnDismissListener(null);
    }
}
