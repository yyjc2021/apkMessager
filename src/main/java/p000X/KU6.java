package p000X;

import android.text.Editable;

/* loaded from: classes8.dex */
public final class KU6 implements Runnable {
    public static final String __redex_internal_original_name = "TextInputTextBackgroundExtensionUtils$BgSpanTextWatcher$afterTextChanged$1";
    public final /* synthetic */ Editable A00;
    public final /* synthetic */ C42152JyX A01;

    public KU6(Editable editable, C42152JyX c42152JyX) {
        this.A01 = c42152JyX;
        this.A00 = editable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A01(this.A00);
    }
}
