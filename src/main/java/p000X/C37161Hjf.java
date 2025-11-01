package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.widget.TextView;

/* renamed from: X.Hjf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37161Hjf extends LinkMovementMethod {
    public final C273418w A00 = C273518x.A00(3);
    public final C33006Fhh A01 = (C33006Fhh) C272118f.A01(98669);

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        boolean zA1a = AbstractC22361AkM.A1a(textView, spannable, motionEvent);
        int action = motionEvent.getAction();
        if (action == 0 || action == zA1a) {
            int iA0K = AbstractC36435HSq.A0K(motionEvent);
            int iA0L = AbstractC36435HSq.A0L(motionEvent);
            int totalPaddingLeft = iA0K - textView.getTotalPaddingLeft();
            int totalPaddingTop = iA0L - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int scrollY = totalPaddingTop + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0) {
                if (action == 0) {
                    Selection.setSelection(spannable, spannable.getSpanStart(clickableSpanArr[0]), spannable.getSpanEnd(clickableSpanArr[0]));
                    return zA1a;
                }
                ClickableSpan clickableSpan = clickableSpanArr[0];
                if (!(clickableSpan instanceof URLSpan)) {
                    clickableSpan.onClick(textView);
                    return zA1a;
                }
                Context context = textView.getContext();
                AbstractC165637oT.A12(context);
                ClickableSpan clickableSpan2 = clickableSpanArr[0];
                C24750yX.A0K(clickableSpan2, "null cannot be cast to non-null type android.text.style.URLSpan");
                String url = ((URLSpan) clickableSpan2).getURL();
                if (url != null) {
                    Intent intentA04 = AbstractC93744aC.A04(AbstractC93734aB.A0C(), url);
                    C24750yX.A0C(intentA04);
                    ((C06I) C273418w.A0D(this.A00)).A02().A0B(context, intentA04);
                }
                return zA1a;
            }
            Selection.removeSelection(spannable);
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
