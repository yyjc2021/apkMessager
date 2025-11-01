package p000X;

import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.KTi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42982KTi implements Runnable {
    public static final String __redex_internal_original_name = "TextInputLayout$2";
    public final /* synthetic */ TextInputLayout A00;

    public RunnableC42982KTi(TextInputLayout textInputLayout) {
        this.A00 = textInputLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        CheckableImageButton checkableImageButton = this.A00.A1B;
        checkableImageButton.performClick();
        checkableImageButton.jumpDrawablesToCurrentState();
    }
}
