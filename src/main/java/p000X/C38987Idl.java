package p000X;

import android.text.TextPaint;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Idl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38987Idl extends AbstractC37168Hjm {
    public final Function0 A00;

    public C38987Idl(Function0 function0) {
        this.A02 = false;
        super.A00 = null;
        this.A01 = null;
        this.A00 = function0;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.A00.invoke();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
