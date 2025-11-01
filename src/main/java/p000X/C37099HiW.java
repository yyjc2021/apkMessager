package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ScaleDrawable;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;

/* renamed from: X.HiW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37099HiW extends Drawable {
    public static final EnumC40021Iyl A0A = EnumC40021Iyl.BIG;
    public int A00;
    public Drawable A02;
    public EnumC40021Iyl A03;
    public Drawable A06;
    public final Resources A07;
    public final Paint A08;
    public final Rect A09;
    public boolean A05 = true;
    public Integer A04 = AbstractC22354AkF.A0r();
    public int A01 = 0;

    public C37099HiW() throws Resources.NotFoundException {
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A08 = paintA0V;
        this.A09 = AbstractC36435HSq.A0Y();
        Resources resources = FbInjector.A00().getResources();
        this.A07 = resources;
        A02(A0A);
        paintA0V.setColor(resources.getColor(C01872._name_removed__res_0x7f1801ae));
    }

    public static int A00(C37099HiW c37099HiW) {
        Resources resources = c37099HiW.A07;
        EnumC40021Iyl enumC40021Iyl = c37099HiW.A03;
        return c37099HiW.A05 ? enumC40021Iyl.A00(resources) : (AbstractC36435HSq.A0J(resources, enumC40021Iyl.fillSizeDimen) / 2) * 2;
    }

    public static void A01(C37099HiW c37099HiW) throws Resources.NotFoundException {
        Drawable drawable;
        int iA00;
        if (!c37099HiW.A05) {
            c37099HiW.A06 = null;
            return;
        }
        Resources resources = c37099HiW.A07;
        Drawable drawable2 = resources.getDrawable(c37099HiW.A03.shadowDrawableResource);
        c37099HiW.A06 = drawable2;
        if (drawable2.getIntrinsicHeight() != c37099HiW.A06.getIntrinsicWidth()) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(c37099HiW.A06.getIntrinsicWidth(), c37099HiW.A06.getIntrinsicHeight(), "Shadow height is different than its width: width=", ", height="));
        }
        EnumC40021Iyl enumC40021Iyl = c37099HiW.A03;
        if (enumC40021Iyl == EnumC40021Iyl.MEDIUM) {
            iA00 = (int) (resources.getDimension(enumC40021Iyl.fillSizeDimen) + (resources.getDimension(C01882._name_removed__res_0x7f190004) * 2.0f));
            float f = iA00;
            drawable = new ScaleDrawable(c37099HiW.A06, 0, f, f).getDrawable();
            c37099HiW.A06 = drawable;
            Preconditions.checkNotNull(drawable);
        } else {
            if (AbstractC36435HSq.A0D(c37099HiW.A06.getIntrinsicWidth(), c37099HiW.A03.A00(resources)) >= 2) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(c37099HiW.A03.A00(resources), c37099HiW.A06.getIntrinsicWidth(), "Unexpected shadow width: Expected ", " but is actually "));
            }
            drawable = c37099HiW.A06;
            iA00 = A00(c37099HiW);
        }
        AbstractC36441HSw.A0O(drawable, c37099HiW, iA00);
    }

    public void A02(EnumC40021Iyl enumC40021Iyl) throws Resources.NotFoundException {
        this.A03 = enumC40021Iyl;
        this.A00 = AbstractC36435HSq.A07(this.A07.getDimension(enumC40021Iyl.fillSizeDimen) / 2.0f);
        A01(this);
        Drawable drawable = this.A02;
        if (drawable != null) {
            AbstractC36441HSw.A0O(drawable, this, drawable.getIntrinsicHeight());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.translate(AbstractC36435HSq.A0G(bounds.width(), getIntrinsicWidth(), bounds.left), AbstractC36435HSq.A0G(bounds.height(), getIntrinsicHeight(), bounds.top));
        Drawable drawable = this.A06;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        float fA01 = AbstractC36435HSq.A01(A00(this));
        canvas.drawCircle(fA01, fA01, this.A00, this.A08);
        Drawable drawable2 = this.A02;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Rect bounds2 = getBounds();
        canvas.translate(-AbstractC36435HSq.A0G(bounds2.width(), getIntrinsicWidth(), bounds2.left), -AbstractC36435HSq.A0G(bounds2.height(), getIntrinsicHeight(), bounds2.top));
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Resources resources = this.A07;
        EnumC40021Iyl enumC40021Iyl = this.A03;
        return this.A05 ? enumC40021Iyl.A00(resources) : (AbstractC36435HSq.A0J(resources, enumC40021Iyl.fillSizeDimen) / 2) * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Resources resources = this.A07;
        EnumC40021Iyl enumC40021Iyl = this.A03;
        return this.A05 ? enumC40021Iyl.A00(resources) : (AbstractC36435HSq.A0J(resources, enumC40021Iyl.fillSizeDimen) / 2) * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A08.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
