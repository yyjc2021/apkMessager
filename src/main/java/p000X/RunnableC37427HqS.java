package p000X;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.view.View;
import android.widget.TextView;
import java.lang.ref.Reference;

/* renamed from: X.HqS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC37427HqS extends AbstractC52803Pte implements Runnable {
    public static final String __redex_internal_original_name = "EmojiInputFilter$InitCallbackImpl";
    public Reference A00;
    public Reference A01;

    @Override // p000X.AbstractC52803Pte
    public void A01() {
        Handler handler;
        View viewA0h = AbstractC36435HSq.A0h(this.A01);
        if (viewA0h == null || (handler = viewA0h.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        InputFilter[] filters;
        TextView textView = (TextView) this.A01.get();
        Object obj = this.A00.get();
        if (obj == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter : filters) {
            if (inputFilter == obj) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    CharSequence charSequenceA02 = C53770Qaj.A00().A02(text, 0, text == null ? 0 : text.length(), 0);
                    if (text != charSequenceA02) {
                        int selectionStart = Selection.getSelectionStart(charSequenceA02);
                        int selectionEnd = Selection.getSelectionEnd(charSequenceA02);
                        textView.setText(charSequenceA02);
                        if (charSequenceA02 instanceof Spannable) {
                            Spannable spannable = (Spannable) charSequenceA02;
                            if (selectionStart < 0) {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }
}
