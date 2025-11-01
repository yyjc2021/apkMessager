package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.BidiFormatter;
import android.text.TextPaint;
import com.facebook.inspiration.audiosharing.model.AudioTranscriptionTokenParam;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P0M extends AbstractC51758P0q {
    public C51286OpT A00;
    public List A01;
    public Bitmap A02;
    public Canvas A03;
    public List A04;
    public final int A05;
    public final float A06;
    public final float A07;
    public final int A08;
    public final Context A09;
    public final Paint A0A;
    public final TextPaint A0B;
    public final C52440PnQ A0C;
    public final InspirationCaptionStickerInfo A0D;

    public P0M(Context context, InspirationCaptionStickerInfo inspirationCaptionStickerInfo, float f, boolean z) {
        this.A09 = context;
        this.A0D = inspirationCaptionStickerInfo;
        this.A07 = f;
        this.A05 = AbstractC81593qX.A04(C18N.A0F(context), 250.0f);
        ImmutableList immutableList = inspirationCaptionStickerInfo.A07;
        C24750yX.A0C(immutableList);
        this.A00 = new C51286OpT(immutableList, inspirationCaptionStickerInfo.A05, 2);
        TextPaint textPaint = new TextPaint(1);
        AbstractC50867Og2.A0o(context, textPaint, AbstractC51758P0q.A03(inspirationCaptionStickerInfo, this.A00));
        this.A0B = textPaint;
        Paint paintA0U = AbstractC36435HSq.A0U();
        paintA0U.setColor(AbstractC51758P0q.A02(inspirationCaptionStickerInfo, this.A00));
        this.A0A = paintA0U;
        this.A06 = 0.6f;
        C52440PnQ c52440PnQ = new C52440PnQ();
        c52440PnQ.A01 = textPaint;
        c52440PnQ.A00 = AbstractC36435HSq.A0Y();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = c52440PnQ;
        this.A04 = C17700kr.A00;
        this.A01 = AnonymousClass001.A0t();
        this.A08 = Color.alpha(textPaint.getColor());
        if (z) {
            int i = this.A05;
            Rect rect = new Rect(0, 0, i, i);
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
        A01();
    }

    public static float A00(C52440PnQ c52440PnQ, String str, AbstractList abstractList, int i) {
        float f = ((C52438PnO) abstractList.get(i)).A01;
        TextPaint textPaint = c52440PnQ.A01;
        float textSize = textPaint.getTextSize();
        textPaint.setTextSize(f);
        float fMeasureText = textPaint.measureText(str);
        textPaint.setTextSize(textSize);
        return fMeasureText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01() {
        ?? A0t;
        String str;
        float fA01 = AbstractC22355AkG.A01(this);
        List list = this.A01;
        C066307b c066307bA1J = AbstractC16250gj.A1J(list);
        ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA1J);
        Iterator it = c066307bA1J.iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            int iA06 = AbstractC93754aD.A06(list, iA00);
            Number number = (Number) AbstractC12100Xa.A0a(list, iA00 + 1);
            int iIntValue = number != null ? number.intValue() : ((AbstractCollection) this.A00.A02).size();
            Context context = this.A09;
            C52440PnQ c52440PnQ = this.A0C;
            float f = this.A07 * this.A06;
            ImmutableList immutableListSubList = ((ImmutableList) this.A00.A02).subList(iA06, iIntValue);
            C24750yX.A0C(immutableListSubList);
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListSubList);
            Iterator it2 = immutableListSubList.iterator();
            while (it2.hasNext()) {
                String str2 = ((AudioTranscriptionTokenParam) it2.next()).A02;
                C24750yX.A0C(str2);
                Locale locale = Locale.getDefault();
                C24750yX.A0C(locale);
                arrayListA1S2.add(AbstractC44810L6p.A0u(locale, str2));
            }
            C24750yX.A0H(context, 0, c52440PnQ);
            float[] fArr = QBQ.A00;
            ArrayList arrayListA0u = AnonymousClass001.A0u(5);
            int iA09 = 0;
            do {
                float fA06 = AbstractC81593qX.A06(C18N.A0F(context), fArr[iA09] * f);
                TextPaint textPaint = c52440PnQ.A01;
                float textSize = textPaint.getTextSize();
                textPaint.setTextSize(fA06);
                textPaint.getTextBounds("A", 0, 1, c52440PnQ.A00);
                textPaint.setTextSize(textSize);
                float fHeight = r12.height() + Math.abs(textPaint.ascent()) + Math.abs(textPaint.descent());
                C52438PnO c52438PnO = new C52438PnO();
                c52438PnO.A01 = fA06;
                c52438PnO.A00 = fHeight;
                iA09 = ECK.A09(c52438PnO, arrayListA0u, iA09);
            } while (iA09 < 5);
            int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 20.0f);
            Random random = new Random(AbstractC165607oQ.A06(arrayListA1S2));
            if (arrayListA1S2.isEmpty()) {
                A0t = C17700kr.A00;
            } else {
                A0t = AnonymousClass001.A0t();
                for (int size = arrayListA0u.size() - 1; -1 < size; size--) {
                    A0t.clear();
                    String str3 = (String) AbstractC12100Xa.A0U(arrayListA1S2);
                    int iNextInt = 4 - random.nextInt(3);
                    while (true) {
                        if (iNextInt <= 0) {
                            iNextInt = 0;
                            break;
                        } else if (A00(c52440PnQ, str3, arrayListA0u, iNextInt) <= fA01) {
                            break;
                        } else {
                            iNextInt--;
                        }
                    }
                    Iterator it3 = arrayListA1S2.iterator();
                    int i = 0;
                    float fA00 = 0.0f;
                    float f2 = 0.0f;
                    while (it3.hasNext()) {
                        int i2 = i + 1;
                        String str4 = (String) it3.next();
                        boolean zIsRtl = BidiFormatter.getInstance().isRtl(str4);
                        if (fA00 == 0.0f && iNextInt == 0) {
                            float fA002 = A00(c52440PnQ, str4, arrayListA0u, iNextInt);
                            if (fA002 > fA01) {
                                float f3 = fA01 / fA002;
                                float f4 = f3 * ((C52438PnO) arrayListA0u.get(0)).A01;
                                float f5 = f3 * ((C52438PnO) arrayListA0u.get(0)).A00;
                                C24750yX.A0G(str4, 5);
                                C52784PtK c52784PtK = new C52784PtK();
                                c52784PtK.A01 = f4;
                                c52784PtK.A00 = f5;
                                c52784PtK.A02 = 0.0f;
                                c52784PtK.A03 = f2;
                                c52784PtK.A04 = str4;
                                c52784PtK.A05 = zIsRtl;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                A0t.add(c52784PtK);
                                fA00 = fA01;
                            }
                        } else {
                            if (fA00 != 0.0f && fA00 + A00(c52440PnQ, str4, arrayListA0u, iNextInt) > fA01) {
                                f2 += ((C52438PnO) arrayListA0u.get(iNextInt)).A00 + iA04;
                                int iNextInt2 = random.nextInt(size + 1);
                                while (true) {
                                    if (iNextInt2 <= 0) {
                                        iNextInt2 = 0;
                                        break;
                                    } else if (iNextInt2 != iNextInt && A00(c52440PnQ, str4, arrayListA0u, iNextInt2) <= fA01) {
                                        break;
                                    } else {
                                        iNextInt2--;
                                    }
                                }
                                iNextInt = iNextInt2;
                                fA00 = 0.0f;
                            }
                            if (str4.length() == 1 && fA00 == 0.0f && (str = (String) AbstractC12100Xa.A0a(arrayListA1S2, i + 1)) != null) {
                                String strA0b = AbstractC10760Rg.A0b(str4, str, ' ');
                                int iNextInt3 = random.nextInt(size + 1);
                                while (true) {
                                    if (iNextInt3 <= 0) {
                                        iNextInt3 = 0;
                                        break;
                                    } else if (iNextInt3 != iNextInt && A00(c52440PnQ, strA0b, arrayListA0u, iNextInt3) <= fA01) {
                                        break;
                                    } else {
                                        iNextInt3--;
                                    }
                                }
                                iNextInt = iNextInt3;
                            }
                            float f6 = ((C52438PnO) arrayListA0u.get(iNextInt)).A01;
                            float f7 = ((C52438PnO) arrayListA0u.get(iNextInt)).A00;
                            float f8 = zIsRtl ? fA01 - fA00 : fA00;
                            C52784PtK c52784PtK2 = new C52784PtK();
                            c52784PtK2.A01 = f6;
                            c52784PtK2.A00 = f7;
                            c52784PtK2.A02 = f8;
                            c52784PtK2.A03 = f2;
                            c52784PtK2.A04 = str4;
                            c52784PtK2.A05 = zIsRtl;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            A0t.add(c52784PtK2);
                            fA00 += A00(c52440PnQ, AbstractC10760Rg.A0M(str4, ' '), arrayListA0u, iNextInt);
                        }
                        i = i2;
                    }
                    float f9 = f2 + ((C52438PnO) arrayListA0u.get(iNextInt)).A00;
                    if (size == 0 || f9 <= fA01) {
                        break;
                    }
                }
            }
            arrayListA1S.add(A0t);
        }
        this.A04 = AnonymousClass177.A1T(arrayListA1S);
        invalidateSelf();
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        super.A00.A01(this.A0D.A02 + i);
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        float f;
        boolean z;
        boolean zA1N;
        float f2;
        AbstractC51759P0r.A0A(canvas, this);
        C52439PnP c52439PnPA00 = super.A00.A00();
        if (c52439PnPA00 != null) {
            int i = c52439PnPA00.A01;
            List list = this.A01;
            int iA1B = AbstractC16250gj.A1B(Integer.valueOf(i), list, list.size());
            if (iA1B < 0) {
                iA1B = ((-iA1B) - 1) - 1;
            }
            Number number = (Number) AbstractC12100Xa.A0a(list, iA1B + 1);
            int iIntValue = number != null ? number.intValue() : ((AbstractCollection) this.A00.A02).size();
            for (int iA06 = AbstractC93754aD.A06(list, iA1B); iA06 < iIntValue; iA06++) {
                if (iA06 != i) {
                    if (iA06 > i) {
                        break;
                    }
                    f = 1.0f;
                    if (iA06 >= iIntValue - 1) {
                    }
                    C52784PtK c52784PtK = (C52784PtK) this.A04.get(iA06);
                    Context context = this.A09;
                    TextPaint textPaint = this.A0B;
                    Paint paint = this.A0A;
                    zA1N = AnonymousClass001.A1N(this.A0D.A04);
                    C24750yX.A0H(context, 0, textPaint);
                    C24750yX.A0G(paint, 4);
                    textPaint.setAlpha((int) (this.A08 * f));
                    textPaint.setTextSize(c52784PtK.A01);
                    canvas.save();
                    canvas.translate(c52784PtK.A02, c52784PtK.A03);
                    textPaint.setTextAlign(!c52784PtK.A05 ? Paint.Align.RIGHT : Paint.Align.LEFT);
                    if (zA1N) {
                    }
                    canvas.drawText(c52784PtK.A04, f2, c52784PtK.A00, textPaint);
                    canvas.restore();
                } else {
                    f = c52439PnPA00.A00;
                    if (f == 0.0f) {
                        break;
                    }
                    if (iA06 >= iIntValue - 1) {
                        z = ((C52784PtK) this.A04.get(iA06)).A03 == ((C52784PtK) this.A04.get(iA06 + 1)).A03;
                    }
                    C52784PtK c52784PtK2 = (C52784PtK) this.A04.get(iA06);
                    Context context2 = this.A09;
                    TextPaint textPaint2 = this.A0B;
                    Paint paint2 = this.A0A;
                    zA1N = AnonymousClass001.A1N(this.A0D.A04);
                    C24750yX.A0H(context2, 0, textPaint2);
                    C24750yX.A0G(paint2, 4);
                    textPaint2.setAlpha((int) (this.A08 * f));
                    textPaint2.setTextSize(c52784PtK2.A01);
                    canvas.save();
                    canvas.translate(c52784PtK2.A02, c52784PtK2.A03);
                    textPaint2.setTextAlign(!c52784PtK2.A05 ? Paint.Align.RIGHT : Paint.Align.LEFT);
                    if (zA1N) {
                        f2 = 0.0f;
                    } else {
                        String str = c52784PtK2.A04;
                        int iA04 = AbstractC81593qX.A04(C18N.A0F(context2), 20.0f);
                        float fMeasureText = z ? textPaint2.measureText(" ") : 0.0f;
                        Path pathA0W = AbstractC36435HSq.A0W();
                        pathA0W.moveTo(20.0f, 0.0f);
                        pathA0W.lineTo(textPaint2.measureText(str) + 40.0f + fMeasureText, 0.0f);
                        float fMeasureText2 = textPaint2.measureText(str) + 20.0f + fMeasureText;
                        float f3 = c52784PtK2.A00 + iA04;
                        pathA0W.lineTo(fMeasureText2, f3);
                        AbstractC36440HSv.A0o(canvas, paint2, pathA0W, 0.0f, f3);
                        f2 = 20.0f;
                    }
                    canvas.drawText(c52784PtK2.A04, f2, c52784PtK2.A00, textPaint2);
                    canvas.restore();
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A05;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A05;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        A01();
    }
}
