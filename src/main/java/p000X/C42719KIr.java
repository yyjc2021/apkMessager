package p000X;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.KIr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42719KIr implements InterfaceC44366KvU {
    public final /* synthetic */ C39323Imx A00;

    public C42719KIr(C39323Imx c39323Imx) {
        this.A00 = c39323Imx;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    @Override // p000X.InterfaceC44366KvU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C2N(TextInputLayout textInputLayout) {
        boolean z;
        EditText editText = textInputLayout.A0V;
        textInputLayout.A0d(true);
        textInputLayout.A0c(true);
        C39323Imx c39323Imx = this.A00;
        CheckableImageButton checkableImageButton = ((JSG) c39323Imx).A01;
        EditText editText2 = ((JSG) c39323Imx).A02.A0V;
        if (editText2 != null) {
            z = editText2.getTransformationMethod() instanceof PasswordTransformationMethod;
        }
        checkableImageButton.setChecked(!z);
        TextWatcher textWatcher = c39323Imx.A00;
        editText.removeTextChangedListener(textWatcher);
        editText.addTextChangedListener(textWatcher);
    }
}
