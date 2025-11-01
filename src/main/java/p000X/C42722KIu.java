package p000X;

import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.KIu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42722KIu implements InterfaceC44367KvV {
    public final /* synthetic */ C39323Imx A00;

    public C42722KIu(C39323Imx c39323Imx) {
        this.A00 = c39323Imx;
    }

    @Override // p000X.InterfaceC44367KvV
    public void C2w(TextInputLayout textInputLayout, int i) {
        EditText editText = textInputLayout.A0V;
        if (editText == null || i != 1) {
            return;
        }
        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editText.post(new RunnableC43031KVf(editText, this));
    }
}
