package p000X;

import android.widget.EditText;

/* renamed from: X.KVc */
/* loaded from: classes8.dex */
public final class RunnableC43028KVc implements Runnable {
    public static final String __redex_internal_original_name = "ClearTextEndIconDelegate$4$1";
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C42720KIs A01;

    public RunnableC43028KVc(EditText editText, C42720KIs c42720KIs) {
        this.A01 = c42720KIs;
        this.A00 = editText;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.removeTextChangedListener(this.A01.A00.A02);
    }
}
