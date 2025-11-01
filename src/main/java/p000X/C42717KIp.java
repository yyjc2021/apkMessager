package p000X;

import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.KIp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42717KIp implements InterfaceC44366KvU {
    public final /* synthetic */ C39324Imy A00;

    public C42717KIp(C39324Imy c39324Imy) {
        this.A00 = c39324Imy;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    @Override // p000X.InterfaceC44366KvU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C2N(TextInputLayout textInputLayout) {
        boolean z;
        EditText editText = textInputLayout.A0V;
        if (editText.hasFocus()) {
            z = AbstractC36437HSs.A0J(editText) > 0;
        }
        textInputLayout.A0d(z);
        textInputLayout.A0c(false);
        C39324Imy c39324Imy = this.A00;
        editText.setOnFocusChangeListener(c39324Imy.A03);
        TextWatcher textWatcher = c39324Imy.A02;
        editText.removeTextChangedListener(textWatcher);
        editText.addTextChangedListener(textWatcher);
    }
}
