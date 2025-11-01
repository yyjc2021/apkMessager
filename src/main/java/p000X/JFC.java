package p000X;

import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;

/* loaded from: classes8.dex */
public abstract class JFC {
    public static void A00(Rect rect, TextPaint textPaint, TextView textView, InterfaceC44336Kuw interfaceC44336Kuw, int i, int i2, boolean z) {
        int i3 = i2;
        int i4 = i;
        rect.right = (textView.getMeasuredWidth() - textView.getCompoundPaddingLeft()) - textView.getCompoundPaddingRight();
        int measuredHeight = (textView.getMeasuredHeight() - textView.getCompoundPaddingTop()) - textView.getCompoundPaddingBottom();
        rect.bottom = measuredHeight;
        if (rect.right <= 0 || measuredHeight == 0) {
            return;
        }
        int i5 = i2 + 1;
        while (i5 <= i4) {
            int i6 = (i5 + i4) / 2;
            textPaint.reset();
            textPaint.set(textView.getPaint());
            textPaint.setTextSize(i6);
            CharSequence text = textView.getText();
            if (text == null || text.length() == 0) {
                if (textView.getHint() != null) {
                    text = textView.getHint();
                }
                if (text == null) {
                    text = "";
                }
            }
            StaticLayout staticLayout = new StaticLayout(text, textPaint, rect.width(), Layout.Alignment.ALIGN_CENTER, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), true);
            int maxLines = textView.getMaxLines();
            if ((maxLines == -1 || staticLayout.getLineCount() <= maxLines) && staticLayout.getHeight() <= rect.bottom) {
                if (z) {
                    int lineCount = staticLayout.getLineCount();
                    float f = 0.0f;
                    for (int i7 = 0; i7 < lineCount; i7++) {
                        float lineWidth = staticLayout.getLineWidth(i7);
                        if (lineWidth > f) {
                            f = lineWidth;
                        }
                    }
                    if (f > rect.right) {
                    }
                }
                i5 = i6 + 1;
                i3 = i6;
            }
            i4 = i6 - 1;
        }
        interfaceC44336Kuw.CTz(i3);
    }
}
