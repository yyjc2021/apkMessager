package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;

/* renamed from: X.Hok, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37361Hok extends AbstractC36484HVb {
    public final /* synthetic */ TokenizedAutoCompleteTextView A00;

    public C37361Hok(Drawable drawable, TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView) {
        this.A00 = tokenizedAutoCompleteTextView;
        AbstractC36437HSs.A1G(super.A00);
        super.A00 = drawable;
        drawable.setCallback(this);
    }

    @Override // p000X.AbstractC36484HVb, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int intrinsicHeight;
        int iSave = canvas.save();
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = this.A00;
        if (tokenizedAutoCompleteTextView.getMinHeight() > 0) {
            intrinsicHeight = tokenizedAutoCompleteTextView.getMinHeight();
        } else {
            Drawable drawable = tokenizedAutoCompleteTextView.getCompoundDrawables()[2];
            intrinsicHeight = drawable == null ? 0 : drawable.getIntrinsicHeight();
        }
        canvas.translate(0.0f, AbstractC36435HSq.A01(intrinsicHeight - canvas.getHeight()));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }
}
