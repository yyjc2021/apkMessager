package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.Hjv */
/* loaded from: classes8.dex */
public final class C37177Hjv extends ClickableSpan {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C82663sU A01;
    public final /* synthetic */ J8T A02;

    public C37177Hjv(C82663sU c82663sU, J8T j8t, int i) {
        this.A02 = j8t;
        this.A01 = c82663sU;
        this.A00 = i;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        J8T j8t = this.A02;
        String str = (String) this.A01.A01;
        AbstractC36435HSq.A10(j8t.A01).A05().A0B(j8t.A00, AbstractC93734aB.A0C().setData(C0C4.A04(str).buildUpon().build()));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.A00);
    }
}
