package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.StyleSpan;

/* renamed from: X.65S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C65S extends StyleSpan implements C65R {
    public final Context A00;

    public C65S(Context context) {
        super(0);
        this.A00 = context;
    }

    @Override // android.text.style.StyleSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setTypeface(AbstractC49822Hj.A04(C29T.A03).A00(this.A00));
    }
}
