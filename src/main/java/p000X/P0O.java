package p000X;

import android.content.Context;
import android.graphics.Bitmap;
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
import android.util.SparseArray;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class P0O extends AbstractC51758P0q {
    public Bitmap A00;
    public Canvas A01;
    public C51286OpT A02;
    public final float A03;
    public final int A04;
    public final int A05;
    public final float A06;
    public final float A07;
    public final int A08;
    public final Context A09;
    public final Paint A0A;
    public final Paint A0B;
    public final TextPaint A0D;
    public final InspirationCaptionStickerInfo A0G;
    public final SparseArray A0F = AbstractC36435HSq.A0f();
    public final SparseArray A0E = AbstractC36435HSq.A0f();
    public final Rect A0C = AbstractC36435HSq.A0Y();

    public P0O(Context context, InspirationCaptionStickerInfo inspirationCaptionStickerInfo, float f, boolean z) {
        this.A09 = context;
        this.A0G = inspirationCaptionStickerInfo;
        this.A03 = f;
        this.A05 = AbstractC81593qX.A04(C18N.A0F(context), 300.0f);
        this.A04 = AbstractC81593qX.A04(C18N.A0F(context), 48.0f);
        int iA04 = AbstractC81593qX.A04(C18N.A0F(context), f * 16.0f);
        ImmutableList immutableList = inspirationCaptionStickerInfo.A07;
        C24750yX.A0C(immutableList);
        this.A02 = new C51286OpT(immutableList, inspirationCaptionStickerInfo.A05, 2);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(AbstractC51758P0q.A03(inspirationCaptionStickerInfo, this.A02));
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
        float f2 = iA04;
        textPaint.setTextSize(f2);
        this.A0D = textPaint;
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setColor(AbstractC51758P0q.A02(inspirationCaptionStickerInfo, this.A02));
        this.A0A = paintA0U;
        this.A07 = f2 / 2.1818182f;
        this.A06 = textPaint.measureText(" ") * 0.2f;
        Paint paintA0U2 = AbstractC36435HSq.A0U();
        paintA0U2.setColor(textPaint.getColor());
        this.A0B = paintA0U2;
        this.A08 = Color.alpha(textPaint.getColor());
        if (z) {
            Rect rect = new Rect(0, 0, this.A05, this.A04);
            Bitmap bitmapA07 = AbstractC51759P0r.A07(rect);
            this.A00 = bitmapA07;
            if (bitmapA07 != null) {
                this.A01 = AbstractC36435HSq.A0S(bitmapA07);
            }
            setBounds(rect);
        }
        A00();
    }

    private final void A00() {
        C53600QQy c53600QQy = super.A00;
        Object obj = this.A02.A02;
        ImmutableList immutableList = (ImmutableList) obj;
        c53600QQy.A02(immutableList);
        SparseArray sparseArray = this.A0F;
        sparseArray.clear();
        SparseArray sparseArray2 = this.A0E;
        sparseArray2.clear();
        int size = ((AbstractCollection) obj).size();
        int i = (int) ((this.A05 - this.A06) - this.A07);
        int i2 = this.A04;
        HashMap mapA0w = AnonymousClass001.A0w();
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        int i3 = i2;
        int i4 = 0;
        while (i4 < size) {
            StringBuilder sbA0o = AnonymousClass001.A0o(AbstractC10760Rg.A0M(((AudioTranscriptionTokenParam) AbstractC93744aC.A0g(immutableList, i4)).A02, ' '));
            int i5 = i4 + 1;
            mapA0w.clear();
            AnonymousClass001.A1E(Integer.valueOf(i4), mapA0w, 0);
            boolean z = false;
            while (true) {
                if (i5 >= size) {
                    break;
                }
                String strA0M = AbstractC10760Rg.A0M(((AudioTranscriptionTokenParam) AbstractC93744aC.A0g(immutableList, i5)).A02, ' ');
                if (this.A0D.measureText(AnonymousClass001.A0e(strA0M, AbstractC44811L6q.A0o(sbA0o))) >= i) {
                    i5--;
                    break;
                }
                AnonymousClass001.A1E(Integer.valueOf(i5), mapA0w, sbA0o.length() - 1);
                sbA0o.append(strA0M);
                i5++;
                z = true;
            }
            TextPaint textPaint = this.A0D;
            C24750yX.A0G(textPaint, 1);
            StaticLayout staticLayoutA00 = JD7.A00(QBS.A00, textPaint, sbA0o, -1, i);
            int height = staticLayoutA00.getHeight();
            if (height <= i3) {
                if (z) {
                    i4 = i5;
                }
                sparseArrayA0f.put(i4, staticLayoutA00);
            } else if (i4 > 0) {
                i4--;
            }
            Iterator itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                int iA0G = AbstractC50864Ofz.A0G(entryA13);
                sparseArray2.put(iA0G, C18O.A0y(staticLayoutA00, AbstractC50864Ofz.A0F(entryA13)));
                sparseArray.put(iA0G, sparseArrayA0f.clone());
            }
            if (height <= i3) {
                i3 -= height;
            } else {
                if (i4 != i5 - 1) {
                    height = i2;
                }
                sparseArrayA0f.clear();
                i3 = height;
            }
            i4++;
        }
    }

    private final void A01(Canvas canvas, StaticLayout staticLayout, float f) {
        if (this.A0G.A04 != 0) {
            float topPadding = staticLayout.getTopPadding();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int lineCount = staticLayout.getLineCount();
            for (int i = 0; i < lineCount; i++) {
                if (AbstractC18140lj.A0Y(AbstractC22356AkH.A0u(staticLayout.getText(), staticLayout.getLineStart(i), staticLayout.getLineEnd(i)), "\n", "").length() != 0) {
                    arrayListA0t.add(AbstractC51759P0r.A08(new RectF(staticLayout.getLineLeft(i), staticLayout.getLineTop(i) - topPadding, f, staticLayout.getLineBaseline(i) + (this.A03 * 8.0f))));
                }
            }
            Iterator itA0z = C18N.A0z(arrayListA0t);
            while (itA0z.hasNext()) {
                canvas.drawPath((Path) C18N.A0o(itA0z), this.A0A);
            }
        }
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        super.A00.A01(this.A0G.A02 + i);
        Bitmap bitmap = this.A00;
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        Canvas canvas = this.A01;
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
        AbstractC51759P0r.A0A(canvas, this);
        C53600QQy c53600QQy = super.A00;
        C52439PnP c52439PnPA00 = c53600QQy.A00();
        if (c52439PnPA00 != null) {
            int i = c52439PnPA00.A01;
            SparseArray sparseArray = this.A0E;
            C03R c03r = (C03R) sparseArray.get(i);
            StaticLayout staticLayout = c03r != null ? (StaticLayout) c03r.first : null;
            SparseArray sparseArray2 = (SparseArray) this.A0F.get(i);
            int size = sparseArray2.size();
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = sparseArray2.keyAt(i2);
                if (i <= iKeyAt) {
                    break;
                }
                if (staticLayout != null) {
                    A01(canvas, staticLayout, JCA.A00((Layout) sparseArray2.get(iKeyAt)));
                }
                ((Layout) sparseArray2.get(iKeyAt)).draw(canvas);
                canvas.translate(0.0f, ((Layout) sparseArray2.get(iKeyAt)) == null ? 0 : r0.getHeight());
            }
            C24750yX.A0C(((AudioTranscriptionTokenParam) AbstractC93744aC.A0g((ImmutableList) this.A02.A02, i)).A02);
            int iMax = (int) (Math.max(r0.length() - 1, 0) * c52439PnPA00.A00);
            C03R c03r2 = (C03R) sparseArray.get(i);
            int iA04 = c03r2 != null ? AbstractC22356AkH.A04(c03r2) : 0;
            if (staticLayout != null) {
                CharSequence text = staticLayout.getText();
                C24750yX.A0C(text);
                int lineForOffset = staticLayout.getLineForOffset(iA04);
                for (int i3 = 0; i3 < lineForOffset; i3++) {
                    String strA0u = AbstractC22356AkH.A0u(text, staticLayout.getLineStart(i3), staticLayout.getLineEnd(i3));
                    Rect rect = this.A0C;
                    float lineBounds = staticLayout.getLineBounds(i3, rect);
                    float f = rect.left;
                    TextPaint textPaint = this.A0D;
                    A01(canvas, staticLayout, f + textPaint.measureText(strA0u));
                    canvas.drawText(strA0u, rect.left, lineBounds, textPaint);
                }
                Rect rect2 = this.A0C;
                float lineBounds2 = staticLayout.getLineBounds(lineForOffset, rect2);
                String strA0u2 = AbstractC22356AkH.A0u(text, staticLayout.getLineStart(lineForOffset), Math.min(iA04 + iMax + 2, text.length()));
                float f2 = rect2.left;
                TextPaint textPaint2 = this.A0D;
                A01(canvas, staticLayout, f2 + textPaint2.measureText(strA0u2));
                canvas.drawText(strA0u2, rect2.left, lineBounds2, textPaint2);
                Paint paint = this.A0B;
                float f3 = this.A08;
                float f4 = c53600QQy.A00 % SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                paint.setAlpha((int) (f3 * (f4 < 500.0f ? f4 / 500.0f : (1000.0f - f4) / 500.0f)));
                float fMeasureText = rect2.left + textPaint2.measureText(strA0u2) + this.A06;
                canvas.drawRect(fMeasureText, rect2.top, fMeasureText + this.A07, lineBounds2 + ((rect2.bottom - lineBounds2) / 2.0f), paint);
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A04;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A05;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        A00();
    }
}
