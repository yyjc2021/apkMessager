package p000X;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9X5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9X5 extends AbstractC187958sr {
    public static final CharacterStyle A01 = new CharacterStyle() { // from class: X.99a
        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            C24750yX.A0G(textPaint, 0);
            textPaint.setAlpha(0);
            textPaint.setShadowLayer(25.0f, 0.0f, 0.0f, AbstractC43351vP.A06(textPaint.getColor(), 254));
        }
    };
    public final AnonymousClass713 A00;

    @NeverInline
    public C9X5(AnonymousClass713 anonymousClass713) {
        C24750yX.A0G(anonymousClass713, 1);
        this.A00 = anonymousClass713;
    }
}
