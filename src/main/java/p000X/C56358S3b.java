package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.S3b, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56358S3b extends View {
    public float A00;
    public C56353S2i A01;
    public C41617JkX A02;
    public Runnable A03;
    public Runnable A04;
    public Function1 A05;
    public boolean A06;

    private final C56353S2i A00() {
        C56353S2i c56353S2i = this.A01;
        if (c56353S2i != null) {
            return c56353S2i;
        }
        C56353S2i c56353S2i2 = (C56353S2i) this.A05.invoke(AbstractC93734aB.A0B(this));
        float f = this.A00;
        if (c56353S2i2.A01 != f) {
            c56353S2i2.A01 = f;
            c56353S2i2.A0H = true;
            c56353S2i2.invalidateSelf();
        }
        Resources resources = getResources();
        C24750yX.A0C(resources);
        float fA03 = C0CS.A03(resources, 1.0f);
        if (c56353S2i2.A02 != fA03) {
            c56353S2i2.A02 = fA03;
            c56353S2i2.A0H = true;
            c56353S2i2.invalidateSelf();
        }
        c56353S2i2.setCallback(this);
        this.A01 = c56353S2i2;
        return c56353S2i2;
    }

    public static final void A01(C56358S3b c56358S3b) {
        C56353S2i c56353S2i = c56358S3b.A01;
        if (c56353S2i != null) {
            C62D c62d = c56353S2i.A0F;
            if (c62d == null) {
                c62d = new C62D(C56353S2i.A0I, c56353S2i, 0);
                c62d.A07 = null;
                c62d.A05 = Float.MAX_VALUE;
                C62G c62g = new C62G(0.0f);
                c62d.A07 = c62g;
                c62d.A04 = 0.00390625f;
                c62g.A02(0.25f);
                c62g.A03(100.0f);
                c56353S2i.A0F = c62d;
            }
            c62d.A03 = 15.0f;
            c62d.A03();
            Runnable runnable = c56358S3b.A03;
            c56358S3b.removeCallbacks(runnable);
            c56358S3b.postDelayed(runnable, 2500L);
        }
    }

    public final void A02() {
        if (!this.A02.A01) {
            this.A06 = true;
            return;
        }
        this.A06 = false;
        C56353S2i c56353S2iA00 = A00();
        C62D c62d = c56353S2iA00.A0F;
        if (c62d != null) {
            c62d.A02();
        }
        c56353S2iA00.A0F = null;
        if (c56353S2iA00.A00 != 0.0f) {
            c56353S2iA00.A00 = 0.0f;
            c56353S2iA00.invalidateSelf();
        }
        removeCallbacks(this.A04);
        A01(this);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        C56353S2i c56353S2i = this.A01;
        if (c56353S2i != null) {
            c56353S2i.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        A00().setBounds(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        C41617JkX.A00(this.A02);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(355341416);
        super.onWindowVisibilityChanged(i);
        C41617JkX c41617JkX = this.A02;
        c41617JkX.A00 = i;
        C41617JkX.A00(c41617JkX);
        C0DX.A0C(-840514723, iA06);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        return drawable.equals(this.A01) || super.verifyDrawable(drawable);
    }
}
