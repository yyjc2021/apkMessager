package p000X;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S2z extends Handler {
    public Message A00;
    public C56359S3c A01;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C57222Sj8 c57222Sj8;
        ViewGroup viewGroup;
        C24750yX.A0G(message, 0);
        C56359S3c c56359S3c = this.A01;
        if (c56359S3c == null) {
            this.A00 = message;
            return;
        }
        this.A00 = null;
        Object obj = message.obj;
        if (!(obj instanceof C57222Sj8) || (c57222Sj8 = (C57222Sj8) obj) == null) {
            return;
        }
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                S2z s2z = c56359S3c.A01;
                s2z.removeMessages(2, c57222Sj8);
                s2z.removeMessages(1, c57222Sj8);
                ValueAnimator valueAnimator = c57222Sj8.A08;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                c57222Sj8.A0E = true;
                c57222Sj8.A0F = false;
                c56359S3c.invalidate();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(2.0f));
                valueAnimatorOfFloat.setDuration(c57222Sj8.A05);
                valueAnimatorOfFloat.addListener(new S2K(c56359S3c, c57222Sj8, 1));
                valueAnimatorOfFloat.addUpdateListener(new LF5(c56359S3c, c57222Sj8, 5));
                C0ID.A00(valueAnimatorOfFloat);
                c57222Sj8.A08 = valueAnimatorOfFloat;
                C0ID.A00(c57222Sj8.A09);
                return;
            }
            return;
        }
        c56359S3c.A01.removeMessages(1, c57222Sj8);
        c57222Sj8.A09.cancel();
        ValueAnimator valueAnimator2 = c57222Sj8.A08;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        c57222Sj8.A08 = null;
        c57222Sj8.A0E = true;
        c57222Sj8.A0F = true;
        c56359S3c.invalidate();
        TFF tff = c57222Sj8.A0C;
        C24750yX.A0G(tff, 1);
        float f = tff.A05;
        float f2 = tff.A06;
        float f3 = tff.A02;
        float f4 = tff.A03;
        float f5 = tff.A04;
        float f6 = f + c57222Sj8.A02;
        float f7 = f2 + c57222Sj8.A03;
        TC7 tc7 = c57222Sj8.A0D;
        if (tc7 != null) {
            Drawable drawable = c57222Sj8.A0A;
            boolean z = c57222Sj8.A0G;
            C24750yX.A0G(drawable, 0);
            C136316aD c136316aD = tc7.A00;
            Integer num = tc7.A01;
            C24750yX.A0G(num, 3);
            S3W s3w = c136316aD.A00;
            if (s3w == null) {
                s3w = (S3W) c136316aD.A02.invoke();
                c136316aD.A00 = s3w;
                s3w.A05 = new C22611AoV(c136316aD, 19);
                View viewA0h = AbstractC36435HSq.A0h(c136316aD.A01.A00);
                ViewParent parent = viewA0h != null ? viewA0h.getParent() : null;
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    viewGroup.addView(s3w, viewGroup.indexOfChild(viewA0h) + 1);
                }
            }
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                throw AnonymousClass001.A0P("HeartsReleaseView requires that the source drawable has a ConstantState that can be used to create a new drawable.");
            }
            int[] iArr = new int[2];
            c56359S3c.getLocationInWindow(iArr);
            Rect bounds = drawable.getBounds();
            C24750yX.A0C(bounds);
            iArr[0] = iArr[0] + bounds.left;
            iArr[1] = iArr[1] + bounds.top;
            int[] iArr2 = new int[2];
            s3w.getLocationInWindow(iArr2);
            int i2 = iArr[0] - iArr2[0];
            int i3 = iArr[1] - iArr2[1];
            Drawable drawableNewDrawable = constantState.newDrawable();
            drawableNewDrawable.setBounds(0, 0, bounds.width(), bounds.height());
            drawableNewDrawable.setCallback(s3w);
            float f8 = s3w.A00;
            TG4 tg4 = new TG4();
            tg4.A00 = 0.0f;
            tg4.A01 = f8;
            tg4.A08 = 0.0f;
            tg4.A09 = 0.0f;
            tg4.A07 = 0.0f;
            tg4.A04 = 0.0f;
            tg4.A05 = 0.0f;
            tg4.A06 = 0.0f;
            tg4.A03 = -3.4028235E38f;
            tg4.A02 = Float.MAX_VALUE;
            float f9 = i2 + f6;
            float f10 = i3 + f7;
            float fCenterX = drawableNewDrawable.getBounds().centerX();
            float fCenterY = drawableNewDrawable.getBounds().centerY();
            TFF tff2 = new TFF();
            tff2.A05 = f9;
            tff2.A06 = f10;
            tff2.A02 = f3;
            tff2.A03 = f4;
            tff2.A04 = f5;
            tff2.A00 = fCenterX;
            tff2.A01 = fCenterY;
            float fAcos = z ? (float) Math.acos((f4 - 0.75f) / 0.45f) : 0.0f;
            C57191SiN c57191SiN = new C57191SiN();
            c57191SiN.A02 = drawableNewDrawable;
            c57191SiN.A03 = tg4;
            c57191SiN.A04 = tff2;
            c57191SiN.A06 = z;
            c57191SiN.A01 = fAcos;
            c57191SiN.A05 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            s3w.A04.add(c57191SiN);
            s3w.invalidate();
            Runnable runnable = s3w.A03;
            s3w.removeCallbacks(runnable);
            if (s3w.A02.A01) {
                s3w.postOnAnimation(runnable);
            }
        }
        c57222Sj8.A0D = null;
        C56359S3c.A03(c57222Sj8, c56359S3c, c57222Sj8.A06);
    }
}
