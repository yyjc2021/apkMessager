package p000X;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.widget.EditText;
import redex.C$StoreFenceHelper;

/* renamed from: X.JyU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42149JyU implements TextWatcher {
    public EditText A00;
    public AbstractC52803Pte A01;
    public boolean A02;
    public int A03;
    public int A04;

    public static void A00(EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C53770Qaj.A00().A02(editableText, 0, editableText == null ? 0 : editableText.length(), 0);
            if (selectionStart < 0) {
                if (selectionEnd >= 0) {
                    Selection.setSelection(editableText, selectionEnd);
                }
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else {
                Selection.setSelection(editableText, selectionStart);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.A00.isInEditMode() || !this.A02 || C53770Qaj.A09 == null) {
            return;
        }
        int i = this.A04;
        int i2 = this.A03;
        if (i2 > 0) {
            int iA01 = C53770Qaj.A00().A01();
            if (iA01 != 0) {
                if (iA01 == 1) {
                    C53770Qaj.A00().A02(editable, i, i + i2, 0);
                    return;
                } else if (iA01 != 3) {
                    return;
                }
            }
            C53770Qaj c53770QajA00 = C53770Qaj.A00();
            AbstractC52803Pte abstractC52803Pte = this.A01;
            AbstractC52803Pte abstractC52803Pte2 = abstractC52803Pte;
            if (abstractC52803Pte == null) {
                EditText editText = this.A00;
                RunnableC37426HqR runnableC37426HqR = new RunnableC37426HqR();
                runnableC37426HqR.A00 = AbstractC93734aB.A1C(editText);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01 = runnableC37426HqR;
                abstractC52803Pte2 = runnableC37426HqR;
            }
            c53770QajA00.A03(abstractC52803Pte2);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.A04 = i;
        this.A03 = i3;
    }
}
