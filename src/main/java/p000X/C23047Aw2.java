package p000X;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Aw2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23047Aw2 extends ViewOutlineProvider {

    /* renamed from: $t */
    public final int f1043$t;
    public final int A00;
    public final Object A01;

    @NeverInline
    public C23047Aw2(int i, int i2, Object obj) {
        this.f1043$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int i;
        if (this.f1043$t != 0) {
            C24750yX.A0G(outline, 1);
            outline.setRoundRect(((Drawable) this.A01).copyBounds(), this.A00);
            return;
        }
        boolean zA0Q = C24750yX.A0Q(0, view, outline);
        int iIntValue = ((C24952Bo5) this.A01).A00.intValue();
        if (iIntValue == 0) {
            i = -this.A00;
        } else {
            if (iIntValue != zA0Q) {
                throw C18N.A16();
            }
            i = 0;
        }
        int i2 = this.A00;
        outline.setRect(new Rect(-i2, i, view.getWidth() + i2, view.getHeight()));
    }
}
