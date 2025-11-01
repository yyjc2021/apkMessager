package p000X;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes8.dex */
public abstract class JSG {
    public Context A00;
    public CheckableImageButton A01;
    public TextInputLayout A02;

    public JSG(TextInputLayout textInputLayout) {
        this.A02 = textInputLayout;
        this.A00 = textInputLayout.getContext();
        this.A01 = textInputLayout.A1B;
    }
}
