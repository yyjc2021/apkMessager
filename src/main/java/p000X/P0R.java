package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes10.dex */
public final class P0R extends AbstractC51757P0p {
    public StaticLayout[] A00;
    public int A01;
    public int A02;
    public Bitmap A03;
    public Canvas A04;
    public final Paint A05;
    public final Path A06;
    public final TextPaint A07;
    public final int A08;
    public final int A09;
    public final Context A0A;
    public final Camera A0B;
    public final FbUserSession A0C;
    public final QZj A0D;
    public final InterpolatorC54174Qxg A0E = new InterpolatorC54174Qxg();

    public P0R(Context context, FbUserSession fbUserSession, C53765Qac c53765Qac, boolean z) {
        this.A0C = fbUserSession;
        this.A0A = context;
        super.A01 = c53765Qac;
        this.A0D = new QZj(c53765Qac, 500, 500);
        this.A06 = AbstractC36435HSq.A0W();
        TextPaint textPaint = new TextPaint(1);
        this.A07 = textPaint;
        textPaint.setColor(AbstractC51757P0p.A06(c53765Qac));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(PxP.A00(context, 62.0f));
        textPaint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 3));
        this.A09 = Color.alpha(c53765Qac.A01);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A05 = paintA0U;
        paintA0U.setColor(AbstractC51757P0p.A05(c53765Qac));
        Camera camera = new Camera();
        this.A0B = camera;
        camera.setLocation(0.0f, 0.0f, 50.0f);
        this.A08 = AbstractC50867Og2.A08(textPaint) * 4;
        if (z) {
            Rect rect = new Rect(0, 0, getIntrinsicWidth(), getIntrinsicHeight());
            Bitmap bitmapA07 = AbstractC51759P0r.A07(rect);
            this.A04 = AbstractC36435HSq.A0S(bitmapA07);
            this.A03 = bitmapA07;
            setBounds(rect);
            C52665PrH c52665PrH = c53765Qac.A02;
            this.A01 = c52665PrH.A00;
            this.A02 = c52665PrH.A01;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(Canvas canvas, float f, int i) {
        int lineCount;
        int i2;
        StaticLayout[] staticLayoutArr = this.A00;
        if (staticLayoutArr == null) {
            throw AnonymousClass001.A0P("runLayout() has not run yet");
        }
        if (i < 0 || i >= staticLayoutArr.length) {
            return;
        }
        canvas.save();
        Camera camera = this.A0B;
        camera.save();
        int i3 = this.A08;
        camera.translate(0.0f, 0.0f, (-i3) / 2.0f);
        camera.rotateX(f);
        camera.translate(0.0f, 0.0f, i3 / 2.0f);
        camera.applyToCanvas(canvas);
        camera.restore();
        Paint paint = this.A05;
        TextPaint textPaint = this.A07;
        paint.setAlpha(textPaint.getAlpha());
        StaticLayout staticLayout = staticLayoutArr[i];
        if (staticLayout == null) {
            throw AnonymousClass001.A0O();
        }
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac != null && c53765Qac.A00 != 0) {
            int lineCount2 = staticLayout.getLineCount();
            float fA08 = AbstractC50867Og2.A08(textPaint);
            float f2 = getBounds().top;
            if (lineCount2 == 1) {
                fA08 /= 2.0f;
                float fA082 = f2 - fA08;
                float f3 = fA082;
                lineCount = staticLayout.getLineCount();
                i2 = 0;
                while (i2 < lineCount) {
                    float fMin = Math.min((AbstractC22355AkG.A01(this) / 2) - (staticLayout.getLineWidth(i2) / 2.0f), textPaint.measureText("  "));
                    float lineWidth = staticLayout.getLineWidth(i2);
                    fA082 += AbstractC50867Og2.A08(textPaint);
                    RectF rectF = new RectF(((-lineWidth) / 2.0f) - fMin, f3, (lineWidth / 2.0f) + fMin, fA082);
                    if (i2 > 0) {
                        Path path = this.A06;
                        path.reset();
                        path.moveTo(rectF.right + 15.0f, rectF.top);
                        AbstractC51759P0r.A09(canvas, paint, path, rectF, 15.0f);
                        path.lineTo(rectF.left + 15.0f, rectF.top);
                        path.lineTo(rectF.left, rectF.top + 15.0f);
                        float f4 = rectF.left;
                        float f5 = rectF.top;
                        path.cubicTo(f4, f5 + 15.0f, f4, f5, f4 - 15.0f, f5);
                        canvas.drawPath(path, paint);
                    }
                    canvas.drawRoundRect(rectF, 15.0f, 15.0f, paint);
                    i2++;
                    f3 = fA082;
                }
            } else {
                if (lineCount2 != 2) {
                    f2 -= fA08;
                    fA08 /= 2.0f;
                }
                float fA0822 = f2 - fA08;
                float f32 = fA0822;
                lineCount = staticLayout.getLineCount();
                i2 = 0;
                while (i2 < lineCount) {
                }
            }
        }
        canvas.translate(0.0f, (-staticLayout.getHeight()) / 2.0f);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    private final void A01(Canvas canvas, int i) {
        String strA0i;
        StaticLayout[] staticLayoutArr = this.A00;
        if (staticLayoutArr != null) {
            canvas.save();
            canvas.translate(getBounds().left + (AbstractC22355AkG.A01(this) / 2.0f), getBounds().top + (getBounds().height() / 2.0f));
            QZj qZj = this.A0D;
            qZj.A02(i);
            int i2 = qZj.A01;
            Integer num = qZj.A02;
            if (num != null) {
                float f = qZj.A00;
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        strA0i = "invalid stage for this animation";
                    } else {
                        int i3 = i2 + 1;
                        if (i3 >= staticLayoutArr.length) {
                            strA0i = AbstractC10760Rg.A0i("PhraseIndex ", " is out of range", i3);
                        } else {
                            InterpolatorC54174Qxg interpolatorC54174Qxg = this.A0E;
                            float fA01 = qZj.A01(i2);
                            float fA012 = qZj.A01(i3);
                            if (0.0f > fA01 || fA01 > 1.0f || 0.0f > fA012 || fA012 > 1.0f) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(": invalid start velocity ");
                                sbA0k.append(fA01);
                                sbA0k.append(" or end velocity ");
                                sbA0k.append(fA012);
                                C18960nH.A0E("StartEndVelocityAccelerateDecelerateInterpolator", AnonymousClass001.A0e(" in setStartEndVelocities()", sbA0k));
                            } else {
                                interpolatorC54174Qxg.A02 = fA01;
                                interpolatorC54174Qxg.A00 = fA012;
                                interpolatorC54174Qxg.A01 = ((4.0f - fA01) - fA012) / 2.0f;
                            }
                            float interpolation = interpolatorC54174Qxg.getInterpolation(f);
                            TextPaint textPaint = this.A07;
                            float f2 = this.A09;
                            float f3 = 1.0f - 0.0f;
                            textPaint.setAlpha((int) ((AbstractC50863Ofy.A02(interpolation, 0.0f, f3, (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1))) * (0.0f - f2)) + f2));
                            A00(canvas, (AbstractC50863Ofy.A02(interpolation, 0.0f, f3, (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1))) * (((-90.0f) + 11.0f) - (-11.0f))) - 11.0f, i2);
                            textPaint.setAlpha((int) ((AbstractC50863Ofy.A02(interpolation, 0.0f, f3, (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1))) * (f2 - 0.0f)) + 0.0f));
                            float f4 = 90.0f - 11.0f;
                            A00(canvas, (AbstractC50863Ofy.A02(interpolation, 0.0f, f3, (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1))) * (11.0f - f4)) + f4, i3);
                        }
                    }
                    C18960nH.A0E("CubeRevealLyricsStickerDrawable", strA0i);
                } else {
                    this.A07.setAlpha(this.A09);
                    float f5 = 1.0f - 0.0f;
                    A00(canvas, (AbstractC50863Ofy.A02(f, 0.0f, f5, (f5 > 0.0f ? 1 : (f5 == 0.0f ? 0 : -1))) * ((-11.0f) - 11.0f)) + 11.0f, i2);
                }
            }
            canvas.restore();
        }
    }

    @Override // p000X.AbstractC37058Hhr
    public void A0B(FbUserSession fbUserSession) {
        Bitmap bitmap = this.A03;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.A03 = null;
        this.A04 = null;
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        int i2 = this.A02 + (i % this.A01);
        Bitmap bitmap = this.A03;
        if (bitmap == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        bitmap.eraseColor(0);
        Canvas canvas = this.A04;
        if (canvas == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A01(canvas, i2);
        Bitmap bitmap2 = this.A03;
        if (bitmap2 != null) {
            return bitmap2;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        A01(canvas, super.A00);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (this.A08 * 1.35f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A0A.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190099);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac != null) {
            StaticLayout[] staticLayoutArr = new StaticLayout[c53765Qac.A01()];
            this.A00 = staticLayoutArr;
            int iA01 = c53765Qac.A01();
            for (int i = 0; i < iA01; i++) {
                String str = c53765Qac.A04(i).A03;
                if (str != null) {
                    TextPaint textPaint = this.A07;
                    int iA012 = AbstractC22355AkG.A01(this);
                    C24750yX.A0G(textPaint, 1);
                    staticLayoutArr[i] = JD7.A00(QBS.A00, textPaint, str, 4, iA012);
                }
            }
        }
    }
}
