package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes10.dex */
public final class P0P extends AbstractC51757P0p {
    public Bitmap A00;
    public Canvas A01;
    public final float A02;
    public final Paint A03;
    public final TextPaint A04;
    public final float[] A05;
    public final int[] A06;
    public final StaticLayout[] A07;
    public final float A08;
    public final float A09;
    public final int A0A;
    public final int A0B;
    public final DecelerateInterpolator A0C = new DecelerateInterpolator(2.0f);
    public final FbUserSession A0D;
    public final QZj A0E;

    public P0P(Context context, FbUserSession fbUserSession, C53765Qac c53765Qac, boolean z) throws Resources.NotFoundException {
        this.A0D = fbUserSession;
        TextPaint textPaint = new TextPaint(1);
        this.A04 = textPaint;
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A03 = paintA0U;
        super.A01 = c53765Qac;
        this.A07 = new StaticLayout[c53765Qac.A01()];
        this.A06 = new int[c53765Qac.A01()];
        this.A05 = new float[c53765Qac.A01()];
        this.A0E = new QZj(c53765Qac, 0, 750);
        textPaint.setColor(AbstractC51757P0p.A06(c53765Qac));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(PxP.A00(context, 50.0f));
        textPaint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        float fAlpha = Color.alpha(textPaint.getColor());
        this.A08 = fAlpha;
        this.A09 = fAlpha * 0.5f;
        paintA0U.setColor(AbstractC51757P0p.A05(c53765Qac));
        float textSize = textPaint.getTextSize() * 0.25f;
        this.A02 = textSize;
        int iA08 = AbstractC50867Og2.A08(textPaint);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190099);
        this.A0B = dimensionPixelSize;
        int i = (iA08 * 12) + ((int) (2.0f * textSize));
        this.A0A = i;
        if (z) {
            Rect rect = new Rect(0, 0, dimensionPixelSize, i);
            Bitmap bitmapA07 = AbstractC51759P0r.A07(rect);
            C24750yX.A0C(bitmapA07);
            this.A00 = bitmapA07;
            this.A01 = AbstractC36435HSq.A0S(bitmapA07);
            setBounds(rect);
        }
    }

    private final void A00(Canvas canvas, int i) {
        float f;
        float fA02;
        float fMin;
        float fMax;
        float fA022;
        float fA023;
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac != null) {
            QZj qZj = this.A0E;
            qZj.A02(i);
            Integer num = qZj.A02;
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    f = 0.0f;
                } else if (iIntValue != 2) {
                    return;
                } else {
                    f = qZj.A00;
                }
                float interpolation = this.A0C.getInterpolation(f);
                int i2 = qZj.A01;
                int iA07 = AbstractC50863Ofy.A07(c53765Qac.A01(), 1, i2 + 1);
                StaticLayout[] staticLayoutArr = this.A07;
                if (AbstractC061004r.A04(staticLayoutArr, i2) != null) {
                    float[] fArr = this.A05;
                    float f2 = fArr[i2];
                    float f3 = fArr[iA07];
                    float f4 = 1.0f - 0.0f;
                    float fA024 = (AbstractC50863Ofy.A02(interpolation, 0.0f, f4, (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1))) * (f3 - f2)) + f2;
                    int i3 = i2;
                    if (interpolation >= 0.5f) {
                        i3 = iA07;
                        f2 = f3;
                    }
                    int[] iArr = this.A06;
                    float f5 = (iArr[i3] + this.A02) / 2.0f;
                    float f6 = fArr[i3];
                    float f7 = f6 - f5;
                    float f8 = f6 + f5;
                    if (fA024 < f2) {
                        float f9 = f2 - f7;
                        fA02 = (AbstractC50863Ofy.A02(fA024, f7, f9, (f9 > 0.0f ? 1 : (f9 == 0.0f ? 0 : -1))) * (0.0f - (-1.0f))) - 1.0f;
                        fMin = Math.min(-1.0f, 0.0f);
                        fMax = Math.max(-1.0f, 0.0f);
                    } else {
                        float f10 = f8 - f2;
                        fA02 = (AbstractC50863Ofy.A02(fA024, f2, f10, (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1))) * f4) + 0.0f;
                        fMin = Math.min(0.0f, 1.0f);
                        fMax = Math.max(0.0f, 1.0f);
                    }
                    float fMin2 = Math.min(fMax, Math.max(fMin, fA02));
                    int iSave = canvas.save();
                    canvas.translate(getBounds().exactCenterX(), getBounds().exactCenterY() - fA024);
                    int i4 = i2 != 0 ? i2 - 1 : 0;
                    int iA072 = AbstractC50863Ofy.A07(c53765Qac.A01(), 1, i2 + 2);
                    if (i4 <= iA072) {
                        int i5 = i4;
                        while (true) {
                            if (i5 == i3) {
                                float fAbs = 1.0f - Math.abs(fMin2);
                                float f11 = this.A09;
                                fA022 = (AbstractC50863Ofy.A02(fAbs, 0.0f, f4, (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1))) * (this.A08 - f11)) + f11;
                                fA023 = (AbstractC50863Ofy.A02(fAbs, 0.0f, f4, (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1))) * (1.0f - 0.85f)) + 0.85f;
                            } else {
                                if (i5 == i4) {
                                    float f12 = this.A09;
                                    fA022 = (AbstractC50863Ofy.A02(interpolation, 0.0f, f4, (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1))) * (0.0f - f12)) + f12;
                                } else {
                                    fA022 = i5 == iA072 ? (AbstractC50863Ofy.A02(interpolation, 0.0f, f4, (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1))) * (this.A09 - 0.0f)) + 0.0f : this.A09;
                                }
                                fA023 = 0.85f;
                            }
                            if (fA022 != 0.0f) {
                                int iSave2 = canvas.save();
                                canvas.translate(0.0f, fArr[i5] - (iArr[i5] / 2.0f));
                                canvas.scale(fA023, fA023, 0.0f, iArr[i5] / 2.0f);
                                if (c53765Qac.A00 != 0) {
                                    float f13 = iArr[i5];
                                    float f14 = -getBounds().exactCenterX();
                                    RectF rectF = new RectF(f14, 0.0f, -f14, f13);
                                    Paint paint = this.A03;
                                    paint.setAlpha((int) fA022);
                                    canvas.drawRoundRect(rectF, 15.0f, 15.0f, paint);
                                }
                                StaticLayout staticLayout = staticLayoutArr[i5];
                                if (staticLayout != null) {
                                    staticLayout.getPaint().setAlpha((int) fA022);
                                    staticLayout.draw(canvas);
                                }
                                canvas.restoreToCount(iSave2);
                            }
                            if (i5 == iA072) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    canvas.restoreToCount(iSave);
                }
            }
        }
    }

    @Override // p000X.AbstractC37058Hhr
    public void A0B(FbUserSession fbUserSession) {
        Bitmap bitmap = this.A00;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.A00 = null;
        this.A01 = null;
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac == null) {
            Bitmap bitmap = this.A00;
            if (bitmap != null) {
                return bitmap;
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C52665PrH c52665PrH = c53765Qac.A02;
        int i2 = c52665PrH.A01 + (i % c52665PrH.A00);
        Bitmap bitmap2 = this.A00;
        if (bitmap2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        bitmap2.eraseColor(0);
        Canvas canvas = this.A01;
        if (canvas == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A00(canvas, i2);
        return bitmap2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        A00(canvas, super.A00);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A0A;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A0B;
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(android.graphics.Rect r9) {
        /*
            r8 = this;
            r0 = 0
            p000X.C24750yX.A0G(r9, r0)
            super.onBoundsChange(r9)
            X.Qac r7 = r8.A01
            if (r7 == 0) goto L55
            int r6 = r7.A01()
            r5 = 0
        L10:
            if (r5 >= r6) goto L55
            com.facebook.musicpicker.models.MusicLyricsLineModel r0 = r7.A04(r5)
            android.text.TextPaint r4 = r8.A04
            java.lang.String r3 = r0.A03
            if (r3 != 0) goto L1e
            java.lang.String r3 = ""
        L1e:
            int r2 = p000X.AbstractC22355AkG.A01(r8)
            r0 = 1
            p000X.C24750yX.A0G(r4, r0)
            android.text.Layout$Alignment r1 = p000X.QBS.A00
            r0 = 4
            android.text.StaticLayout r2 = p000X.JD7.A00(r1, r4, r3, r0, r2)
            android.text.StaticLayout[] r0 = r8.A07
            r0[r5] = r2
            int[] r1 = r8.A06
            int r4 = r2.getHeight()
            r1[r5] = r4
            float[] r3 = r8.A05
            if (r5 != 0) goto L43
            r2 = 0
        L3e:
            r3[r5] = r2
            int r5 = r5 + 1
            goto L10
        L43:
            int r0 = r5 + (-1)
            r2 = r3[r0]
            r0 = r1[r0]
            float r0 = (float) r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            float r2 = r2 + r0
            float r0 = r8.A02
            float r2 = r2 + r0
            float r0 = (float) r4
            float r0 = r0 / r1
            float r2 = r2 + r0
            goto L3e
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.P0P.onBoundsChange(android.graphics.Rect):void");
    }
}
