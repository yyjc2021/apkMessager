package p000X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hhp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37056Hhp extends Drawable.ConstantState {
    public int A00;
    public int A01;
    public ColorStateList A02;
    public Bitmap A04;
    public Paint A05;
    public PorterDuff.Mode A06;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public ColorStateList A03 = null;
    public PorterDuff.Mode A07 = AnonymousClass522.A08;
    public C41914Jrd A08 = new C41914Jrd();

    public void A00(int i, int i2) {
        this.A04.eraseColor(0);
        Canvas canvasA0S = AbstractC36435HSq.A0S(this.A04);
        C41914Jrd c41914Jrd = this.A08;
        C41914Jrd.A00(canvasA0S, C41914Jrd.A0G, c41914Jrd.A0D, c41914Jrd, i, i2);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.A01;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new AnonymousClass522(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new AnonymousClass522(this);
    }
}
