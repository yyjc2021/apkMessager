package p000X;

import android.widget.EditText;

/* renamed from: X.KVf */
/* loaded from: classes8.dex */
public final class RunnableC43031KVf implements Runnable {
    public static final String __redex_internal_original_name = "PasswordToggleEndIconDelegate$3$1";
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C42722KIu A01;

    public RunnableC43031KVf(EditText editText, C42722KIu c42722KIu) {
        this.A01 = c42722KIu;
        this.A00 = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.removeTextChangedListener(this.A01.A00.A00);
    }
}
