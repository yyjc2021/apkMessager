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
import android.util.SparseIntArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.musicpicker.models.MusicLyricsLineModel;
import com.facebook.musicpicker.models.MusicLyricsLineWordOffsetsModel;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class P0S extends AbstractC51757P0p {
    public int A00;
    public int A01;
    public Bitmap A02;
    public Canvas A03;
    public final int A04;
    public final int A05;
    public final Paint A06;
    public final float A07;
    public final float A08;
    public final int A09;
    public final Paint A0A;
    public final TextPaint A0C;
    public final FbUserSession A0F;
    public final QZj A0G;
    public final boolean A0H;
    public final SparseIntArray A0E = new SparseIntArray();
    public final SparseArray A0D = AbstractC36435HSq.A0f();
    public final Rect A0B = AbstractC36435HSq.A0Y();

    public P0S(Context context, FbUserSession fbUserSession, C53765Qac c53765Qac, boolean z) {
        this.A0F = fbUserSession;
        super.A01 = c53765Qac;
        this.A05 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190099);
        this.A04 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190071);
        this.A0G = new QZj(c53765Qac, 0, 500);
        this.A0H = c53765Qac.A04;
        float fA00 = PxP.A00(context, 44.0f);
        TextPaint textPaint = new TextPaint(1);
        this.A0C = textPaint;
        textPaint.setColor(AbstractC51757P0p.A06(c53765Qac));
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
        textPaint.setTextSize(fA00);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A06 = paintA0U;
        paintA0U.setColor(AbstractC51757P0p.A05(c53765Qac));
        this.A08 = fA00 / 2.1818182f;
        this.A07 = textPaint.measureText(" ") * 0.2f;
        Paint paintA0U2 = AbstractC36435HSq.A0U();
        this.A0A = paintA0U2;
        paintA0U2.setColor(AbstractC51757P0p.A06(c53765Qac));
        this.A09 = Color.alpha(c53765Qac.A01);
        if (z) {
            Rect rect = new Rect(0, 0, this.A05, this.A04);
            Bitmap bitmapA07 = AbstractC51759P0r.A07(rect);
            this.A03 = AbstractC36435HSq.A0S(bitmapA07);
            this.A02 = bitmapA07;
            setBounds(rect);
            C52665PrH c52665PrH = c53765Qac.A02;
            this.A00 = c52665PrH.A00;
            this.A01 = c52665PrH.A01;
        }
    }

    public static final Path A00(RectF rectF) {
        return AbstractC51759P0r.A08(rectF);
    }

    private final void A01(int i) {
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac != null) {
            SparseIntArray sparseIntArray = this.A0E;
            sparseIntArray.clear();
            SparseArray sparseArray = this.A0D;
            sparseArray.clear();
            int iA01 = c53765Qac.A01();
            int i2 = c53765Qac.A02.A00 + i;
            try {
                int iA02 = c53765Qac.A02(i);
                if (iA02 >= 0) {
                    int i3 = (int) ((this.A05 - this.A07) - this.A08);
                    int i4 = this.A04;
                    int i5 = iA02;
                    int i6 = i4;
                    while (iA02 < iA01 && c53765Qac.A03(iA02) <= i2) {
                        String str = c53765Qac.A04(iA02).A03;
                        if (str == null) {
                            return;
                        }
                        TextPaint textPaint = this.A0C;
                        C24750yX.A0G(textPaint, 1);
                        StaticLayout staticLayoutA00 = JD7.A00(QBS.A00, textPaint, str, -1, i3);
                        sparseArray.put(iA02, staticLayoutA00);
                        int height = staticLayoutA00.getHeight();
                        if (height <= i6) {
                            sparseIntArray.put(iA02, i5);
                            i6 -= height;
                        } else if (iA02 == i5) {
                            sparseIntArray.put(iA02, i5);
                            i5++;
                            i6 = i4;
                        } else {
                            sparseIntArray.put(iA02, iA02);
                            i6 = i4 - height;
                            i5 = iA02;
                        }
                        iA02++;
                    }
                }
            } catch (Exception e) {
                Integer numValueOf = Integer.valueOf(i);
                C52665PrH c52665PrH = c53765Qac.A02;
                C18960nH.A0M("TypewriterLyricsStickerDrawable", "Error finding line for currentTimeMs: %d for songId: %s, title: %s, artist: %s", e, numValueOf, c52665PrH.A04, c52665PrH.A05, c52665PrH.A02);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A02(Canvas canvas, int i) {
        MusicLyricsLineModel musicLyricsLineModelA04;
        String str;
        int iMax;
        MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel;
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac != null) {
            C24750yX.A0C(getBounds());
            canvas.save();
            canvas.translate(r3.left, r3.top);
            QZj qZj = this.A0G;
            qZj.A02(i);
            int i2 = qZj.A01;
            for (int i3 = this.A0E.get(i2); i3 < i2; i3++) {
                Layout layout = (Layout) this.A0D.get(i3);
                if (layout != null) {
                    float topPadding = layout.getTopPadding();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    int lineCount = layout.getLineCount();
                    for (int i4 = 0; i4 < lineCount; i4++) {
                        if (AbstractC18140lj.A0Y(AbstractC22356AkH.A0u(layout.getText(), layout.getLineStart(i4), layout.getLineEnd(i4)), "\n", "").length() != 0) {
                            A04(layout, arrayListA0t, topPadding, layout.getLineRight(i4), i4);
                        }
                    }
                    C53765Qac c53765Qac2 = super.A01;
                    if (c53765Qac2 != null && c53765Qac2.A00 != 0) {
                        Iterator itA0z = C18N.A0z(arrayListA0t);
                        while (itA0z.hasNext()) {
                            canvas.drawPath((Path) C18N.A0o(itA0z), this.A06);
                        }
                    }
                    layout.draw(canvas);
                    canvas.translate(0.0f, layout.getHeight());
                }
            }
            if (c53765Qac.A01() == 0 || i2 >= c53765Qac.A01() || (str = (musicLyricsLineModelA04 = c53765Qac.A04(i2)).A03) == null) {
                return;
            }
            ImmutableList immutableList = musicLyricsLineModelA04.A02;
            C24750yX.A0C(immutableList);
            if (!this.A0H || immutableList.isEmpty()) {
                iMax = (int) (Math.max(str.length() - 1, 0) * (qZj.A02 == C0RG.A01 ? qZj.A00 : 1.0f));
            } else {
                int iA03 = i - c53765Qac.A03(i2);
                int iA06 = ECF.A06(immutableList);
                while (true) {
                    int i5 = iA06 - 1;
                    musicLyricsLineWordOffsetsModel = (MusicLyricsLineWordOffsetsModel) immutableList.get(iA06);
                    if (i5 < 0 || iA03 >= musicLyricsLineWordOffsetsModel.A04) {
                        break;
                    } else {
                        iA06 = i5;
                    }
                }
                int i6 = musicLyricsLineWordOffsetsModel.A04;
                if (iA03 < i6) {
                    iMax = 0;
                } else {
                    int i7 = musicLyricsLineWordOffsetsModel.A01;
                    if (iA03 > i7) {
                        iMax = musicLyricsLineWordOffsetsModel.A00 - musicLyricsLineWordOffsetsModel.A02;
                    } else {
                        int i8 = iA03 - i6;
                        int i9 = i7 - i6;
                        if (i8 == i9) {
                            iMax = musicLyricsLineWordOffsetsModel.A00 - 1;
                        } else {
                            float f = i8 / i9;
                            int i10 = musicLyricsLineWordOffsetsModel.A00;
                            iMax = ((int) (f * (i10 - r1))) + musicLyricsLineWordOffsetsModel.A03;
                        }
                    }
                }
            }
            StaticLayout staticLayout = (StaticLayout) this.A0D.get(i2);
            if (staticLayout != null) {
                int lineForOffset = staticLayout.getLineForOffset(iMax);
                for (int i11 = 0; i11 < lineForOffset; i11++) {
                    String strA05 = C24750yX.A05(str, staticLayout.getLineStart(i11), staticLayout.getLineEnd(i11));
                    Rect rect = this.A0B;
                    int lineBounds = staticLayout.getLineBounds(i11, rect);
                    float f2 = rect.left;
                    TextPaint textPaint = this.A0C;
                    A03(canvas, staticLayout, f2 + textPaint.measureText(strA05), i11);
                    canvas.drawText(strA05, rect.left, lineBounds, textPaint);
                }
                Rect rect2 = this.A0B;
                int lineBounds2 = staticLayout.getLineBounds(lineForOffset, rect2);
                String strA052 = C24750yX.A05(str, staticLayout.getLineStart(lineForOffset), Math.min(iMax + 1, str.length()));
                float f3 = rect2.left;
                TextPaint textPaint2 = this.A0C;
                A03(canvas, staticLayout, f3 + textPaint2.measureText(strA052), lineForOffset);
                float f4 = lineBounds2;
                canvas.drawText(strA052, rect2.left, f4, textPaint2);
                Paint paint = this.A0A;
                float f5 = this.A09;
                int i12 = i % SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                if (i12 >= 500.0f) {
                    i12 = 1000 - i12;
                }
                paint.setAlpha((int) (f5 * (i12 / 500.0f)));
                float fMeasureText = rect2.left + textPaint2.measureText(strA052) + this.A07;
                canvas.drawRect(fMeasureText, rect2.top, fMeasureText + this.A08, f4 + AbstractC36435HSq.A01(rect2.bottom - lineBounds2), paint);
                canvas.restore();
            }
        }
    }

    private final void A03(Canvas canvas, StaticLayout staticLayout, float f, int i) {
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac == null || c53765Qac.A00 == 0) {
            return;
        }
        float topPadding = staticLayout.getTopPadding();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        A04(staticLayout, arrayListA0t, topPadding, f, i);
        Iterator itA0z = C18N.A0z(arrayListA0t);
        while (itA0z.hasNext()) {
            canvas.drawPath((Path) C18N.A0o(itA0z), this.A06);
        }
    }

    public static void A04(Layout layout, AbstractCollection abstractCollection, float f, float f2, int i) {
        abstractCollection.add(A00(new RectF(layout.getLineLeft(i), layout.getLineTop(i) - f, f2, layout.getLineBaseline(i) + 8.0f)));
    }

    @Override // p000X.AbstractC37058Hhr
    public void A0B(FbUserSession fbUserSession) {
        Bitmap bitmap = this.A02;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.A02 = null;
        this.A03 = null;
    }

    @Override // p000X.AbstractC51757P0p
    public void A0C(int i) {
        super.A0C(i);
        A01(super.A00);
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        int i2 = this.A01 + (i % this.A00);
        Bitmap bitmap = this.A02;
        if (bitmap == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        bitmap.eraseColor(0);
        Canvas canvas = this.A03;
        if (canvas == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A02(canvas, i2);
        Bitmap bitmap2 = this.A02;
        if (bitmap2 != null) {
            return bitmap2;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        A02(canvas, super.A00);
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
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac != null) {
            A01(c53765Qac.A02.A01);
        }
    }
}
