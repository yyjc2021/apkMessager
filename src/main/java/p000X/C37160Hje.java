package p000X;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

/* renamed from: X.Hje, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37160Hje extends LinkMovementMethod {
    public static C37160Hje A00;

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            int iA0K = AbstractC36435HSq.A0K(motionEvent);
            int iA0L = AbstractC36435HSq.A0L(motionEvent);
            int totalPaddingLeft = iA0K - textView.getTotalPaddingLeft();
            int totalPaddingTop = iA0L - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int scrollY = totalPaddingTop + textView.getScrollY();
            Layout layout = textView.getLayout();
            if (layout != null) {
                int lineForVertical = layout.getLineForVertical(scrollY);
                if (layout.getOffsetForHorizontal(lineForVertical, scrollX) >= layout.getLineVisibleEnd(lineForVertical)) {
                    return true;
                }
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
