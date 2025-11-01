package p000X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Avl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23032Avl extends ClickableSpan {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C140706i8 A01;
    public final /* synthetic */ WeakReference A02;
    public final /* synthetic */ Function0 A03;

    public C23032Avl(C140706i8 c140706i8, WeakReference weakReference, Function0 function0, int i) {
        this.A02 = weakReference;
        this.A01 = c140706i8;
        this.A03 = function0;
        this.A00 = i;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        if (this.A02.get() != null) {
            this.A01.A01(null, 4L, 2L);
            this.A03.invoke();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.A00);
        textPaint.setTypeface(Typeface.create(textPaint.getTypeface(), 1));
    }
}
