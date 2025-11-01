package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class P0L extends AbstractC51758P0q {
    public C51286OpT A00;
    public List A01;
    public Bitmap A02;
    public Canvas A03;
    public final int A04;
    public final Paint A05;
    public final Context A07;
    public final TextPaint A08;
    public final InspirationCaptionStickerInfo A09;
    public final ArrayList A06 = AnonymousClass001.A0t();
    public final ArrayList A0A = AnonymousClass001.A0t();

    public P0L(Context context, InspirationCaptionStickerInfo inspirationCaptionStickerInfo, boolean z) {
        this.A07 = context;
        this.A09 = inspirationCaptionStickerInfo;
        this.A04 = AbstractC81593qX.A04(C18N.A0F(context), 250.0f);
        int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 15.0f);
        ImmutableList immutableList = inspirationCaptionStickerInfo.A07;
        C24750yX.A0C(immutableList);
        this.A00 = new C51286OpT(immutableList, 0, 6);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(this.A00.A00);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(iA04);
        this.A08 = textPaint;
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setColor(EnumC41571rt.A0L.lightModeFallBackColorInt);
        this.A05 = paintA0U;
        this.A01 = AnonymousClass001.A0t();
        if (z) {
            Rect rect = new Rect(0, 0, this.A04, getIntrinsicHeight());
            Bitmap bitmapA07 = AbstractC51759P0r.A07(rect);
            this.A02 = bitmapA07;
            if (bitmapA07 != null) {
                this.A03 = AbstractC36435HSq.A0S(bitmapA07);
            }
            setBounds(rect);
        }
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        super.A00.A01(this.A09.A02 + i);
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
        C24750yX.A0G(canvas, 0);
        ArrayList arrayList = this.A06;
        if (arrayList != null) {
            arrayList.isEmpty();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return AbstractC50867Og2.A08(this.A08) * 4;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A04;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
    }
}
