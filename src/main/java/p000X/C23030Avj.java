package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Avj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23030Avj extends ClickableSpan {

    /* renamed from: $t */
    public final int f1039$t;
    public final int A00;
    public final Object A01;

    public C23030Avj(Function0 function0, int i, int i2) {
        this.f1039$t = i2;
        this.A01 = function0;
        this.A00 = i;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        switch (this.f1039$t) {
            case 0:
            case 1:
            case 2:
                AbstractC22352AkD.A1R(this.A01);
                break;
            default:
                super.onClick(view);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        switch (this.f1039$t) {
            case 0:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(this.A00);
                textPaint.setUnderlineText(false);
                break;
            case 1:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(this.A00);
                textPaint.setUnderlineText(false);
                break;
            case 2:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(this.A00);
                textPaint.setUnderlineText(false);
                textPaint.setFakeBoldText(true);
                break;
            default:
                super.updateDrawState(textPaint);
                break;
        }
    }
}
