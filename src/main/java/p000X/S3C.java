package p000X;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* loaded from: classes11.dex */
public final class S3C extends CharacterStyle implements UpdateAppearance {
    public SZ6 A00;

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            SZ6 sz6 = this.A00;
            if (C24750yX.areEqual(sz6, C56430S6d.A00)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(sz6 instanceof C56429S6c)) {
                throw C18N.A16();
            }
            AbstractC36435HSq.A1Q(textPaint);
            C56429S6c c56429S6c = (C56429S6c) sz6;
            textPaint.setStrokeWidth(c56429S6c.A01);
            textPaint.setStrokeMiter(c56429S6c.A00);
            textPaint.setStrokeJoin(Paint.Join.MITER);
            textPaint.setStrokeCap(c56429S6c.A02 == 0 ? Paint.Cap.BUTT : Paint.Cap.SQUARE);
            textPaint.setPathEffect(null);
        }
    }
}
