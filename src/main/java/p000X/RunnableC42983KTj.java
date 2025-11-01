package p000X;

import com.google.android.material.textfield.TextInputLayout;

/* renamed from: X.KTj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42983KTj implements Runnable {
    public static final String __redex_internal_original_name = "TextInputLayout$3";
    public final /* synthetic */ TextInputLayout A00;

    public RunnableC42983KTj(TextInputLayout textInputLayout) {
        this.A00 = textInputLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A0V.requestLayout();
    }
}
