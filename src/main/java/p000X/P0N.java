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
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class P0N extends AbstractC51758P0q {
    public C51286OpT A00;
    public List A01;
    public Bitmap A02;
    public Canvas A03;
    public final float A04;
    public final float A05;
    public final int A06;
    public final Paint A07;
    public final Path A08;
    public final TextPaint A09;
    public final InspirationCaptionStickerInfo A0A;
    public final int A0B;
    public final int A0C;
    public final Context A0D;
    public final Camera A0E;
    public final ArrayList A0F = AnonymousClass001.A0t();
    public final ArrayList A0G = AnonymousClass001.A0t();

    public P0N(Context context, InspirationCaptionStickerInfo inspirationCaptionStickerInfo, float f, boolean z) {
        this.A0D = context;
        this.A0A = inspirationCaptionStickerInfo;
        this.A06 = AbstractC81593qX.A04(C18N.A0F(context), 300.0f);
        int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 18.0f * f);
        this.A08 = AbstractC36435HSq.A0W();
        ImmutableList immutableList = inspirationCaptionStickerInfo.A07;
        C24750yX.A0C(immutableList);
        this.A00 = new C51286OpT(immutableList, inspirationCaptionStickerInfo.A05, 2);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(AbstractC51758P0q.A03(inspirationCaptionStickerInfo, this.A00));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTypeface(Typeface.create(Typeface.SANS_SERIF, 3));
        textPaint.setTextSize(iA04);
        this.A09 = textPaint;
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setColor(AbstractC51758P0q.A02(inspirationCaptionStickerInfo, this.A00));
        this.A07 = paintA0U;
        this.A05 = textPaint.measureText("  ");
        Camera camera = new Camera();
        camera.setLocation(0.0f, 0.0f, 50.0f);
        this.A0E = camera;
        this.A0B = AbstractC50867Og2.A08(textPaint) * 3;
        this.A04 = f * 10.0f;
        this.A0C = Color.alpha(this.A00.A00);
        this.A01 = AnonymousClass001.A0t();
        if (z) {
            Rect rect = new Rect(0, 0, this.A06, getIntrinsicHeight());
            Bitmap bitmapA07 = AbstractC51759P0r.A07(rect);
            this.A02 = bitmapA07;
            if (bitmapA07 != null) {
                this.A03 = AbstractC36435HSq.A0S(bitmapA07);
            }
            setBounds(rect);
        }
        C53600QQy c53600QQy = super.A00;
        ImmutableList immutableList2 = (ImmutableList) this.A00.A02;
        c53600QQy.A02(immutableList2);
        this.A01 = new QNW(immutableList2).A00();
        A00();
    }

    private final void A00() {
        ArrayList arrayList = this.A0F;
        arrayList.clear();
        ArrayList arrayList2 = this.A0G;
        arrayList2.clear();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        List list = this.A01;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sbA0k.setLength(0);
            int iA06 = AbstractC93754aD.A06(list, i);
            Number number = (Number) AbstractC12100Xa.A0a(list, i + 1);
            int iIntValue = number != null ? number.intValue() : ((AbstractCollection) this.A00.A02).size();
            ImmutableList immutableList = (ImmutableList) this.A00.A02;
            C4GG c4ggA0e = C18N.A0e(immutableList.subList(iA06, iIntValue));
            while (c4ggA0e.hasNext()) {
                sbA0k.append(((AudioTranscriptionTokenParam) c4ggA0e.next()).A02);
                sbA0k.append(" ");
            }
            C03R c03rA0y = C18O.A0y(Integer.valueOf(((AudioTranscriptionTokenParam) AbstractC93744aC.A0g(immutableList, iA06)).A01), ((AudioTranscriptionTokenParam) AbstractC93744aC.A0g(immutableList, iIntValue - 1)).A00);
            TextPaint textPaint = this.A09;
            String strA03 = C24750yX.A03(sbA0k);
            int i2 = this.A06;
            C24750yX.A0G(textPaint, 1);
            StaticLayout staticLayoutA00 = JD7.A00(QBS.A00, textPaint, strA03, 3, i2);
            while (iA06 < iIntValue) {
                arrayList.add(staticLayoutA00);
                arrayList2.add(c03rA0y);
                iA06++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01(Canvas canvas, float f, int i) {
        int iA08;
        int lineCount;
        int i2;
        if (i >= 0) {
            ArrayList arrayList = this.A0F;
            if (i < arrayList.size()) {
                canvas.save();
                Camera camera = this.A0E;
                camera.save();
                int i3 = this.A0B;
                camera.translate(0.0f, 0.0f, (-i3) / 2.0f);
                camera.rotateX(f);
                camera.translate(0.0f, 0.0f, i3 / 2.0f);
                camera.applyToCanvas(canvas);
                camera.restore();
                Paint paint = this.A07;
                TextPaint textPaint = this.A09;
                paint.setAlpha(textPaint.getAlpha());
                Layout layout = (Layout) AbstractC50863Ofy.A0n(arrayList, i);
                C24750yX.A0G(layout, 0);
                if (this.A0A.A04 != 0) {
                    int lineCount2 = layout.getLineCount();
                    float f2 = getBounds().top;
                    if (lineCount2 != 1) {
                        iA08 = AbstractC50867Og2.A08(textPaint);
                        if (lineCount2 != 2) {
                            f2 -= iA08;
                            iA08 = AbstractC50867Og2.A08(textPaint) / 2;
                        }
                        float fA08 = f2 - iA08;
                        float f3 = fA08;
                        lineCount = layout.getLineCount();
                        i2 = 0;
                        while (i2 < lineCount) {
                            float fA01 = (AbstractC22355AkG.A01(this) / 2) - (layout.getLineWidth(i2) / 2.0f);
                            float fA012 = this.A05;
                            if (fA01 <= fA012) {
                                fA012 = (AbstractC22355AkG.A01(this) / 2) - (layout.getLineWidth(i2) / 2.0f);
                            }
                            float lineWidth = layout.getLineWidth(i2);
                            fA08 += AbstractC50867Og2.A08(textPaint);
                            RectF rectF = new RectF(((-lineWidth) / 2.0f) - fA012, f3, (lineWidth / 2.0f) + fA012, fA08);
                            if (i2 > 0) {
                                Path path = this.A08;
                                path.reset();
                                float f4 = rectF.right;
                                float f5 = this.A04;
                                path.moveTo(f4 + f5, rectF.top);
                                AbstractC51759P0r.A09(canvas, paint, path, rectF, f5);
                                path.lineTo(rectF.left + f5, rectF.top);
                                path.lineTo(rectF.left, rectF.top + f5);
                                float f6 = rectF.left;
                                float f7 = rectF.top;
                                path.cubicTo(f6, f7 + f5, f6, f7, f6 - f5, f7);
                                canvas.drawPath(path, paint);
                            }
                            float f8 = this.A04;
                            canvas.drawRoundRect(rectF, f8, f8, paint);
                            i2++;
                            f3 = fA08;
                        }
                    } else {
                        iA08 = AbstractC50867Og2.A08(textPaint) / 2;
                        float fA082 = f2 - iA08;
                        float f32 = fA082;
                        lineCount = layout.getLineCount();
                        i2 = 0;
                        while (i2 < lineCount) {
                        }
                    }
                }
                canvas.translate(0.0f, (-layout.getHeight()) / 2.0f);
                layout.draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        super.A00.A01(this.A0A.A02 + i);
        Bitmap bitmap = this.A02;
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        Canvas canvas = this.A03;
        if (canvas != null) {
            draw(canvas);
        }
        if (bitmap != null) {
            return bitmap;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C53600QQy c53600QQy;
        C52439PnP c52439PnPA00;
        float fA02;
        C24750yX.A0G(canvas, 0);
        ArrayList arrayList = this.A0F;
        if (arrayList == null || arrayList.isEmpty() || (c52439PnPA00 = (c53600QQy = super.A00).A00()) == null) {
            return;
        }
        int i = c52439PnPA00.A01;
        C03R c03r = (C03R) AbstractC50863Ofy.A0n(this.A0G, i);
        int iA01 = AnonymousClass001.A01(c03r.first);
        int iA04 = AbstractC22356AkH.A04(c03r);
        float f = c53600QQy.A00;
        float f2 = iA01;
        float f3 = iA04 - f2;
        float fMin = Math.min(Math.max(0.0f, 1.0f), Math.max(Math.min(0.0f, 1.0f), (AbstractC50863Ofy.A02(f, f2, f3, (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1))) * (1.0f - 0.0f)) + 0.0f));
        canvas.save();
        canvas.translate(getBounds().left + (AbstractC22355AkG.A01(this) / 2.0f), getBounds().top + (getBounds().height() / 2.0f));
        TextPaint textPaint = this.A09;
        if (fMin <= 0.75f) {
            textPaint.setAlpha(this.A0C);
            float f4 = 0.75f - 0.0f;
            fA02 = (AbstractC50863Ofy.A02(fMin, 0.0f, f4, (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1))) * ((-11.0f) - 11.0f)) + 11.0f;
        } else {
            float f5 = this.A0C;
            float f6 = 1.0f - 0.75f;
            textPaint.setAlpha((int) ((AbstractC50863Ofy.A02(fMin, 0.75f, f6, (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1))) * (0.0f - f5)) + f5));
            A01(canvas, (AbstractC50863Ofy.A02(fMin, 0.75f, f6, (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1))) * (((-90.0f) + 11.0f) - (-11.0f))) - 11.0f, i);
            Object objA0n = AbstractC50863Ofy.A0n(arrayList, i);
            do {
                i++;
                if (i >= arrayList.size()) {
                    break;
                }
            } while (C24750yX.areEqual(arrayList.get(i), objA0n));
            textPaint.setAlpha((int) ((AbstractC50863Ofy.A02(fMin, 0.75f, f6, (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1))) * (f5 - 0.0f)) + 0.0f));
            float f7 = 90.0f - 11.0f;
            fA02 = (AbstractC50863Ofy.A02(fMin, 0.75f, f6, (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1))) * (11.0f - f7)) + f7;
        }
        A01(canvas, fA02, i);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (this.A0B * 1.35f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A06;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        A00();
    }
}
