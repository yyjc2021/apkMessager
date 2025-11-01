package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* renamed from: X.99c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1930999c extends ClickableSpan {
    public int A00;
    public Function0 A01;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.A01.invoke();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setColor(this.A00);
    }
}
