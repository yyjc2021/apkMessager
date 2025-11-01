package p000X;

import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;

/* renamed from: X.Hm8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37267Hm8 extends InputConnectionWrapper {
    public TextView A00;

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i, int i2) {
        return C53972Qk9.A02(this.A00.getEditableText(), this, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        return C53972Qk9.A02(this.A00.getEditableText(), this, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
