package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.HiP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37092HiP extends Drawable {
    public int A00;
    public Drawable A01;
    public Drawable A02;

    public C37092HiP(Resources resources, Drawable drawable) throws Resources.NotFoundException {
        this.A01 = drawable;
        Drawable drawable2 = resources.getDrawable(C01892.button_container_shadow);
        if (drawable2 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = drawable2;
        this.A00 = AbstractC36436HSr.A0A(resources);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        this.A02.draw(canvas);
        this.A01.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return new C37055Hho(this);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A01.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A01.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.A01.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        int[] state = this.A01.getState();
        C24750yX.A0C(state);
        return state;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
        this.A02.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.A01.setBounds(i, i2, i3, i4);
        Drawable drawable = this.A02;
        int i5 = this.A00;
        drawable.setBounds(i - i5, i2 - i5, i3 + i5, i4 + i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        C24750yX.A0G(iArr, 0);
        return this.A01.setState(iArr);
    }
}
