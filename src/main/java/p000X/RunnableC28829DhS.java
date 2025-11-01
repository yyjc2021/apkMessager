package p000X;

import android.widget.EditText;

/* renamed from: X.DhS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28829DhS implements Runnable {
    public static final String __redex_internal_original_name = "MigSingleLineTextInputSpec$onTextChanged$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ EditText A01;
    public final /* synthetic */ C41681s6 A02;

    public RunnableC28829DhS(EditText editText, C41681s6 c41681s6, int i) {
        this.A01 = editText;
        this.A02 = c41681s6;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.announceForAccessibility(AbstractC165607oQ.A09(this.A02).getString(2132026881, AnonymousClass001.A1Z(this.A00)));
    }
}
