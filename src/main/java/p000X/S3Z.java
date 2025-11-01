package p000X;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public final class S3Z extends View {
    public static final int[] A05;
    public static final int[] A06;
    public C56354S2j A00;
    public Boolean A01;
    public Long A02;
    public Runnable A03;
    public Function0 A04;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16842919;
        iArrA1Z[1] = 16842910;
        A05 = iArrA1Z;
        A06 = new int[0];
    }

    public final void A00() {
        this.A04 = null;
        Runnable runnable = this.A03;
        if (runnable != null) {
            removeCallbacks(runnable);
            Runnable runnable2 = this.A03;
            C24750yX.A0F(runnable2);
            runnable2.run();
        } else {
            C56354S2j c56354S2j = this.A00;
            if (c56354S2j != null) {
                c56354S2j.setState(A06);
            }
        }
        C56354S2j c56354S2j2 = this.A00;
        if (c56354S2j2 != null) {
            c56354S2j2.setVisible(false, false);
            unscheduleDrawable(c56354S2j2);
        }
    }

    public final void A01(float f, int i, long j, long j2) {
        C56354S2j c56354S2j = this.A00;
        if (c56354S2j != null) {
            Integer num = c56354S2j.A01;
            if (num == null || num.intValue() != i) {
                c56354S2j.A01 = Integer.valueOf(i);
                c56354S2j.setRadius(i);
            }
            if (f > 1.0f) {
                f = 1.0f;
            }
            long jA02 = TSS.A02(f, j2);
            TVs tVs = c56354S2j.A00;
            if (tVs == null || tVs.A00 != jA02) {
                c56354S2j.A00 = new TVs(jA02);
                c56354S2j.setColor(ColorStateList.valueOf(TSS.A01(jA02)));
            }
            Rect rect = new Rect(0, 0, C09670Ly.A01(AbstractC36440HSv.A00(j)), C09670Ly.A01(AbstractC56224RyX.A03(j)));
            setLeft(rect.left);
            setTop(rect.top);
            setRight(rect.right);
            setBottom(rect.bottom);
            c56354S2j.setBounds(rect);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            A00();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Function0 function0 = this.A04;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void refreshDrawableState() {
    }
}
