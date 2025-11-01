package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.forked.viewer.model.ViewerInfo;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVoteModel;

/* renamed from: X.Hil, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC37114Hil extends Drawable implements Drawable.Callback, View.OnTouchListener {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public Context A09;
    public Drawable A0A;
    public Drawable A0B;
    public C1Ae A0C;
    public C40291J8m A0D;
    public FbSliderVoteModel A0E;
    public ViewOnTouchListenerC37115Him A0F;
    public C37109Hig A0G;

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil) {
        String str;
        float f;
        C2CD c2cdA00;
        C40291J8m c40291J8m;
        float f2;
        boolean z;
        int i;
        FbSliderVoteModel fbSliderVoteModel = viewOnTouchListenerC37114Hil.A0E;
        ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him = viewOnTouchListenerC37114Hil.A0F;
        if (fbSliderVoteModel != null) {
            ViewerInfo viewerInfo = fbSliderVoteModel.A01;
            C24750yX.A0G(fbUserSession, 0);
            C37123Hiu c37123Hiu = viewOnTouchListenerC37115Him.A0F;
            C37116Hin c37116Hin = c37123Hiu.A05;
            C2DT c2dt = (C2DT) C273418w.A0D(c37116Hin.A04);
            if (viewerInfo == null) {
                c2cdA00 = null;
            } else {
                String str2 = viewerInfo.A01;
                Uri uri = C0CP.A00;
                c2cdA00 = C2CD.A00(str2 != null ? Uri.parse(str2) : null);
            }
            c2dt.A09(c2cdA00, C37116Hin.A05).DDv(new IE6(c37116Hin, 2), C273418w.A0E(c37116Hin.A02));
            c37123Hiu.invalidateSelf();
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            FbUserSession fbUserSessionA0A = ECJ.A0A(viewOnTouchListenerC37115Him.A0E);
            C37123Hiu c37123Hiu2 = viewOnTouchListenerC37115Him.A0F;
            C24750yX.A0G(fbUserSessionA0A, 0);
            Integer num2 = c37123Hiu2.A07;
            if (num2 == null) {
                c37123Hiu2.A07 = num;
                c37123Hiu2.A08 = null;
                c37123Hiu2.A06.A03();
            } else {
                if (num2 != num) {
                    c37123Hiu2.A08 = num2;
                    c37123Hiu2.A07 = num;
                    C113475Ty c113475Ty = c37123Hiu2.A06;
                    c113475Ty.A06(0.0d);
                    c113475Ty.A04();
                }
                c40291J8m = viewOnTouchListenerC37114Hil.A0D;
                if (c40291J8m != null || (i = c40291J8m.A04) == -1) {
                    FbSliderVoteModel fbSliderVoteModel2 = viewOnTouchListenerC37114Hil.A0E;
                    C24750yX.A0F(fbSliderVoteModel2);
                    f2 = fbSliderVoteModel2.A00;
                } else {
                    float f3 = c40291J8m.A00;
                    if (f3 < 0.0f || f3 > 1.0f) {
                        float f4 = c40291J8m.A01;
                        FbSliderVoteModel fbSliderVoteModel3 = viewOnTouchListenerC37114Hil.A0E;
                        C24750yX.A0F(fbSliderVoteModel3);
                        f2 = ((i * f4) + fbSliderVoteModel3.A00) / (i + 1);
                    } else {
                        f2 = c40291J8m.A01;
                    }
                }
                z = viewOnTouchListenerC37115Him.A0M;
                viewOnTouchListenerC37115Him.A0N = !z;
                viewOnTouchListenerC37115Him.A0M = true;
                viewOnTouchListenerC37115Him.A03 = f2;
                if (!z) {
                    viewOnTouchListenerC37115Him.A0J.A04();
                }
            }
            c37123Hiu2.invalidateSelf();
            c40291J8m = viewOnTouchListenerC37114Hil.A0D;
            if (c40291J8m != null) {
                FbSliderVoteModel fbSliderVoteModel22 = viewOnTouchListenerC37114Hil.A0E;
                C24750yX.A0F(fbSliderVoteModel22);
                f2 = fbSliderVoteModel22.A00;
                z = viewOnTouchListenerC37115Him.A0M;
                viewOnTouchListenerC37115Him.A0N = !z;
                viewOnTouchListenerC37115Him.A0M = true;
                viewOnTouchListenerC37115Him.A03 = f2;
                if (!z) {
                }
            }
        } else {
            C40291J8m c40291J8m2 = viewOnTouchListenerC37114Hil.A0D;
            if (c40291J8m2 == null || (str = c40291J8m2.A05) == null) {
                str = "\u1f60d";
            }
            C37123Hiu c37123Hiu3 = viewOnTouchListenerC37115Him.A0F;
            FbUserSession fbUserSession2 = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(c37123Hiu3.A02);
            C37097HiU c37097HiU = c37123Hiu3.A03;
            C24750yX.A0G(fbUserSessionA04, 0);
            SpannableString spannableStringA0d = AbstractC36435HSq.A0d(str);
            Spannable spannable = c37097HiU.A03;
            if (spannable == null || !spannable.equals(spannableStringA0d)) {
                c37097HiU.A03 = spannableStringA0d;
                C37097HiU.A00(c37097HiU);
                c37097HiU.invalidateSelf();
            }
            c37123Hiu3.invalidateSelf();
            Integer num3 = C0RG.A00;
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(num3, 1);
            C37123Hiu c37123Hiu4 = viewOnTouchListenerC37115Him.A0F;
            c37123Hiu4.A07 = num3;
            c37123Hiu4.A08 = null;
            c37123Hiu4.A06.A03();
            c37123Hiu4.invalidateSelf();
            viewOnTouchListenerC37115Him.A0N = false;
            viewOnTouchListenerC37115Him.A0M = false;
        }
        viewOnTouchListenerC37115Him.invalidateSelf();
        FbSliderVoteModel fbSliderVoteModel4 = viewOnTouchListenerC37114Hil.A0E;
        if (fbSliderVoteModel4 != null) {
            f = fbSliderVoteModel4.A00;
        } else {
            C40291J8m c40291J8m3 = viewOnTouchListenerC37114Hil.A0D;
            if (c40291J8m3 != null) {
                f = c40291J8m3.A00;
                if (f < 0.0f || f > 1.0f) {
                    f = 0.1f;
                }
            }
        }
        viewOnTouchListenerC37115Him.A00 = f;
        C37123Hiu c37123Hiu5 = viewOnTouchListenerC37115Him.A0F;
        int iA00 = ViewOnTouchListenerC37115Him.A00(f, viewOnTouchListenerC37115Him.A0A, viewOnTouchListenerC37115Him.A09);
        C37084HiH c37084HiH = c37123Hiu5.A04;
        c37084HiH.A02 = iA00;
        c37084HiH.invalidateSelf();
        c37123Hiu5.invalidateSelf();
        viewOnTouchListenerC37115Him.invalidateSelf();
        viewOnTouchListenerC37114Hil.invalidateSelf();
    }

    public static final boolean A01(ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil) {
        String str;
        C40291J8m c40291J8m = viewOnTouchListenerC37114Hil.A0D;
        return (c40291J8m == null || (str = c40291J8m.A07) == null || str.length() == 0) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        this.A0A.draw(canvas);
        this.A0F.draw(canvas);
        if (A01(this)) {
            this.A0G.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i;
        int i2;
        int i3 = this.A01;
        if (i3 > 0) {
            return i3;
        }
        int intrinsicHeight = this.A0F.getIntrinsicHeight();
        if (A01(this)) {
            i = this.A05 + this.A0G.A01.A00 + this.A07 + intrinsicHeight;
            i2 = this.A02;
        } else {
            i = this.A06 + intrinsicHeight;
            i2 = this.A03;
        }
        return i + i2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0I(view, motionEvent);
        return this.A0F.onTouch(view, motionEvent);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A0A.setAlpha(i);
        this.A0F.setAlpha(i);
        this.A0G.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        int i5 = (i + i3) / 2;
        int i6 = (i2 + i4) / 2;
        int intrinsicHeight = getIntrinsicHeight() / 2;
        int i7 = i6 - intrinsicHeight;
        int i8 = i6 + intrinsicHeight;
        this.A0A.setBounds(i, i7, i3, i8);
        Drawable drawable = this.A0B;
        int i9 = this.A08;
        drawable.setBounds(i - i9, i7 - i9, i3 + i9, i9 + i8);
        ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him = this.A0F;
        int i10 = this.A04;
        int i11 = i + i10;
        int intrinsicHeight2 = viewOnTouchListenerC37115Him.getIntrinsicHeight();
        boolean zA01 = A01(this);
        int i12 = zA01 ? this.A02 : this.A03;
        float f = this.A00;
        viewOnTouchListenerC37115Him.setBounds(i11, i8 - ((int) ((intrinsicHeight2 + i12) * f)), i3 - i10, i8 - ((int) ((zA01 ? this.A02 : this.A03) * f)));
        if (A01(this)) {
            int i13 = this.A05;
            float intrinsicHeight3 = i13 + this.A07 + viewOnTouchListenerC37115Him.getIntrinsicHeight() + this.A02;
            float f2 = this.A00;
            C37109Hig c37109Hig = this.A0G;
            int i14 = c37109Hig.A01.A02 / 2;
            c37109Hig.setBounds(i5 - i14, ((int) (i13 * f2)) + i7, i5 + i14, i7 + ((int) ((i13 + (r9 - ((int) (intrinsicHeight3 * f2)))) * f2)));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A0A.setColorFilter(colorFilter);
        this.A0F.setColorFilter(colorFilter);
        this.A0G.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
