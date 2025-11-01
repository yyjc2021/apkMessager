package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01925;

/* renamed from: X.Hii, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37111Hii extends Drawable implements Drawable.Callback {
    public int A00;
    public Context A01;
    public Drawable A02;
    public HandlerC37152HjW A03;
    public JOo A04;
    public C40698JOq A05;
    public Integer A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public float A0B;
    public float A0C;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(C37111Hii c37111Hii) {
        InterfaceC76573fZ interfaceC76573fZ;
        Drawable drawable = c37111Hii.A02;
        if (drawable != 0) {
            int iCenterX = c37111Hii.getBounds().centerX();
            if (drawable.getBounds().isEmpty()) {
                drawable.setBounds(0, 0, 1, 1);
            }
            if (!(drawable instanceof InterfaceC76573fZ) || (interfaceC76573fZ = (InterfaceC76573fZ) drawable) == null || !interfaceC76573fZ.isPlaying() || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
                return;
            }
            c37111Hii.A08 = false;
            Integer num = c37111Hii.A06;
            Integer num2 = C0RG.A00;
            int iA01 = AbstractC22355AkG.A01(c37111Hii);
            int i = c37111Hii.A00;
            if (num == num2) {
                i /= 2;
            }
            int iMin = Math.min(iA01 - i, C0CS.A00(c37111Hii.A01, 200.0f));
            int intrinsicHeight = (drawable.getIntrinsicHeight() * iMin) / drawable.getIntrinsicWidth();
            c37111Hii.A0B = iCenterX - (iMin / 2);
            c37111Hii.A0C = (c37111Hii.getBounds().top - intrinsicHeight) + C0CS.A00(r4, 2.0f);
            drawable.setBounds(0, 0, iMin, intrinsicHeight);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A01() {
        InterfaceC76573fZ interfaceC76573fZ;
        InterfaceC76573fZ interfaceC76573fZ2;
        int i;
        InterfaceC76573fZ interfaceC76573fZ3;
        InterfaceC76573fZ interfaceC76573fZ4;
        Integer num = AbstractC22355AkG.A01(this) < C0CS.A00(this.A01, 50.0f) ? C0RG.A00 : C0RG.A01;
        if (this.A06 != num) {
            this.A06 = num;
            Object obj = this.A02;
            if (obj != null) {
                if ((obj instanceof InterfaceC76573fZ) && (interfaceC76573fZ4 = (InterfaceC76573fZ) obj) != null) {
                    interfaceC76573fZ4.stop();
                }
                this.A02 = null;
                invalidateSelf();
            }
            this.A0A = false;
        }
        Object obj2 = this.A02;
        if (obj2 == null) {
            if (!this.A0A) {
                this.A09 = true;
                C40698JOq c40698JOq = this.A05;
                if (c40698JOq != null) {
                    Integer num2 = this.A06;
                    JOo jOo = this.A04;
                    C24750yX.A0G(num2, 0);
                    C24750yX.A0G(jOo, 1);
                    int iIntValue = num2.intValue();
                    if (iIntValue == 0) {
                        i = C01925.ig_msgr_power_ups_flare_sm;
                    } else {
                        if (iIntValue != 1) {
                            throw C18N.A16();
                        }
                        i = C01925.ig_msgr_power_ups_flare_lg;
                    }
                    Drawable drawable = c40698JOq.A00.getDrawable(i);
                    C37111Hii c37111Hii = jOo.A00;
                    if (c37111Hii.A06 == num2 && c37111Hii.A02 == null) {
                        if (drawable == 0) {
                            c37111Hii.A0A = true;
                        } else {
                            c37111Hii.A02 = drawable;
                            drawable.setCallback(c37111Hii);
                            c37111Hii.A08 = true;
                            if (c37111Hii.A09) {
                                c37111Hii.A09 = false;
                                A00(c37111Hii);
                                if ((drawable instanceof InterfaceC76573fZ) && (interfaceC76573fZ3 = (InterfaceC76573fZ) drawable) != null) {
                                    interfaceC76573fZ3.ChI();
                                }
                                c37111Hii.invalidateSelf();
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        if ((obj2 instanceof InterfaceC76573fZ) && (interfaceC76573fZ2 = (InterfaceC76573fZ) obj2) != null && interfaceC76573fZ2.isPlaying()) {
            return false;
        }
        if ((obj2 instanceof InterfaceC76573fZ) && (interfaceC76573fZ = (InterfaceC76573fZ) obj2) != null) {
            interfaceC76573fZ.ChI();
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        InterfaceC76573fZ interfaceC76573fZ;
        C24750yX.A0G(canvas, 0);
        Drawable drawable = this.A02;
        if (drawable != 0) {
            if ((drawable instanceof InterfaceC76573fZ) && (interfaceC76573fZ = (InterfaceC76573fZ) drawable) != null && interfaceC76573fZ.BXc()) {
                return;
            }
            if (this.A08) {
                A00(this);
            }
            float f = this.A0B;
            float f2 = this.A0C;
            int iSave = canvas.save();
            canvas.translate(f, f2);
            try {
                drawable.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        if (drawable.equals(this.A02)) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A08 = true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0I(drawable, runnable);
        if (drawable.equals(this.A02)) {
            scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C24750yX.A0I(drawable, runnable);
        if (drawable.equals(this.A02)) {
            unscheduleSelf(runnable);
        }
    }
}
