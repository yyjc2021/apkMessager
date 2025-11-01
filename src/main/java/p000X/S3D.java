package p000X;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class S3D extends CharacterStyle implements UpdateAppearance {
    public static final int[] A01;
    public final AtomicInteger A00 = new AtomicInteger();

    static {
        int[] iArrA1W = AbstractC56225RyY.A1W();
        // fill-array-data instruction
        iArrA1W[0] = -2136748431;
        iArrA1W[1] = -2131258821;
        iArrA1W[2] = -2131537047;
        A01 = iArrA1W;
    }

    @NeverInline
    public S3D() {
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.bgColor = A01[this.A00.get()];
    }
}
