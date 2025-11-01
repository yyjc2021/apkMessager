package p000X;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.orca.R$drawable.C01892;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.S3c, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56359S3c extends View {
    public PointF A00;
    public S2z A01;
    public C41617JkX A02;
    public TC7 A03;
    public Runnable A04;
    public String A05;
    public List A06;
    public boolean A07;

    public static final PropertyValuesHolder A00(String str) {
        double d;
        double d2;
        double dRandom = Math.random() * 256.0d;
        Keyframe[] keyframeArr = new Keyframe[9];
        int i = 0;
        do {
            float f = i / 9.0f;
            double d3 = (2.0f * f) + dRandom;
            double d4 = (d3 + dRandom) * 0.36602540380000004d;
            double d5 = d3 + d4;
            int i2 = (int) d5;
            if (d5 < i2) {
                i2--;
            }
            double d6 = dRandom + d4;
            int i3 = (int) d6;
            if (d6 < i3) {
                i3--;
            }
            double d7 = (i2 + i3) * 0.21132486539999998d;
            double d8 = d3 - (i2 - d7);
            double d9 = dRandom - (i3 - d7);
            int i4 = 0;
            int i5 = 1;
            if (d8 > d9) {
                i4 = 1;
                i5 = 0;
            }
            double d10 = (d8 - i4) + 0.21132486539999998d;
            double d11 = 0.21132486539999998d + (d9 - i5);
            double d12 = (d8 - 1.0d) + 0.42264973079999996d;
            double d13 = (d9 - 1.0d) + 0.42264973079999996d;
            int i6 = i2 & 255;
            int i7 = i3 & 255;
            short[] sArr = T9J.A02;
            short[] sArr2 = T9J.A01;
            short s = sArr[sArr2[i7] + i6];
            short s2 = sArr[i4 + i6 + sArr2[i5 + i7]];
            short s3 = sArr[i6 + 1 + sArr2[i7 + 1]];
            double d14 = (0.5d - (d8 * d8)) - (d9 * d9);
            double d15 = 0.0d;
            if (d14 < 0.0d) {
                d = 0.0d;
            } else {
                double d16 = d14 * d14;
                C58526TKx c58526TKx = T9J.A00[s];
                d = d16 * d16 * ((c58526TKx.A00 * d8) + (c58526TKx.A01 * d9));
            }
            double d17 = (0.5d - (d10 * d10)) - (d11 * d11);
            if (d17 < 0.0d) {
                d2 = 0.0d;
            } else {
                double d18 = d17 * d17;
                C58526TKx c58526TKx2 = T9J.A00[s2];
                d2 = d18 * d18 * ((c58526TKx2.A00 * d10) + (c58526TKx2.A01 * d11));
            }
            double d19 = (0.5d - (d12 * d12)) - (d13 * d13);
            if (d19 >= 0.0d) {
                double d20 = d19 * d19;
                C58526TKx c58526TKx3 = T9J.A00[s3];
                d15 = d20 * d20 * ((c58526TKx3.A00 * d12) + (c58526TKx3.A01 * d13));
            }
            Keyframe keyframeOfFloat = Keyframe.ofFloat(f, (float) ((d + d2 + d15) * 70.0d));
            C24750yX.A0C(keyframeOfFloat);
            keyframeArr[i] = keyframeOfFloat;
            i++;
        } while (i < 9);
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, (Keyframe[]) Arrays.copyOf(keyframeArr, 9));
        C24750yX.A0C(propertyValuesHolderOfKeyframe);
        return propertyValuesHolderOfKeyframe;
    }

    private final void A01(C57222Sj8 c57222Sj8) {
        Drawable drawable = c57222Sj8.A0A;
        Rect bounds = drawable.getBounds();
        C24750yX.A0C(bounds);
        int i = c57222Sj8.A04;
        int width = (i & 5) == 5 ? (getWidth() - getPaddingRight()) - bounds.width() : getPaddingLeft();
        int height = (i & 80) == 80 ? (getHeight() - getPaddingBottom()) - bounds.height() : getPaddingTop();
        drawable.setBounds(width, height, bounds.width() + width, bounds.height() + height);
        TFF tff = c57222Sj8.A0C;
        tff.A00 = drawable.getBounds().centerX();
        tff.A01 = drawable.getBounds().centerY();
    }

    public static final void A02(C57222Sj8 c57222Sj8, C56359S3c c56359S3c, float f) {
        C57253Sji c57253Sji = c57222Sj8.A0B;
        PointF pointF = c56359S3c.A00;
        C24750yX.A0G(pointF, 1);
        float[] fArr = c57253Sji.A01;
        int length = fArr.length;
        if (length == 1) {
            pointF.set(fArr[0], c57253Sji.A02[0]);
        } else {
            float f2 = f * (length - 1);
            int iA02 = AbstractC066207a.A02((int) f2, 0, length - 2);
            int i = iA02 + 1;
            float f3 = f2 - iA02;
            float f4 = fArr[iA02];
            float f5 = ((fArr[i] - f4) * f3) + f4;
            float[] fArr2 = c57253Sji.A02;
            float f6 = fArr2[iA02];
            pointF.set(f5, ((fArr2[i] - f6) * f3) + f6);
        }
        float fA00 = c57253Sji.A00(f);
        float fA002 = c57253Sji.A00(1.0f);
        TFF tff = c57222Sj8.A0C;
        C24750yX.A0C(c56359S3c.getResources());
        tff.A05 = C0CS.A03(r1, pointF.x);
        tff.A06 = C0CS.A03(r1, pointF.y);
        tff.A02 = c57222Sj8.A00 + (fA00 - fA002);
        float f7 = f * c57222Sj8.A01;
        tff.A03 = f7;
        tff.A04 = f7;
        c56359S3c.invalidate();
    }

    public static final void A03(C57222Sj8 c57222Sj8, C56359S3c c56359S3c, long j) {
        S2z s2z = c56359S3c.A01;
        s2z.removeMessages(2, c57222Sj8);
        s2z.removeMessages(1, c57222Sj8);
        s2z.sendMessageDelayed(Message.obtain(s2z, 2, 0, 0, c57222Sj8), j);
    }

    public static final void A04(C57222Sj8 c57222Sj8, C56359S3c c56359S3c, TC7 tc7) {
        S2z s2z = c56359S3c.A01;
        s2z.removeMessages(1, c57222Sj8);
        c57222Sj8.A0D = tc7;
        s2z.sendMessageDelayed(Message.obtain(s2z, 1, 0, 0, c57222Sj8), c57222Sj8.A07);
    }

    public final void A05(Path path, float f, float f2, int i, long j, boolean z) {
        Drawable drawable = getContext().getDrawable(C01892.ig_msgr_power_ups_heart);
        if (drawable == null) {
            throw AnonymousClass001.A0T("Could not load heart drawable.");
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.setCallback(this);
        PathMeasure pathMeasure = new PathMeasure(path, false);
        C57253Sji c57253Sji = new C57253Sji();
        float length = pathMeasure.getLength();
        int i2 = ((int) (length / 1.0f)) + 1;
        c57253Sji.A01 = new float[i2];
        c57253Sji.A02 = new float[i2];
        c57253Sji.A00 = new float[i2];
        float[] fArr = new float[2];
        float[] fArr2 = new float[2];
        for (int i3 = 0; i3 < i2; i3++) {
            pathMeasure.getPosTan((i3 * length) / (i2 - 1), fArr, fArr2);
            c57253Sji.A01[i3] = fArr[0];
            c57253Sji.A02[i3] = fArr[1];
            c57253Sji.A00[i3] = ((((float) Math.atan2(fArr2[1], fArr2[0])) / 3.1415927f) * 180.0f) + 90.0f;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(A00("x"), A00("y"));
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        valueAnimatorOfPropertyValuesHolder.setDuration(ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS);
        valueAnimatorOfPropertyValuesHolder.setRepeatMode(2);
        valueAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        C57222Sj8 c57222Sj8 = new C57222Sj8();
        c57222Sj8.A0A = drawable;
        c57222Sj8.A04 = i;
        c57222Sj8.A0B = c57253Sji;
        c57222Sj8.A00 = f2;
        c57222Sj8.A01 = f;
        c57222Sj8.A05 = 1000L;
        c57222Sj8.A07 = j;
        c57222Sj8.A0G = z;
        c57222Sj8.A06 = 3000L;
        c57222Sj8.A09 = valueAnimatorOfPropertyValuesHolder;
        TFF tff = new TFF();
        tff.A05 = 0.0f;
        tff.A06 = 0.0f;
        tff.A02 = 0.0f;
        tff.A03 = 1.0f;
        tff.A04 = 1.0f;
        tff.A00 = 0.0f;
        tff.A01 = 0.0f;
        c57222Sj8.A0C = tff;
        c57222Sj8.A0E = true;
        c57222Sj8.A0F = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new C42067Jus(2, drawable, c57222Sj8, this));
        A02(c57222Sj8, this, 0.0f);
        A01(c57222Sj8);
        this.A06.add(c57222Sj8);
        invalidate();
        if (this.A02.A01) {
            A03(c57222Sj8, this, 0L);
        } else {
            this.A07 = true;
        }
    }

    public final void A06(TC7 tc7) {
        ValueAnimator valueAnimator;
        if (getWindowToken() == null) {
            this.A03 = tc7;
            return;
        }
        S2z s2z = this.A01;
        s2z.removeMessages(1);
        for (C57222Sj8 c57222Sj8 : this.A06) {
            if (!c57222Sj8.A0F) {
                if (s2z.hasMessages(2, c57222Sj8) || (valueAnimator = c57222Sj8.A08) == null || valueAnimator.isRunning()) {
                    c57222Sj8.A0D = tc7;
                } else {
                    A04(c57222Sj8, this, tc7);
                }
            }
        }
    }

    public final boolean A07() {
        if (getWindowToken() == null) {
            return false;
        }
        S2z s2z = this.A01;
        return (s2z.hasMessages(1) || s2z.hasMessages(2)) ? false : true;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-621448613);
        super.onAttachedToWindow();
        S2z s2z = this.A01;
        s2z.A01 = this;
        Message message = s2z.A00;
        if (message != null) {
            s2z.handleMessage(message);
        }
        C0DX.A0C(-1855042483, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-400503078);
        super.onDetachedFromWindow();
        this.A01.A01 = null;
        C0DX.A0C(1145748163, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        for (C57222Sj8 c57222Sj8 : this.A06) {
            if (!c57222Sj8.A0E) {
                int iSave = canvas.save();
                try {
                    canvas.translate(c57222Sj8.A02, c57222Sj8.A03);
                    c57222Sj8.A0C.A00(canvas);
                    c57222Sj8.A0A.draw(canvas);
                } finally {
                    canvas.restoreToCount(iSave);
                }
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            A01((C57222Sj8) it.next());
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        C41617JkX.A00(this.A02);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(1274900244);
        super.onWindowVisibilityChanged(i);
        C41617JkX c41617JkX = this.A02;
        c41617JkX.A00 = i;
        C41617JkX.A00(c41617JkX);
        C0DX.A0C(-43385045, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        List list = this.A06;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(((C57222Sj8) it.next()).A0A, drawable)) {
                    break;
                }
            }
            if (!super.verifyDrawable(drawable)) {
                break;
            }
            return false;
        }
        if (!super.verifyDrawable(drawable)) {
        }
        return true;
    }
}
