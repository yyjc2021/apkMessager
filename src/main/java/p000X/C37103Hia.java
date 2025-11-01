package p000X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hia, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37103Hia extends Drawable implements Animatable {
    public static final Property A0C = new C37203HkL(Float.TYPE, 7);
    public float A00;
    public ClipDrawable A01;
    public Drawable A02;
    public final float A03;
    public final float A04;
    public final float A05;
    public final float A06;
    public final float A07;
    public final ObjectAnimator A08;
    public final Paint A09;
    public final RectF A0A;
    public final EnumC39886IwV[] A0B;

    public C37103Hia(Context context, Integer num, EnumC39886IwV[] enumC39886IwVArr) throws Resources.NotFoundException {
        C18O.A1L(enumC39886IwVArr, 2, num);
        this.A0B = enumC39886IwVArr;
        Resources resources = context.getResources();
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A09 = paintA0U;
        Integer num2 = C0RG.A00;
        int i = R.attr._name_removed__res_0x7f040b71;
        int i2 = C01872._name_removed__res_0x7f180003;
        if (num == num2) {
            i = R.attr._name_removed__res_0x7f040b70;
            i2 = C01872._name_removed__res_0x7f18038e;
        }
        paintA0U.setColor(AbstractC41984JtF.A02(context, i, i2));
        this.A05 = resources.getDimension(num == num2 ? C01882._name_removed__res_0x7f19000e : C01882._name_removed__res_0x7f19000b);
        float dimension = resources.getDimension(C01882._name_removed__res_0x7f19000e);
        this.A06 = dimension;
        float dimension2 = resources.getDimension(C01882._name_removed__res_0x7f19000e);
        this.A07 = dimension2;
        int length = enumC39886IwVArr.length;
        float f = length;
        float f2 = (f * ((2.0f * dimension2) + dimension)) + dimension;
        this.A04 = f2;
        float f3 = 2.0f * (dimension2 + dimension);
        this.A03 = f3;
        this.A0A = new RectF(0.0f, 0.0f, f2, f3);
        int iA02 = AbstractC41984JtF.A02(context, R.attr._name_removed__res_0x7f040b72, C01872._name_removed__res_0x7f180387);
        int iA022 = AbstractC41984JtF.A02(context, R.attr._name_removed__res_0x7f040b6f, C01872._name_removed__res_0x7f180095);
        AnonymousClass522 anonymousClass522A05 = AbstractC37094HiR.A05(context.getTheme(), resources, C01903.sc_arrow_bold);
        this.A02 = anonymousClass522A05;
        Drawable drawableMutate = anonymousClass522A05.mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        setColorFilter(iA02, mode);
        this.A02 = drawableMutate;
        AnonymousClass522 anonymousClass522A052 = AbstractC37094HiR.A05(context.getTheme(), resources, C01903.sc_arrow_bold);
        anonymousClass522A052.mutate();
        this.A01 = new ClipDrawable(anonymousClass522A052, 5, 1);
        anonymousClass522A052.setColorFilter(iA022, mode);
        Property property = A0C;
        float[] fArrA1a = AbstractC36436HSr.A1a(0.0f, 2);
        fArrA1a[1] = f;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, (Property<C37103Hia, Float>) property, fArrA1a).setDuration(length * 4250);
        this.A08 = duration;
        K1A k1a = new K1A();
        k1a.A00 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        duration.setInterpolator(k1a);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        C24750yX.A0G(canvas, 0);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        float f2 = this.A06;
        float f3 = this.A07;
        float f4 = f2 + f3;
        RectF rectF = this.A0A;
        int i = rectA0J.left;
        rectF.left = i;
        int i2 = rectA0J.top;
        rectF.top = i2;
        int i3 = rectA0J.right;
        rectF.right = i3;
        int i4 = rectA0J.bottom;
        rectF.bottom = i4;
        float f5 = i3 - i;
        float f6 = i4 - i2;
        if (f5 < 0.1f || f6 < 0.1f) {
            return;
        }
        float f7 = f5 / this.A04;
        float f8 = f6 / this.A03;
        float f9 = this.A05;
        canvas.drawRoundRect(rectF, f9 * f7, f9 * f8, this.A09);
        EnumC39886IwV[] enumC39886IwVArr = this.A0B;
        int length = enumC39886IwVArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            float f10 = i5;
            float fMax = Math.max(0.0f, Math.min(1.0f, this.A00 - f10));
            EnumC39886IwV enumC39886IwV = enumC39886IwVArr[i5];
            float f11 = rectA0J.left + (((f10 * (f3 + f4)) + f4) * f7);
            float f12 = rectA0J.top + (f4 * f8);
            float f13 = f3 * f7;
            float f14 = f3 * f8;
            Drawable drawable = this.A02;
            ClipDrawable clipDrawable = this.A01;
            if (drawable != null && clipDrawable != null) {
                drawable.setBounds((int) (f11 - f13), (int) (f12 - f14), (int) (f13 + f11), (int) (f14 + f12));
                clipDrawable.setBounds(drawable.getBounds());
                if (enumC39886IwV == EnumC39886IwV.A05) {
                    f = 90.0f;
                } else if (enumC39886IwV == EnumC39886IwV.A04) {
                    f = 180.0f;
                } else {
                    f = 0.0f;
                    if (enumC39886IwV == EnumC39886IwV.A02) {
                        f = 270.0f;
                    }
                }
                int iSave = canvas.save();
                canvas.rotate(f, f11, f12);
                drawable.draw(canvas);
                clipDrawable.setLevel((int) (10000.0f * (fMax >= 0.97f ? 1.0f : fMax / 0.97f)));
                clipDrawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.A04;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A08.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isRunning()) {
            return;
        }
        ObjectAnimator objectAnimator = this.A08;
        objectAnimator.setCurrentPlayTime(0L);
        C0ID.A00(objectAnimator);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.A00 = 0.0f;
        this.A08.cancel();
    }
}
