package p000X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* renamed from: X.99o, reason: invalid class name */
/* loaded from: classes5.dex */
public class C99o extends URLSpan {
    public int A00;
    public Typeface A01;
    public boolean A02;
    public boolean A03;
    public final C273418w A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C99o(String str) {
        super(str);
        C24750yX.A0G(str, 1);
        this.A04 = C273518x.A00(164164);
        this.A00 = -16776961;
        this.A03 = true;
        this.A02 = true;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        C273418w.A0G(this.A04);
        super.onClick(view);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setColor(this.A00);
        Typeface typeface = this.A01;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        textPaint.setUnderlineText(this.A03);
        textPaint.setFakeBoldText(this.A02);
    }
}
