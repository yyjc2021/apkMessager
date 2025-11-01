package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.Hjq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37172Hjq extends ClickableSpan {
    public C58462jc A00;
    public InterfaceC44259Ktg A01;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        InterfaceC44259Ktg interfaceC44259Ktg = this.A01;
        if (interfaceC44259Ktg != null) {
            interfaceC44259Ktg.C38(this.A00);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
