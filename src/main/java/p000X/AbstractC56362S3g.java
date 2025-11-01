package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.S3g */
/* loaded from: classes11.dex */
public abstract class AbstractC56362S3g extends ViewGroup {
    public float A00;
    public float A01;
    public Paint A02;
    public Paint A03;
    public C58384TCk A04;
    public SQh A05;
    public InterfaceC60079U6w A06;
    public SQi A07;
    public SQf A08;
    public TG2 A09;
    public C57241SjT A0A;
    public Sfk A0B;
    public S3Q A0C;
    public SQx A0D;
    public SQy A0E;
    public TH2 A0F;
    public String A0G;
    public ArrayList A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public C57272Sk5[] A0N;

    public C57272Sk5 A01(float f, float f2) {
        Entry entryAmV;
        if (this.A09 == null) {
            Log.e("MPAndroidChart", "Can't select by touch. No data set.");
        } else {
            Sfk sfk = this.A0B;
            InterfaceC60080U6x interfaceC60080U6x = sfk.A00;
            Integer num = C0RG.A00;
            SR0 sr0A02 = ((SQe) interfaceC60080U6x).A0C.A02(f, f2);
            float f3 = (float) sr0A02.A00;
            SR0.A02.A03(sr0A02);
            List list = sfk.A01;
            list.clear();
            TG2 tg2 = ((AbstractC56362S3g) sfk.A00).A09;
            if (tg2 != null) {
                int size = tg2.A06.size();
                for (int i = 0; i < size; i++) {
                    InterfaceC60133U9x interfaceC60133U9xA01 = tg2.A01(i);
                    Integer num2 = C0RG.A0C;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListAmR = interfaceC60133U9xA01.AmR(f3);
                    if (arrayListAmR.size() == 0 && (entryAmV = interfaceC60133U9xA01.AmV(num2, f3, Float.NaN)) != null) {
                        arrayListAmR = interfaceC60133U9xA01.AmR(entryAmV.A00);
                    }
                    if (arrayListAmR.size() != 0) {
                        Iterator it = arrayListAmR.iterator();
                        while (it.hasNext()) {
                            Entry entry = (Entry) it.next();
                            InterfaceC60080U6x interfaceC60080U6x2 = sfk.A00;
                            Integer num3 = ((AbstractC59358Tmu) interfaceC60133U9xA01).A01;
                            TNN tnn = ((SQe) interfaceC60080U6x2).A0C;
                            float f4 = entry.A00;
                            SR0 sr0A01 = tnn.A01(f4, entry.A01);
                            float f5 = entry.A01;
                            float f6 = (float) sr0A01.A00;
                            float f7 = (float) sr0A01.A01;
                            C57272Sk5 c57272Sk5 = new C57272Sk5();
                            c57272Sk5.A02 = f4;
                            c57272Sk5.A04 = f5;
                            c57272Sk5.A03 = f6;
                            c57272Sk5.A05 = f7;
                            c57272Sk5.A06 = i;
                            c57272Sk5.A07 = num3;
                            arrayListA0t.add(c57272Sk5);
                        }
                    }
                    list.addAll(arrayListA0t);
                }
            }
            if (!list.isEmpty()) {
                float f8 = Float.MAX_VALUE;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    C57272Sk5 c57272Sk52 = (C57272Sk5) list.get(i2);
                    if (c57272Sk52.A07 == num) {
                        float fA01 = AbstractC165607oQ.A01(c57272Sk52.A05, f2);
                        if (fA01 < f8) {
                            f8 = fA01;
                        }
                    }
                }
                Integer num4 = C0RG.A01;
                float f9 = Float.MAX_VALUE;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    C57272Sk5 c57272Sk53 = (C57272Sk5) list.get(i3);
                    if (c57272Sk53.A07 == num4) {
                        float fA012 = AbstractC165607oQ.A01(c57272Sk53.A05, f2);
                        if (fA012 < f9) {
                            f9 = fA012;
                        }
                    }
                }
                if (f8 >= f9) {
                    num = num4;
                }
                float f10 = ((AbstractC56362S3g) sfk.A00).A01;
                C57272Sk5 c57272Sk54 = null;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    C57272Sk5 c57272Sk55 = (C57272Sk5) list.get(i4);
                    if (c57272Sk55.A07 == num) {
                        float fHypot = (float) Math.hypot(f - c57272Sk55.A03, f2 - c57272Sk55.A05);
                        if (fHypot < f10) {
                            c57272Sk54 = c57272Sk55;
                            f10 = fHypot;
                        }
                    }
                }
                return c57272Sk54;
            }
        }
        return null;
    }

    public void A02() {
        SQe sQe = (SQe) this;
        RectF rectF = sQe.A04;
        rectF.left = 0.0f;
        rectF.right = 0.0f;
        rectF.top = 0.0f;
        rectF.bottom = 0.0f;
        float fMin = 0.0f;
        SQi sQi = ((AbstractC56362S3g) sQe).A07;
        if (sQi != null && ((TDM) sQi).A04) {
            fMin = 0.0f + Math.min(sQi.A00, ((AbstractC56362S3g) sQe).A0F.A00 * 0.95f) + ((TDM) sQi).A02;
            rectF.bottom = fMin;
            if (((TDM) ((AbstractC56362S3g) sQe).A08).A04) {
                fMin += r1.A00;
                rectF.bottom = fMin;
            }
        }
        float fA03 = 0.0f + 0.0f;
        float f = fA03;
        float fA032 = fA03;
        float f2 = fMin + 0.0f;
        SQg sQg = sQe.A05;
        if (((TDM) sQg).A04) {
            fA03 += sQg.A03(((SQz) sQe.A08).A00);
        }
        SQg sQg2 = sQe.A06;
        if (((TDM) sQg2).A04) {
            fA032 = fA03 + sQg2.A03(((SQz) sQe.A09).A00);
        }
        SQf sQf = ((AbstractC56362S3g) sQe).A08;
        if (((TDM) sQf).A04) {
            float f3 = sQf.A00 + ((TDM) sQf).A02;
            Integer num = sQf.A01;
            if (num == C0RG.A01) {
                f2 += f3;
            } else if (num == C0RG.A00) {
                f = fA03 + f3;
            }
        }
        float fA01 = TUO.A01(15.0f);
        TH2 th2 = ((AbstractC56362S3g) sQe).A0F;
        th2.A04.set(Math.max(fA01, fA03 + 0.0f), Math.max(fA01, f + 0.0f), th2.A01 - Math.max(fA01, fA032 + 0.0f), th2.A00 - Math.max(fA01, f2 + 0.0f));
        TNN tnn = sQe.A0D;
        Matrix matrix = tnn.A01;
        matrix.reset();
        TH2 th22 = tnn.A04;
        RectF rectF2 = th22.A04;
        float f4 = rectF2.left;
        float f5 = th22.A00;
        matrix.postTranslate(f4, f5 - (f5 - rectF2.bottom));
        TNN tnn2 = sQe.A0C;
        Matrix matrix2 = tnn2.A01;
        matrix2.reset();
        TH2 th23 = tnn2.A04;
        RectF rectF3 = th23.A04;
        float f6 = rectF3.left;
        float f7 = th23.A00;
        matrix2.postTranslate(f6, f7 - (f7 - rectF3.bottom));
        TNN tnn3 = sQe.A0D;
        SQf sQf2 = ((AbstractC56362S3g) sQe).A08;
        float f8 = ((SQj) sQf2).A01;
        float f9 = ((SQj) sQf2).A02;
        SQg sQg3 = sQe.A06;
        tnn3.A03(f8, f9, ((SQj) sQg3).A02, ((SQj) sQg3).A01);
        TNN tnn4 = sQe.A0C;
        SQf sQf3 = ((AbstractC56362S3g) sQe).A08;
        float f10 = ((SQj) sQf3).A01;
        float f11 = ((SQj) sQf3).A02;
        SQg sQg4 = sQe.A05;
        tnn4.A03(f10, f11, ((SQj) sQg4).A02, ((SQj) sQg4).A01);
    }

    public void A03() {
        SQe sQe = (SQe) this;
        TG2 tg2 = ((AbstractC56362S3g) sQe).A09;
        if (tg2 != null) {
            ((AbstractC56362S3g) sQe).A08.A02(tg2.A03, tg2.A02);
            SQg sQg = sQe.A05;
            Integer num = C0RG.A00;
            float f = tg2.A01;
            if (f == Float.MAX_VALUE) {
                f = Float.MAX_VALUE;
            }
            float f2 = tg2.A00;
            if (f2 == -3.4028235E38f) {
                f2 = -3.4028235E38f;
            }
            sQg.A02(f, f2);
            sQe.A06.A02(f, f2);
            sQe.A08.A01(((SQj) sQg).A01, ((SQj) sQg).A00);
            SQr sQr = sQe.A09;
            SQg sQg2 = sQe.A06;
            sQr.A01(((SQj) sQg2).A01, ((SQj) sQg2).A00);
            SQq sQq = sQe.A07;
            SQf sQf = ((AbstractC56362S3g) sQe).A08;
            sQq.A01(((SQj) sQf).A01, ((SQj) sQf).A00);
            if (((AbstractC56362S3g) sQe).A07 != null) {
                SQy sQy = ((AbstractC56362S3g) sQe).A0E;
                TG2 tg22 = ((AbstractC56362S3g) sQe).A09;
                SQi sQi = sQy.A04;
                List list = sQy.A05;
                list.clear();
                for (int i = 0; i < tg22.A06.size(); i++) {
                    InterfaceC60133U9x interfaceC60133U9xA01 = tg22.A01(i);
                    List list2 = ((AbstractC59358Tmu) interfaceC60133U9xA01).A04;
                    int size = ((SQl) interfaceC60133U9xA01).A04.size();
                    int i2 = 0;
                    while (i2 < list2.size() && i2 < size) {
                        String str = (i2 >= AnonymousClass001.A05(list2) || i2 >= size + (-1)) ? ((AbstractC59358Tmu) tg22.A01(i)).A03 : null;
                        Integer num2 = ((AbstractC59358Tmu) interfaceC60133U9xA01).A02;
                        int iA06 = AbstractC93754aD.A06(list2, i2);
                        TDN tdn = new TDN();
                        tdn.A04 = str;
                        tdn.A03 = num2;
                        tdn.A01 = Float.NaN;
                        tdn.A00 = Float.NaN;
                        tdn.A02 = iA06;
                        list.add(tdn);
                        i2++;
                    }
                }
                sQi.A06 = (TDN[]) list.toArray(new TDN[list.size()]);
                Paint paint = sQy.A02;
                paint.setTextSize(((TDM) sQi).A00);
                paint.setColor(((TDM) sQi).A03);
                TH2 th2 = ((SeZ) sQy).A00;
                float fA01 = TUO.A01(8.0f);
                float fA012 = TUO.A01(3.0f);
                float fA013 = TUO.A01(5.0f);
                float fA014 = TUO.A01(6.0f);
                float fA015 = TUO.A01(0.0f);
                TDN[] tdnArr = sQi.A06;
                int length = tdnArr.length;
                TUO.A01(5.0f);
                float f3 = 0.0f;
                float f4 = 0.0f;
                for (TDN tdn2 : sQi.A06) {
                    float fA016 = TUO.A01(Float.isNaN(tdn2.A01) ? 8.0f : tdn2.A01);
                    if (fA016 > f4) {
                        f4 = fA016;
                    }
                    String str2 = tdn2.A04;
                    if (str2 != null) {
                        float fMeasureText = (int) paint.measureText(str2);
                        if (fMeasureText > f3) {
                            f3 = fMeasureText;
                        }
                    }
                }
                float f5 = 0.0f;
                for (TDN tdn3 : sQi.A06) {
                    String str3 = tdn3.A04;
                    if (str3 != null) {
                        float fA02 = TUO.A02(paint, str3);
                        if (fA02 > f5) {
                            f5 = fA02;
                        }
                    }
                }
                Paint.FontMetrics fontMetrics = TUO.A02;
                paint.getFontMetrics(fontMetrics);
                float f6 = fontMetrics.descent - fontMetrics.ascent;
                paint.getFontMetrics(fontMetrics);
                float f7 = (fontMetrics.ascent - fontMetrics.top) + fontMetrics.bottom + fA015;
                th2.A04.width();
                List list3 = sQi.A03;
                list3.clear();
                List list4 = sQi.A04;
                list4.clear();
                List list5 = sQi.A05;
                list5.clear();
                int i3 = -1;
                float fMax = 0.0f;
                float f8 = 0.0f;
                float f9 = 0.0f;
                for (int i4 = 0; i4 < length; i4++) {
                    TDN tdn4 = tdnArr[i4];
                    boolean zA1X = AbstractC93744aC.A1X(tdn4.A03, num);
                    float f10 = tdn4.A01;
                    float fA017 = Float.isNaN(f10) ? fA01 : TUO.A01(f10);
                    String str4 = tdn4.A04;
                    list3.add(false);
                    float f11 = i3 == -1 ? 0.0f : f8 + fA012;
                    if (str4 != null) {
                        list4.add(TUO.A03(paint, str4));
                        f8 = f11 + (zA1X ? fA013 + fA017 : 0.0f) + ((SR1) list4.get(i4)).A01;
                    } else {
                        SR1 sr1 = (SR1) SR1.A02.A02();
                        sr1.A01 = 0.0f;
                        sr1.A00 = 0.0f;
                        list4.add(sr1);
                        f8 = f11 + (zA1X ? fA017 : 0.0f);
                        if (i3 == -1) {
                            i3 = i4;
                        }
                        if (i4 == length - 1) {
                        }
                    }
                    float f12 = fA014;
                    if (f9 == 0.0f) {
                        f12 = 0.0f;
                    }
                    f9 += f12 + f8;
                    if (i4 == length - 1) {
                        SR1 sr12 = (SR1) SR1.A02.A02();
                        sr12.A01 = f9;
                        sr12.A00 = f6;
                        list5.add(sr12);
                        fMax = Math.max(fMax, f9);
                    }
                    if (str4 != null) {
                        i3 = -1;
                    }
                }
                sQi.A01 = fMax;
                float size2 = (f6 * list5.size()) + (f7 * (list5.size() == 0 ? 0 : AnonymousClass001.A05(list5)));
                sQi.A00 = size2;
                sQi.A00 = size2 + ((TDM) sQi).A02;
                sQi.A01 += ((TDM) sQi).A01;
            }
            sQe.A02();
        }
    }

    public void A04(C57272Sk5 c57272Sk5) {
        C57272Sk5 c57272Sk52;
        C57272Sk5[] c57272Sk5Arr = null;
        if (c57272Sk5 != null) {
            TG2 tg2 = this.A09;
            int i = c57272Sk5.A06;
            List list = tg2.A06;
            if (i < list.size()) {
                if (((SQl) ((InterfaceC60133U9x) list.get(i))).AmV(C0RG.A0C, c57272Sk5.A02, c57272Sk5.A04) != null) {
                    c57272Sk5Arr = new C57272Sk5[]{c57272Sk5};
                }
            }
        }
        this.A0N = c57272Sk5Arr;
        if (c57272Sk5Arr == null || c57272Sk5Arr.length <= 0 || (c57272Sk52 = c57272Sk5Arr[0]) == null) {
            this.A0C.A03 = null;
        } else {
            this.A0C.A03 = c57272Sk52;
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1993195364);
        super.onDetachedFromWindow();
        C0DX.A0C(1342634092, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.A09 == null) {
            if (TextUtils.isEmpty(this.A0G)) {
                return;
            }
            SR2 sr2A00 = SR2.A00(AbstractC36435HSq.A04(this) / 2.0f, AbstractC36435HSq.A05(this) / 2.0f);
            canvas.drawText(this.A0G, sr2A00.A00, sr2A00.A01, this.A03);
            return;
        }
        if (this.A0L) {
            return;
        }
        A02();
        this.A0L = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            getChildAt(i5).layout(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iA01 = (int) TUO.A01(50.0f);
        setMeasuredDimension(Math.max(getSuggestedMinimumWidth(), View.resolveSize(iA01, i)), Math.max(getSuggestedMinimumHeight(), View.resolveSize(iA01, i2)));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1803523054);
        if (i > 0 && i2 > 0 && i < 10000 && i2 < 10000) {
            TH2 th2 = this.A0F;
            float f = i;
            float f2 = i2;
            RectF rectF = th2.A04;
            float f3 = rectF.left;
            float f4 = rectF.top;
            float f5 = th2.A01 - rectF.right;
            float f6 = th2.A00 - rectF.bottom;
            th2.A00 = f2;
            th2.A01 = f;
            rectF.set(f3, f4, f - f5, f2 - f6);
        }
        A03();
        ArrayList arrayList = this.A0H;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            post((Runnable) it.next());
        }
        arrayList.clear();
        super.onSizeChanged(i, i2, i3, i4);
        C0DX.A0C(-2063756520, iA06);
    }
}
