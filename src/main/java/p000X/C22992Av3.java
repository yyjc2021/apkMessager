package p000X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Av3 */
/* loaded from: classes6.dex */
public final class C22992Av3 extends C4CK {
    public float A00;
    public C22990Av1 A01;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final Rect A07;
    public final C22989Av0 A08;
    public final boolean A09;
    public final boolean A0A;
    public final int A0B;
    public final int A0C;
    public final Paint A0D = new Paint();
    public final RectF A0F = new RectF();
    public final RectF A0E = new RectF();
    public boolean A02 = false;

    public C22992Av3(Rect rect, C22989Av0 c22989Av0, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        this.A03 = i2;
        this.A04 = i;
        this.A0C = Color.alpha(i);
        this.A0B = Color.alpha(i2);
        this.A06 = i3;
        this.A05 = i4;
        this.A09 = z;
        if (z) {
            this.A00 = 1.0f;
        }
        this.A07 = rect;
        this.A0A = z2;
        this.A08 = c22989Av0;
    }

    @Override // p000X.C4CK
    public void A05(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        RectF rectF;
        RectF rectF2;
        float f;
        int i;
        Rect rect;
        int width;
        C22990Av1 c22990Av1 = this.A01;
        if (c22990Av1 != null && !this.A02 && !c22990Av1.A04 && c22990Av1.A02) {
            RunnableC28687DfA runnableC28687DfA = new RunnableC28687DfA(recyclerView, c22990Av1);
            c22990Av1.A01 = runnableC28687DfA;
            recyclerView.postDelayed(runnableC28687DfA, 1500L);
        }
        boolean z = true;
        this.A02 = true;
        if (this.A00 != 0.0f) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            if (abstractC882949k instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
                boolean zA1P = AnonymousClass001.A1P(((AbstractC882949k) linearLayoutManager).A07.getLayoutDirection(), 1);
                if (linearLayoutManager.A01 == 1) {
                    int iA1H = linearLayoutManager.A1H(c43651vw);
                    int iA1J = linearLayoutManager.A1J(c43651vw);
                    int height = recyclerView.getHeight();
                    boolean z2 = this.A0A;
                    if (z2) {
                        Rect rect2 = this.A07;
                        height = (height - rect2.top) - rect2.bottom;
                    }
                    int iA1I = linearLayoutManager.A1I(c43651vw);
                    if (iA1J == iA1H) {
                        return;
                    }
                    int iRound = Math.round((height * iA1H) / iA1J);
                    int i2 = height / 2;
                    if (iRound > i2) {
                        iRound = i2;
                    }
                    int iRound2 = Math.round(((height - iRound) * iA1I) / (iA1J - iA1H));
                    rectF = this.A0F;
                    if (zA1P) {
                        rect = this.A07;
                        int i3 = rect.right;
                        rectF.left = i3;
                        width = this.A06 + i3;
                    } else {
                        int width2 = recyclerView.getWidth() - this.A06;
                        rect = this.A07;
                        rectF.left = width2 - rect.right;
                        width = recyclerView.getWidth() - rect.right;
                    }
                    float f2 = width;
                    rectF.right = f2;
                    rectF.top = iRound2;
                    rectF.bottom = iRound2 + iRound;
                    rectF2 = this.A0E;
                    rectF2.left = rectF.left;
                    rectF2.right = f2;
                    rectF2.top = 0.0f;
                    rectF2.bottom = recyclerView.getHeight();
                    if (z2) {
                        float f3 = rectF.top;
                        float f4 = rect.top;
                        rectF.top = f3 + f4;
                        rectF.bottom += f4;
                        rectF2.top += f4;
                        rectF2.bottom -= rect.bottom;
                    }
                } else {
                    int iA1E = linearLayoutManager.A1E(c43651vw);
                    int iA1G = linearLayoutManager.A1G(c43651vw);
                    int width3 = recyclerView.getWidth();
                    boolean z3 = this.A0A;
                    if (z3) {
                        Rect rect3 = this.A07;
                        width3 = (width3 - rect3.left) - rect3.right;
                    }
                    int iA1F = linearLayoutManager.A1F(c43651vw);
                    if (iA1G == iA1E) {
                        return;
                    }
                    int iRound3 = Math.round((width3 * iA1E) / iA1G);
                    int i4 = width3 / 2;
                    if (iRound3 > i4) {
                        iRound3 = i4;
                    }
                    int iRound4 = Math.round(((width3 - iRound3) * iA1F) / (iA1G - iA1E));
                    rectF = this.A0F;
                    rectF.left = iRound4;
                    rectF.right = iRound4 + iRound3;
                    int height2 = recyclerView.getHeight() - this.A06;
                    Rect rect4 = this.A07;
                    rectF.top = height2 - rect4.bottom;
                    rectF.bottom = recyclerView.getHeight() - rect4.bottom;
                    rectF2 = this.A0E;
                    rectF2.left = 0.0f;
                    rectF2.top = rectF.top;
                    rectF2.right = recyclerView.getWidth();
                    rectF2.bottom = rectF.bottom;
                    if (z3) {
                        float f5 = rectF.left;
                        if (zA1P) {
                            float f6 = rect4.right;
                            rectF.left = f5 + f6;
                            rectF.right += f6;
                            rectF2.left += f6;
                            f = rectF2.right;
                            i = rect4.left;
                        } else {
                            float f7 = rect4.left;
                            rectF.left = f5 + f7;
                            rectF.right += f7;
                            rectF2.left += f7;
                            f = rectF2.right;
                            i = rect4.right;
                        }
                        rectF2.right = f - i;
                    }
                }
                int i5 = this.A03;
                if (i5 != 0) {
                    C22989Av0 c22989Av0 = this.A08;
                    float f8 = c22989Av0.A03;
                    if (f8 == 0.0f || !canvas.isHardwareAccelerated()) {
                        z = false;
                    } else {
                        this.A0D.setShadowLayer(f8, c22989Av0.A01, c22989Av0.A00, c22989Av0.A05);
                    }
                    Paint paint = this.A0D;
                    paint.setColor(i5);
                    paint.setAlpha((int) (this.A00 * this.A0B));
                    float f9 = this.A05;
                    canvas.drawRoundRect(rectF2, f9, f9, paint);
                    if (z) {
                        paint.clearShadowLayer();
                    }
                }
                Paint paint2 = this.A0D;
                paint2.setColor(this.A04);
                paint2.setAlpha((int) (this.A00 * this.A0C));
                float f10 = this.A05;
                canvas.drawRoundRect(rectF, f10, f10, paint2);
            }
        }
    }
}
