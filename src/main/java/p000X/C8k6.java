package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8k6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8k6 extends Drawable {
    public static final C865641e A09 = C865641e.A03(40.0d, 7.0d);
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;
    public boolean A04;
    public final Context A05;
    public final Paint A06;
    public final Paint A07;
    public final C113475Ty A08;

    public C8k6(Context context, C113465Tw c113465Tw) {
        C24750yX.A0G(c113465Tw, 2);
        C865641e c865641e = A09;
        C24750yX.A0G(c865641e, 3);
        this.A05 = context;
        this.A04 = true;
        this.A03 = true;
        this.A00 = 0;
        this.A01 = -1;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A0A(new HU3() { // from class: X.8k7
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty2) {
                this.A00.invalidateSelf();
            }
        });
        c113475Ty.A06(0.0d);
        c113475Ty.A05 = true;
        c113475Ty.A09(c865641e);
        this.A08 = c113475Ty;
        this.A06 = new Paint(1);
        this.A07 = new Paint(1);
        this.A02 = this.A05.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Rect bounds = getBounds();
        C24750yX.A0C(bounds);
        int i = this.A00;
        if (i != 0) {
            Paint paint = this.A06;
            paint.setColor(i);
            canvas.drawRect(bounds.left, r1 - this.A02, bounds.right, bounds.bottom, paint);
        }
        C5Tz c5Tz = this.A08.A09;
        if (((float) c5Tz.A00) > 0.0f) {
            Paint paint2 = this.A07;
            paint2.setColor(this.A01);
            float f = bounds.left;
            canvas.drawRect(f, bounds.bottom - this.A02, f + (bounds.width() * ((float) c5Tz.A00)), bounds.bottom, paint2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onLevelChange(int i) {
        boolean z;
        float f = i / 10000.0f;
        boolean z2 = false;
        if (this.A04) {
            z = f >= ((float) this.A08.A09.A00);
        }
        if (this.A03 && f < ((float) this.A08.A09.A00)) {
            z2 = true;
        }
        if (z || z2) {
            this.A08.A07(f);
            return true;
        }
        C113475Ty c113475Ty = this.A08;
        c113475Ty.A06(f);
        c113475Ty.A02();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
