package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class Hz4 extends C111655Li {
    public final /* synthetic */ AbstractC37944I1o A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hz4(Drawable drawable, AbstractC37944I1o abstractC37944I1o) {
        super(drawable);
        this.A00 = abstractC37944I1o;
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!isVisible()) {
            setVisible(true, false);
        }
        super.draw(canvas);
    }
}
