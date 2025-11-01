package p000X;

import android.os.Build;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.TextPaint;

/* renamed from: X.JGb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40482JGb {
    public static final DynamicLayout A00(TextPaint textPaint, CharSequence charSequence, float f, float f2, int i) {
        boolean zA1W = AbstractC93744aC.A1W(textPaint);
        if (Build.VERSION.SDK_INT < 29) {
            return new DynamicLayout(charSequence, textPaint, i - (zA1W ? 1 : 0), Layout.Alignment.ALIGN_CENTER, f2, f, zA1W);
        }
        DynamicLayout dynamicLayoutBuild = DynamicLayout.Builder.obtain(charSequence, textPaint, i).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(f, f2).setBreakStrategy(zA1W ? 1 : 0).setIncludePad(zA1W).build();
        C24750yX.A0F(dynamicLayoutBuild);
        return dynamicLayoutBuild;
    }
}
