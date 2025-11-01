package p000X;

import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* renamed from: X.K0h */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42250K0h implements View.OnTouchListener {
    public static final ViewOnTouchListenerC42250K0h A00 = new ViewOnTouchListenerC42250K0h();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Spanned spanned;
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            C24750yX.A0K(view, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) view;
            CharSequence text = textView.getText();
            if ((text instanceof Spanned) && (spanned = (Spanned) text) != null) {
                int iA0K = AbstractC36435HSq.A0K(motionEvent);
                int iA0L = AbstractC36435HSq.A0L(motionEvent);
                int totalPaddingLeft = iA0K - textView.getTotalPaddingLeft();
                int totalPaddingTop = iA0L - textView.getTotalPaddingTop();
                int scrollX = totalPaddingLeft + textView.getScrollX();
                int scrollY = totalPaddingTop + textView.getScrollY();
                Layout layout = textView.getLayout();
                if (scrollY >= layout.getLineTop(0) && scrollY < layout.getLineBottom(layout.getLineCount() - 1)) {
                    int lineForVertical = layout.getLineForVertical(scrollY);
                    float f = scrollX;
                    if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                        if (clickableSpanArr.length != 0) {
                            if (action == 1) {
                                clickableSpanArr[0].onClick(textView);
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
