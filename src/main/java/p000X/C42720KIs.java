package p000X;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.KIs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42720KIs implements InterfaceC44367KvV {
    public final /* synthetic */ C39324Imy A00;

    public C42720KIs(C39324Imy c39324Imy) {
        this.A00 = c39324Imy;
    }

    @Override // p000X.InterfaceC44367KvV
    public void C2w(TextInputLayout textInputLayout, int i) {
        EditText editText = textInputLayout.A0V;
        if (editText == null || i != 2) {
            return;
        }
        editText.post(new RunnableC43028KVc(editText, this));
        if (editText.getOnFocusChangeListener() == this.A00.A03) {
            editText.setOnFocusChangeListener(null);
        }
    }
}
