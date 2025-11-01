package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.facebook.resources.p103ui.FbTextView;
import com.github.mikephil.charting.data.Entry;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public abstract class SQe extends AbstractC56362S3g implements InterfaceC60080U6x {
    public Matrix A00;
    public Matrix A01;
    public Paint A02;
    public Paint A03;
    public RectF A04;
    public SQg A05;
    public SQg A06;
    public SQq A07;
    public SQr A08;
    public SQr A09;
    public SR0 A0A;
    public SR0 A0B;
    public TNN A0C;
    public TNN A0D;
    public boolean A0E;
    public boolean A0F;
    public float[] A0G;

    @Override // android.view.View
    public void computeScroll() {
        S3Q s3q = super.A0C;
        if (s3q instanceof SQp) {
            SQp sQp = (SQp) s3q;
            SR2 sr2 = sQp.A09;
            if (sr2.A00 == 0.0f && sr2.A01 == 0.0f) {
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = sr2.A00;
            AbstractC56362S3g abstractC56362S3g = ((S3Q) sQp).A02;
            float f2 = abstractC56362S3g.A00;
            float f3 = f * f2;
            sr2.A00 = f3;
            float f4 = sr2.A01 * f2;
            sr2.A01 = f4;
            float f5 = (jCurrentAnimationTimeMillis - sQp.A05) / 1000.0f;
            SR2 sr22 = sQp.A08;
            float f6 = sr22.A00 + (f3 * f5);
            sr22.A00 = f6;
            float f7 = sr22.A01 + (f4 * f5);
            sr22.A01 = f7;
            MotionEvent motionEventObtain = MotionEvent.obtain(jCurrentAnimationTimeMillis, jCurrentAnimationTimeMillis, 2, f6, f7, 0);
            SQe sQe = (SQe) abstractC56362S3g;
            float f8 = sQe.A0E ? sr22.A00 - sQp.A0B.A00 : 0.0f;
            float f9 = sQe.A0F ? sr22.A01 - sQp.A0B.A01 : 0.0f;
            sQp.A06.set(sQp.A07);
            sQp.A06.postTranslate(f8, f9);
            motionEventObtain.recycle();
            TH2 th2 = abstractC56362S3g.A0F;
            Matrix matrix = sQp.A06;
            th2.A00(matrix, abstractC56362S3g, false);
            sQp.A06 = matrix;
            sQp.A05 = jCurrentAnimationTimeMillis;
            if (Math.abs(sr2.A00) >= 0.01d || Math.abs(sr2.A01) >= 0.01d) {
                int i = TUO.A00;
                abstractC56362S3g.postInvalidateOnAnimation();
                return;
            }
            sQe.A02();
            abstractC56362S3g.postInvalidate();
            SR2 sr23 = sQp.A09;
            sr23.A00 = 0.0f;
            sr23.A01 = 0.0f;
        }
    }

    @Override // android.view.View
    public float getScaleX() {
        TH2 th2 = super.A0F;
        if (th2 == null) {
            return 1.0f;
        }
        return th2.A02;
    }

    @Override // android.view.View
    public float getScaleY() {
        TH2 th2 = super.A0F;
        if (th2 == null) {
            return 1.0f;
        }
        return th2.A03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:577:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:936:0x0cad  */
    /* JADX WARN: Removed duplicated region for block: B:940:0x0cc7  */
    /* JADX WARN: Removed duplicated region for block: B:958:0x0d11  */
    /* JADX WARN: Removed duplicated region for block: B:978:0x0d65  */
    @Override // p000X.AbstractC56362S3g, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        C57272Sk5[] c57272Sk5Arr;
        float fA04;
        float f;
        float fA05;
        float f2;
        float f3;
        int i;
        float f4;
        C58385TCl c58385TCl;
        int length;
        SQl sQl;
        Entry entryAmV;
        Entry entryAmV2;
        int i2;
        int i3;
        int length2;
        super.onDraw(canvas);
        if (super.A09 == null) {
            return;
        }
        System.currentTimeMillis();
        SQg sQg = this.A05;
        if (((TDM) sQg).A04) {
            this.A08.A01(((SQj) sQg).A01, ((SQj) sQg).A00);
        }
        SQg sQg2 = this.A06;
        if (((TDM) sQg2).A04) {
            this.A09.A01(((SQj) sQg2).A01, ((SQj) sQg2).A00);
        }
        SQf sQf = super.A08;
        if (((TDM) sQf).A04) {
            this.A07.A01(((SQj) sQf).A01, ((SQj) sQf).A00);
        }
        SQq sQq = this.A07;
        SQf sQf2 = sQq.A04;
        if (sQf2.A08 && ((TDM) sQf2).A04) {
            Paint paint = ((SQz) sQq).A01;
            AbstractC56226RyZ.A17(paint);
            if (sQf2.A01 == C0RG.A00) {
                RectF rectF = ((SeZ) sQq).A00.A04;
                float f5 = rectF.left;
                float f6 = rectF.top;
                canvas.drawLine(f5, f6, rectF.right, f6, paint);
            }
            if (sQf2.A01 == C0RG.A01) {
                RectF rectF2 = ((SeZ) sQq).A00.A04;
                float f7 = rectF2.left;
                float f8 = rectF2.bottom;
                canvas.drawLine(f7, f8, rectF2.right, f8, paint);
            }
        }
        this.A08.A05(canvas);
        this.A09.A05(canvas);
        SQq sQq2 = this.A07;
        SQf sQf3 = sQq2.A04;
        if (sQf3.A09 && ((TDM) sQf3).A04) {
            int iSave = canvas.save();
            RectF rectF3 = sQq2.A02;
            rectF3.set(((SeZ) sQq2).A00.A04);
            rectF3.inset(-1.0f, 0.0f);
            canvas.clipRect(rectF3);
            float[] fArr = sQq2.A05;
            if (fArr.length != ((SQz) sQq2).A03.A05 * 2) {
                fArr = new float[sQf3.A05 * 2];
                sQq2.A05 = fArr;
            }
            int i4 = 0;
            while (true) {
                length2 = fArr.length;
                if (i4 >= length2) {
                    break;
                }
                float[] fArr2 = sQf3.A0B;
                int i5 = i4 / 2;
                fArr[i4] = fArr2[i5];
                fArr[i4 + 1] = fArr2[i5];
                i4 += 2;
            }
            ((SQz) sQq2).A04.A06(fArr);
            Paint paint2 = ((SQz) sQq2).A02;
            AbstractC56226RyZ.A17(paint2);
            Path path = sQq2.A01;
            path.reset();
            for (int i6 = 0; i6 < length2; i6 += 2) {
                float f9 = fArr[i6];
                TH2 th2 = ((SeZ) sQq2).A00;
                path.moveTo(f9, th2.A04.bottom);
                path.lineTo(f9, th2.A04.top);
                canvas.drawPath(path, paint2);
                path.reset();
            }
            canvas.restoreToCount(iSave);
        }
        this.A08.A06(canvas);
        this.A09.A06(canvas);
        int iSave2 = canvas.save();
        canvas.clipRect(super.A0F.A04);
        SQt sQt = (SQt) super.A0D;
        TH2 th22 = ((SeZ) sQt).A00;
        int i7 = (int) th22.A01;
        int i8 = (int) th22.A00;
        WeakReference weakReference = sQt.A07;
        if (weakReference != null && ((Bitmap) weakReference.get()).getWidth() == i7 && ((Bitmap) sQt.A07.get()).getHeight() == i8) {
            ((Bitmap) sQt.A07.get()).eraseColor(0);
            InterfaceC60202UDh interfaceC60202UDh = sQt.A06;
            while (r22.hasNext()) {
            }
            canvas.drawBitmap((Bitmap) sQt.A07.get(), 0.0f, 0.0f, ((SQx) sQt).A02);
        } else if (i7 > 0 && i8 > 0) {
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(Bitmap.createBitmap(i7, i8, sQt.A00));
            sQt.A07 = weakReferenceA1C;
            sQt.A01 = new Canvas((Bitmap) weakReferenceA1C.get());
            ((Bitmap) sQt.A07.get()).eraseColor(0);
            InterfaceC60202UDh interfaceC60202UDh2 = sQt.A06;
            for (SQn sQn : ((AbstractC56362S3g) interfaceC60202UDh2).A09.A06) {
                if (((SQl) sQn).A04.size() >= 1) {
                    Paint paint3 = ((SQx) sQt).A02;
                    paint3.setStrokeWidth(sQn.A01);
                    paint3.setPathEffect(null);
                    int iIntValue = sQn.A05.intValue();
                    if (iIntValue == 2) {
                        float f10 = ((SQx) sQt).A04.A01;
                        TNN tnn = ((SQe) interfaceC60202UDh2).A0C;
                        TF1 tf1 = ((SQw) sQt).A00;
                        tf1.A00(interfaceC60202UDh2, sQn);
                        Path path2 = sQt.A04;
                        path2.reset();
                        if (tf1.A02 >= 1) {
                            int i9 = tf1.A01 + 1;
                            Entry entryA00 = SQl.A00(sQn, Math.max(i9 - 2, 0));
                            Entry entryA002 = SQl.A00(sQn, Math.max(i9 - 1, 0));
                            if (entryA002 != null) {
                                path2.moveTo(entryA002.A00, entryA002.A01 * f10);
                                int i10 = tf1.A01 + 1;
                                int i11 = -1;
                                int i12 = i10;
                                Entry entry = entryA002;
                                while (i10 <= tf1.A02 + tf1.A01) {
                                    if (i11 != i10) {
                                        entryA002 = SQl.A00(sQn, i10);
                                    }
                                    i11 = i10 + 1;
                                    i10 = i11;
                                    if (i11 >= ((SQl) sQn).A04.size()) {
                                        i11 = i12;
                                    }
                                    Entry entryA003 = SQl.A00(sQn, i11);
                                    float f11 = entryA002.A00;
                                    float f12 = (f11 - entryA00.A00) * 0.2f;
                                    float f13 = entryA002.A01;
                                    float f14 = (f13 - entryA00.A01) * 0.2f;
                                    float f15 = entryA003.A00;
                                    float f16 = entry.A00;
                                    float f17 = entryA003.A01;
                                    float f18 = entry.A01;
                                    path2.cubicTo(f16 + f12, (f18 + f14) * f10, f11 - ((f15 - f16) * 0.2f), (f13 - ((f17 - f18) * 0.2f)) * f10, f11, f13 * f10);
                                    i12 = i10;
                                    entryA00 = entry;
                                    entry = entryA002;
                                    entryA002 = entryA003;
                                }
                                if (sQn.A09) {
                                    Path path3 = sQt.A03;
                                    path3.reset();
                                    path3.addPath(path2);
                                    Canvas canvas2 = sQt.A01;
                                    float fA00 = sQn.A04.A00(sQn, sQt.A06);
                                    path3.lineTo(SQl.A00(sQn, tf1.A01 + tf1.A02).A00, fA00);
                                    path3.lineTo(SQl.A00(sQn, tf1.A01).A00, fA00);
                                    TNN.A00(canvas2, path3, sQn, tnn);
                                }
                                Paint paint4 = ((SQx) sQt).A02;
                                paint4.setColor(AbstractC93754aD.A06(((AbstractC59358Tmu) sQn).A04, 0));
                                AbstractC36435HSq.A1Q(paint4);
                                tnn.A04(path2);
                                sQt.A01.drawPath(path2, paint4);
                                paint4.setPathEffect(null);
                            }
                        } else {
                            if (sQn.A09) {
                            }
                            Paint paint42 = ((SQx) sQt).A02;
                            paint42.setColor(AbstractC93754aD.A06(((AbstractC59358Tmu) sQn).A04, 0));
                            AbstractC36435HSq.A1Q(paint42);
                            tnn.A04(path2);
                            sQt.A01.drawPath(path2, paint42);
                            paint42.setPathEffect(null);
                        }
                    } else if (iIntValue != 3) {
                        int size = ((SQl) sQn).A04.size();
                        Integer num = sQn.A05;
                        Integer num2 = C0RG.A01;
                        boolean zA1W = C18O.A1W(num, num2);
                        int i13 = zA1W ? 4 : 2;
                        TNN tnn2 = ((SQe) interfaceC60202UDh2).A0C;
                        float f19 = ((SQx) sQt).A04.A01;
                        Paint paint5 = ((SQx) sQt).A02;
                        AbstractC36435HSq.A1Q(paint5);
                        TF1 tf12 = ((SQw) sQt).A00;
                        tf12.A00(interfaceC60202UDh2, sQn);
                        if (sQn.A09 && size > 0) {
                            Path path4 = sQt.A05;
                            int i14 = tf12.A01;
                            int i15 = tf12.A02 + i14;
                            int i16 = 0;
                            do {
                                i2 = (i16 * 128) + i14;
                                int i17 = i2 + 128;
                                i3 = i17;
                                if (i17 > i15) {
                                    i3 = i15;
                                }
                                if (i2 <= i3) {
                                    float fA002 = sQn.A04.A00(sQn, interfaceC60202UDh2);
                                    float f20 = ((SQx) sQt).A04.A01;
                                    boolean zA1W2 = C18O.A1W(sQn.A05, num2);
                                    path4.reset();
                                    Entry entryA004 = SQl.A00(sQn, i2);
                                    float f21 = entryA004.A00;
                                    path4.moveTo(f21, fA002);
                                    path4.lineTo(f21, entryA004.A01 * f20);
                                    int i18 = i2 + 1;
                                    Entry entryA005 = null;
                                    while (true) {
                                        Entry entry2 = entryA005;
                                        int i19 = i18;
                                        if (i19 > i3) {
                                            break;
                                        }
                                        entryA005 = SQl.A00(sQn, i19);
                                        if (zA1W2 && entry2 != null) {
                                            path4.lineTo(entryA005.A00, entry2.A01 * f20);
                                        }
                                        path4.lineTo(entryA005.A00, entryA005.A01 * f20);
                                        i18++;
                                    }
                                    if (entryA005 != null) {
                                        path4.lineTo(entryA005.A00, fA002);
                                    }
                                    TNN.A00(canvas, path4, sQn, tnn2);
                                }
                                i16++;
                            } while (i2 <= i3);
                        }
                        int size2 = ((AbstractC59358Tmu) sQn).A04.size();
                        float[] fArr3 = sQt.A0A;
                        if (size2 > 1) {
                            int i20 = i13 * 2;
                            if (fArr3.length <= i20) {
                                sQt.A0A = new float[i13 * 4];
                            }
                            for (int i21 = tf12.A01; i21 <= tf12.A02 + tf12.A01; i21++) {
                                Entry entryA006 = SQl.A00(sQn, i21);
                                if (entryA006 != null) {
                                    float[] fArr4 = sQt.A0A;
                                    fArr4[0] = entryA006.A00;
                                    fArr4[1] = entryA006.A01 * f19;
                                    if (i21 < tf12.A00) {
                                        Entry entryA007 = SQl.A00(sQn, i21 + 1);
                                        if (entryA007 == null) {
                                            break;
                                        }
                                        fArr4 = sQt.A0A;
                                        float f22 = entryA007.A00;
                                        fArr4[2] = f22;
                                        if (zA1W) {
                                            float f23 = fArr4[1];
                                            fArr4[3] = f23;
                                            fArr4[4] = fArr4[2];
                                            fArr4[5] = f23;
                                            fArr4[6] = f22;
                                            fArr4[7] = entryA007.A01 * f19;
                                        } else {
                                            fArr4[3] = entryA007.A01 * f19;
                                        }
                                    } else {
                                        fArr4[2] = fArr4[0];
                                        fArr4[3] = fArr4[1];
                                    }
                                    tnn2.A06(fArr4);
                                    TH2 th23 = ((SeZ) sQt).A00;
                                    float[] fArr5 = sQt.A0A;
                                    if (!th23.A02(fArr5[0])) {
                                        break;
                                    }
                                    if (th23.A01(fArr5[2])) {
                                        float f24 = fArr5[1];
                                        RectF rectF4 = th23.A04;
                                        if (rectF4.top <= f24 || rectF4.bottom >= ((int) (fArr5[3] * 100.0f)) / 100.0f) {
                                            List list = ((AbstractC59358Tmu) sQn).A04;
                                            paint5.setColor(AbstractC93754aD.A06(list, i21 % list.size()));
                                            canvas.drawLines(sQt.A0A, 0, i20, paint5);
                                        }
                                    }
                                }
                            }
                        } else {
                            int length3 = fArr3.length;
                            int iMax = Math.max(size * i13, i13);
                            if (length3 < iMax * 2) {
                                sQt.A0A = new float[iMax * 4];
                            }
                            if (((SQl) sQn).A04.get(tf12.A01) != null) {
                                int i22 = 0;
                                for (int i23 = tf12.A01; i23 <= tf12.A02 + tf12.A01; i23++) {
                                    int i24 = i23 - 1;
                                    if (i23 == 0) {
                                        i24 = 0;
                                    }
                                    Entry entryA008 = SQl.A00(sQn, i24);
                                    Entry entryA009 = SQl.A00(sQn, i23);
                                    if (entryA008 != null && entryA009 != null) {
                                        float[] fArr6 = sQt.A0A;
                                        int i25 = i22 + 1;
                                        fArr6[i22] = entryA008.A00;
                                        int i26 = i25 + 1;
                                        float f25 = entryA008.A01 * f19;
                                        fArr6[i25] = f25;
                                        if (zA1W) {
                                            int i27 = i26 + 1;
                                            float f26 = entryA009.A00;
                                            fArr6[i26] = f26;
                                            int i28 = i27 + 1;
                                            fArr6[i27] = f25;
                                            int i29 = i28 + 1;
                                            fArr6[i28] = f26;
                                            i26 = i29 + 1;
                                            fArr6[i29] = f25;
                                        }
                                        int i30 = i26 + 1;
                                        fArr6[i26] = entryA009.A00;
                                        i22 = i30 + 1;
                                        fArr6[i30] = entryA009.A01 * f19;
                                    }
                                }
                                if (i22 > 0) {
                                    tnn2.A06(sQt.A0A);
                                    int iMax2 = Math.max((tf12.A02 + 1) * i13, i13) * 2;
                                    paint5.setColor(AbstractC93754aD.A06(((AbstractC59358Tmu) sQn).A04, 0));
                                    canvas.drawLines(sQt.A0A, 0, iMax2, paint5);
                                }
                            }
                        }
                        paint5.setPathEffect(null);
                    } else {
                        float f27 = ((SQx) sQt).A04.A01;
                        TNN tnn3 = ((SQe) interfaceC60202UDh2).A0C;
                        TF1 tf13 = ((SQw) sQt).A00;
                        tf13.A00(interfaceC60202UDh2, sQn);
                        Path path5 = sQt.A04;
                        path5.reset();
                        if (tf13.A02 >= 1) {
                            Entry entryA0010 = SQl.A00(sQn, tf13.A01);
                            path5.moveTo(entryA0010.A00, entryA0010.A01 * f27);
                            int i31 = tf13.A01 + 1;
                            while (i31 <= tf13.A02 + tf13.A01) {
                                Entry entryA0011 = SQl.A00(sQn, i31);
                                float f28 = entryA0010.A00;
                                float f29 = entryA0011.A00;
                                float f30 = f28 + ((f29 - f28) / 2.0f);
                                float f31 = entryA0010.A01 * f27;
                                float f32 = entryA0011.A01 * f27;
                                path5.cubicTo(f30, f31, f30, f32, f29, f32);
                                i31++;
                                entryA0010 = entryA0011;
                            }
                        }
                        if (sQn.A09) {
                            Path path6 = sQt.A03;
                            path6.reset();
                            path6.addPath(path5);
                            Canvas canvas3 = sQt.A01;
                            float fA003 = sQn.A04.A00(sQn, sQt.A06);
                            path6.lineTo(SQl.A00(sQn, tf13.A01 + tf13.A02).A00, fA003);
                            path6.lineTo(SQl.A00(sQn, tf13.A01).A00, fA003);
                            TNN.A00(canvas3, path6, sQn, tnn3);
                        }
                        Paint paint6 = ((SQx) sQt).A02;
                        paint6.setColor(AbstractC93754aD.A06(((AbstractC59358Tmu) sQn).A04, 0));
                        AbstractC36435HSq.A1Q(paint6);
                        tnn3.A04(path5);
                        sQt.A01.drawPath(path5, paint6);
                        paint6.setPathEffect(null);
                    }
                    paint3.setPathEffect(null);
                }
            }
            canvas.drawBitmap((Bitmap) sQt.A07.get(), 0.0f, 0.0f, ((SQx) sQt).A02);
        }
        C57272Sk5[] c57272Sk5Arr2 = this.A0N;
        if (c57272Sk5Arr2 != null && (length = c57272Sk5Arr2.length) > 0 && c57272Sk5Arr2[0] != null) {
            SQt sQt2 = (SQt) super.A0D;
            if (sQt2 instanceof SQs) {
                SQs sQs = (SQs) sQt2;
                Object obj = sQs.A06;
                TG2 tg2 = ((AbstractC56362S3g) obj).A09;
                int i32 = 0;
                do {
                    C57272Sk5 c57272Sk5 = c57272Sk5Arr2[i32];
                    SQk sQk = (SQk) tg2.A01(c57272Sk5.A06);
                    if (sQk != null && (entryAmV2 = sQk.AmV(C0RG.A0C, c57272Sk5.A02, c57272Sk5.A04)) != null) {
                        float fIndexOf = ((SQl) sQk).A04.indexOf(entryAmV2);
                        float size3 = ((SQl) sQk).A04.size();
                        C58384TCk c58384TCk = ((SQx) sQs).A04;
                        if (fIndexOf < size3 * c58384TCk.A00) {
                            SR0 sr0A01 = ((SQe) obj).A0C.A01(entryAmV2.A00, entryAmV2.A01 * c58384TCk.A01);
                            float f33 = (float) sr0A01.A00;
                            float f34 = (float) sr0A01.A01;
                            c57272Sk5.A00 = f33;
                            c57272Sk5.A01 = f34;
                            Paint paint7 = sQs.A01;
                            paint7.setColor(AbstractC93754aD.A06(((AbstractC59358Tmu) sQk).A04, 0));
                            sQs.A00(canvas, sQk, (float) sr0A01.A00, (float) sr0A01.A01);
                            canvas.drawCircle((float) sr0A01.A00, (float) sr0A01.A01, 12.0f, paint7);
                            float f35 = (float) sr0A01.A00;
                            float f36 = (float) sr0A01.A01;
                            Paint paint8 = new Paint();
                            paint8.setColor(sQs.A00);
                            canvas.drawCircle(f35, f36, 6.0f, paint8);
                        }
                    }
                    i32++;
                } while (i32 < length);
            } else {
                Object obj2 = sQt2.A06;
                TG2 tg22 = ((AbstractC56362S3g) obj2).A09;
                int i33 = 0;
                do {
                    C57272Sk5 c57272Sk52 = c57272Sk5Arr2[i33];
                    InterfaceC60203UDi interfaceC60203UDi = (InterfaceC60203UDi) tg22.A01(c57272Sk52.A06);
                    if (interfaceC60203UDi != 0 && (entryAmV = (sQl = (SQl) interfaceC60203UDi).AmV(C0RG.A0C, c57272Sk52.A02, c57272Sk52.A04)) != null) {
                        float fIndexOf2 = sQl.A04.indexOf(entryAmV);
                        float size4 = sQl.A04.size();
                        C58384TCk c58384TCk2 = ((SQx) sQt2).A04;
                        if (fIndexOf2 < size4 * c58384TCk2.A00) {
                            SR0 sr0A012 = ((SQe) obj2).A0C.A01(entryAmV.A00, entryAmV.A01 * c58384TCk2.A01);
                            float f37 = (float) sr0A012.A00;
                            float f38 = (float) sr0A012.A01;
                            c57272Sk52.A00 = f37;
                            c57272Sk52.A01 = f38;
                            sQt2.A00(canvas, interfaceC60203UDi, f37, f38);
                        }
                    }
                    i33++;
                } while (i33 < length);
            }
        }
        canvas.restoreToCount(iSave2);
        SQt sQt3 = (SQt) super.A0D;
        Paint paint9 = ((SQx) sQt3).A02;
        Paint.Style style = Paint.Style.FILL;
        paint9.setStyle(style);
        float f39 = ((SQx) sQt3).A04.A01;
        float[] fArr7 = sQt3.A09;
        fArr7[0] = 0.0f;
        fArr7[1] = 0.0f;
        InterfaceC60202UDh interfaceC60202UDh3 = sQt3.A06;
        List list2 = ((AbstractC56362S3g) interfaceC60202UDh3).A09.A06;
        for (int i34 = 0; i34 < list2.size(); i34++) {
            SQn sQn2 = (SQn) list2.get(i34);
            if (sQn2.A08 && ((SQl) sQn2).A04.size() != 0) {
                sQt3.A02.setColor(-1);
                TNN tnn4 = ((SQe) interfaceC60202UDh3).A0C;
                TF1 tf14 = ((SQw) sQt3).A00;
                tf14.A00(interfaceC60202UDh3, sQn2);
                float f40 = sQn2.A00;
                if (sQn2.A07) {
                    boolean z = 4.0f < f40;
                    HashMap map = sQt3.A08;
                    if (map.containsKey(sQn2)) {
                        c58385TCl = (C58385TCl) map.get(sQn2);
                    } else {
                        c58385TCl = new C58385TCl(sQt3);
                        map.put(sQn2, c58385TCl);
                    }
                    int size5 = sQn2.A06.size();
                    Bitmap[] bitmapArr = c58385TCl.A01;
                    if (bitmapArr == null || bitmapArr.length != size5) {
                        c58385TCl.A01 = new Bitmap[size5];
                        int size6 = sQn2.A06.size();
                        float f41 = sQn2.A00;
                        for (int i35 = 0; i35 < size6; i35++) {
                            int i36 = (int) (f41 * 2.1d);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i36, i36, Bitmap.Config.ARGB_4444);
                            Canvas canvas4 = new Canvas(bitmapCreateBitmap);
                            c58385TCl.A01[i35] = bitmapCreateBitmap;
                            SQt sQt4 = c58385TCl.A02;
                            Paint paint10 = ((SQx) sQt4).A02;
                            paint10.setColor(AbstractC93754aD.A06(sQn2.A06, i35));
                            canvas4.drawCircle(f41, f41, f41, paint10);
                            if (z) {
                                canvas4.drawCircle(f41, f41, 4.0f, sQt4.A02);
                            }
                        }
                    }
                    int i37 = tf14.A02;
                    int i38 = tf14.A01;
                    int i39 = i37 + i38;
                    while (i38 <= i39) {
                        Entry entryA0012 = SQl.A00(sQn2, i38);
                        if (entryA0012 != null) {
                            fArr7[0] = entryA0012.A00;
                            fArr7[1] = entryA0012.A01 * f39;
                            tnn4.A06(fArr7);
                            TH2 th24 = ((SeZ) sQt3).A00;
                            float f42 = fArr7[0];
                            if (th24.A02(f42)) {
                                if (th24.A01(f42)) {
                                    float f43 = fArr7[1];
                                    if (th24.A03(f43)) {
                                        Bitmap[] bitmapArr2 = c58385TCl.A01;
                                        Bitmap bitmap = bitmapArr2[i38 % bitmapArr2.length];
                                        if (bitmap != null) {
                                            canvas.drawBitmap(bitmap, f42 - f40, f43 - f40, (Paint) null);
                                        }
                                    }
                                }
                                i38++;
                            }
                        }
                    }
                }
            }
        }
        if (((TDM) super.A08).A04) {
            SQq sQq3 = this.A07;
            List list3 = sQq3.A04.A07;
            if (list3.size() > 0) {
                float[] fArr8 = sQq3.A06;
                fArr8[0] = 0.0f;
                fArr8[1] = 0.0f;
                if (0 < list3.size()) {
                    list3.get(0);
                    throw AnonymousClass001.A0R("isEnabled");
                }
            }
        }
        if (((TDM) this.A05).A04) {
            this.A08.A03();
        }
        if (((TDM) this.A06).A04) {
            this.A09.A03();
        }
        SQq sQq4 = this.A07;
        SQf sQf4 = sQq4.A04;
        if (((TDM) sQf4).A04) {
            float f44 = ((TDM) sQf4).A02;
            Paint paint11 = ((SQz) sQq4).A00;
            paint11.setTypeface(null);
            paint11.setTextSize(((TDM) sQf4).A00);
            paint11.setColor(((TDM) sQf4).A03);
            SR2 sr2A00 = SR2.A00(0.0f, 0.0f);
            Integer num3 = sQf4.A01;
            if (num3 == C0RG.A00) {
                sr2A00.A00 = 0.5f;
                sr2A00.A01 = 1.0f;
                f4 = ((SeZ) sQq4).A00.A04.top - f44;
            } else {
                if (num3 != C0RG.A01) {
                    sr2A00.A00 = 0.5f;
                    sr2A00.A01 = 1.0f;
                    SQq.A00(canvas, sQq4, sr2A00, ((SeZ) sQq4).A00.A04.top - f44);
                }
                sr2A00.A00 = 0.5f;
                sr2A00.A01 = 0.0f;
                f4 = ((SeZ) sQq4).A00.A04.bottom + f44;
            }
            SQq.A00(canvas, sQq4, sr2A00, f4);
            SR2.A02.A03(sr2A00);
        }
        this.A08.A04(canvas);
        this.A09.A04(canvas);
        SQt sQt5 = (SQt) super.A0D;
        InterfaceC60202UDh interfaceC60202UDh4 = sQt5.A06;
        if (((AbstractC56362S3g) interfaceC60202UDh4).A09.A00() < 100.0f * ((SeZ) sQt5).A00.A02) {
            List list4 = ((AbstractC56362S3g) interfaceC60202UDh4).A09.A06;
            for (int i40 = 0; i40 < list4.size(); i40++) {
                SQn sQn3 = (SQn) list4.get(i40);
                Paint paint12 = ((SQx) sQt5).A03;
                paint12.setTypeface(null);
                paint12.setTextSize(17.0f);
                TNN tnn5 = ((SQe) interfaceC60202UDh4).A0C;
                int i41 = (int) (sQn3.A00 * 1.75f);
                if (!sQn3.A08) {
                    i41 /= 2;
                }
                TF1 tf15 = ((SQw) sQt5).A00;
                tf15.A00(interfaceC60202UDh4, sQn3);
                C58384TCk c58384TCk3 = ((SQx) sQt5).A04;
                float f45 = c58384TCk3.A00;
                float f46 = c58384TCk3.A01;
                int i42 = tf15.A01;
                int i43 = (((int) ((tf15.A00 - i42) * f45)) + 1) * 2;
                float[] fArr9 = tnn5.A06;
                if (fArr9.length != i43) {
                    fArr9 = new float[i43];
                    tnn5.A06 = fArr9;
                }
                for (int i44 = 0; i44 < i43; i44 += 2) {
                    Entry entryA0013 = SQl.A00(sQn3, (i44 / 2) + i42);
                    if (entryA0013 != null) {
                        fArr9[i44] = entryA0013.A00;
                        i = i44 + 1;
                        f3 = entryA0013.A01 * f46;
                    } else {
                        f3 = 0.0f;
                        fArr9[i44] = 0.0f;
                        i = i44 + 1;
                    }
                    fArr9[i] = f3;
                }
                Matrix matrix = tnn5.A00;
                matrix.set(tnn5.A02);
                matrix.postConcat(tnn5.A04.A06);
                matrix.postConcat(tnn5.A01);
                matrix.mapPoints(fArr9);
                SR2 sr2 = ((AbstractC59358Tmu) sQn3).A00;
                C58534TMe c58534TMe = SR2.A02;
                SR2 sr22 = (SR2) c58534TMe.A02();
                float f47 = sr2.A00;
                sr22.A00 = f47;
                sr22.A01 = sr2.A01;
                sr22.A00 = TUO.A01(f47);
                sr22.A01 = TUO.A01(sr22.A01);
                for (int i45 = 0; i45 < fArr9.length; i45 += 2) {
                    float f48 = fArr9[i45];
                    float f49 = fArr9[i45 + 1];
                    TH2 th25 = ((SeZ) sQt5).A00;
                    if (th25.A02(f48)) {
                        if (th25.A01(f48) && th25.A03(f49)) {
                            Entry entryA0014 = SQl.A00(sQn3, (i45 / 2) + tf15.A01);
                            if (((AbstractC59358Tmu) sQn3).A06) {
                                C57241SjT c57241SjT = ((AbstractC59358Tmu) sQn3).A07;
                                if (c57241SjT == null) {
                                    c57241SjT = TUO.A07;
                                }
                                float f50 = entryA0014.A01;
                                List list5 = ((AbstractC59358Tmu) sQn3).A05;
                                int iA06 = AbstractC93754aD.A06(list5, (i45 / 2) % list5.size());
                                Paint paint13 = ((SQx) sQt5).A03;
                                paint13.setColor(iA06);
                                canvas.drawText(c57241SjT.A00.format(f50), f48, f49 - i41, paint13);
                            }
                        }
                    }
                }
                c58534TMe.A03(sr22);
            }
        }
        SQy sQy = super.A0E;
        SQi sQi = sQy.A04;
        if (((TDM) sQi).A04) {
            Paint paint14 = sQy.A02;
            paint14.setTextSize(((TDM) sQi).A00);
            paint14.setColor(((TDM) sQi).A03);
            Paint.FontMetrics fontMetrics = sQy.A00;
            int i46 = TUO.A00;
            paint14.getFontMetrics(fontMetrics);
            float f51 = fontMetrics.descent - fontMetrics.ascent;
            paint14.getFontMetrics(fontMetrics);
            float fA01 = (fontMetrics.ascent - fontMetrics.top) + fontMetrics.bottom + TUO.A01(0.0f);
            float fA02 = f51 - (TUO.A02(paint14, "ABC") / 2.0f);
            TDN[] tdnArr = sQi.A06;
            float fA012 = TUO.A01(5.0f);
            float fA013 = TUO.A01(6.0f);
            float fA014 = TUO.A01(8.0f);
            float fA015 = TUO.A01(3.0f);
            float f52 = ((TDM) sQi).A02;
            float f53 = ((TDM) sQi).A01;
            TH2 th26 = ((SeZ) sQy).A00;
            float f54 = f53 + th26.A04.left;
            List list6 = sQi.A04;
            List list7 = sQi.A03;
            float f55 = (th26.A00 - f52) - sQi.A00;
            int length4 = tdnArr.length;
            float f56 = f54;
            for (int i47 = 0; i47 < length4; i47++) {
                TDN tdn = tdnArr[i47];
                boolean zA1X = AbstractC93744aC.A1X(tdn.A03, C0RG.A00);
                float f57 = tdn.A01;
                float fA016 = Float.isNaN(f57) ? fA014 : TUO.A01(f57);
                if (i47 < list7.size() && AnonymousClass001.A1U(list7.get(i47))) {
                    f55 += f51 + fA01;
                    f56 = f54;
                }
                String str = tdn.A04;
                boolean zA1T = AnonymousClass001.A1T(str);
                if (zA1X) {
                    float f58 = f55 + fA02;
                    int i48 = tdn.A02;
                    if (i48 != 1122868 && i48 != 1122867 && i48 != 0) {
                        int iSave3 = canvas.save();
                        Integer num4 = tdn.A03;
                        if (num4 == C0RG.A0C) {
                            num4 = sQi.A02;
                        }
                        Paint paint15 = sQy.A01;
                        paint15.setColor(i48);
                        float f59 = tdn.A01;
                        if (Float.isNaN(f59)) {
                            f59 = 8.0f;
                        }
                        float fA017 = TUO.A01(f59);
                        float f60 = fA017 / 2.0f;
                        int iIntValue2 = num4.intValue();
                        if (iIntValue2 == 2 || iIntValue2 == 4) {
                            paint15.setStyle(style);
                            canvas.drawCircle(f56 + f60, f58, f60, paint15);
                        } else if (iIntValue2 == 3) {
                            paint15.setStyle(style);
                            canvas.drawRect(f56, f58 - f60, f56 + fA017, f58 + f60, paint15);
                        } else if (iIntValue2 == 5) {
                            float f61 = tdn.A00;
                            if (Float.isNaN(f61)) {
                                f61 = 3.0f;
                            }
                            float fA018 = TUO.A01(f61);
                            AbstractC36435HSq.A1Q(paint15);
                            paint15.setStrokeWidth(fA018);
                            paint15.setPathEffect(null);
                            Path path7 = sQy.A03;
                            path7.reset();
                            path7.moveTo(f56, f58);
                            path7.lineTo(f56 + fA017, f58);
                            canvas.drawPath(path7, paint15);
                        }
                        canvas.restoreToCount(iSave3);
                    }
                    f56 += fA016;
                }
                if (zA1T) {
                    f2 = fA015;
                } else {
                    if (zA1X) {
                        f56 += fA012;
                    }
                    canvas.drawText(str, f56, f55 + f51, sQy.A02);
                    f56 += ((SR1) list6.get(i47)).A01;
                    f2 = fA013;
                }
                f56 += f2;
            }
        }
        SQh sQh = super.A05;
        if (sQh != null && sQh.A04) {
            super.A02.setTypeface(null);
            super.A02.setTextSize(((TDM) super.A05).A00);
            super.A02.setColor(super.A05.A03);
            super.A02.setTextAlign(super.A05.A00);
            float fA042 = AbstractC36435HSq.A04(this);
            TH2 th27 = super.A0F;
            canvas.drawText("Description Label", (fA042 - (th27.A01 - th27.A04.right)) - super.A05.A01, (AbstractC36435HSq.A05(this) - (th27.A00 - th27.A04.bottom)) - super.A05.A02, super.A02);
        }
        if (super.A06 == null || !this.A0J || (c57272Sk5Arr = this.A0N) == null || c57272Sk5Arr.length <= 0 || c57272Sk5Arr[0] == null) {
            return;
        }
        int i49 = 0;
        while (true) {
            C57272Sk5[] c57272Sk5Arr3 = this.A0N;
            if (i49 >= c57272Sk5Arr3.length) {
                return;
            }
            C57272Sk5 c57272Sk53 = c57272Sk5Arr3[i49];
            InterfaceC60133U9x interfaceC60133U9xA01 = super.A09.A01(c57272Sk53.A06);
            TG2 tg23 = super.A09;
            C57272Sk5 c57272Sk54 = this.A0N[i49];
            int i50 = c57272Sk54.A06;
            List list8 = tg23.A06;
            Entry entryAmV3 = i50 >= list8.size() ? null : ((SQl) ((InterfaceC60133U9x) list8.get(i50))).AmV(C0RG.A0C, c57272Sk54.A02, c57272Sk54.A04);
            int iIndexOf = ((SQl) interfaceC60133U9xA01).A04.indexOf(entryAmV3);
            if (entryAmV3 != null && iIndexOf <= r8.A04.size() * super.A04.A00) {
                float f62 = c57272Sk53.A01;
                float[] fArr10 = {c57272Sk53.A00, f62};
                TH2 th28 = super.A0F;
                float f63 = fArr10[0];
                if (th28.A01(f63) && th28.A02(f63) && th28.A03(f62)) {
                    C56368S3n c56368S3n = (C56368S3n) super.A06;
                    FbTextView fbTextView = c56368S3n.A01;
                    String str2 = c56368S3n.A07;
                    fbTextView.setText(str2);
                    fbTextView.setVisibility(str2.length() == 0 ? 8 : 0);
                    C271818c c271818cA00 = C271818c.A00(16469);
                    FbTextView fbTextView2 = c56368S3n.A02;
                    String str3 = c56368S3n.A08;
                    String strValueOf = "";
                    if (str3 != null) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str3, ((C1D3) c271818cA00.get()).A04());
                        if (c56368S3n.A0B) {
                            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                        }
                        String string = simpleDateFormat.format(Long.valueOf(TimeUnit.SECONDS.toMillis((long) entryAmV3.A00)));
                        if (string == null) {
                            string = Float.valueOf(entryAmV3.A00).toString();
                            if (string == null) {
                                string = "";
                            }
                        }
                        fbTextView2.setText(string);
                        FbTextView fbTextView3 = c56368S3n.A03;
                        Function1 function1 = c56368S3n.A0A;
                        Float fValueOf = Float.valueOf(entryAmV3.A01);
                        if (function1 != null) {
                            strValueOf = String.valueOf(function1.invoke(fValueOf));
                        } else {
                            String string2 = fValueOf.toString();
                            if (string2 != null) {
                                strValueOf = string2;
                            }
                        }
                        fbTextView3.setText(strValueOf);
                        c56368S3n.A05 = Float.valueOf(c57272Sk53.A03);
                        c56368S3n.A06 = Float.valueOf(c57272Sk53.A05);
                        c56368S3n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                        c56368S3n.layout(0, 0, c56368S3n.getMeasuredWidth(), c56368S3n.getMeasuredHeight());
                        InterfaceC60079U6w interfaceC60079U6w = super.A06;
                        float f64 = fArr10[0];
                        float f65 = fArr10[1];
                        C56368S3n c56368S3n2 = (C56368S3n) interfaceC60079U6w;
                        float f66 = (-c56368S3n2.getWidth()) / 2.0f;
                        float f67 = (-c56368S3n2.getHeight()) / 2.0f;
                        Float f68 = c56368S3n2.A05;
                        boolean z2 = true;
                        if ((f68 != null ? f68.floatValue() : 0.0f) - (AbstractC36435HSq.A04(c56368S3n2) / 2.0f) < 0.0f) {
                            f66 = c56368S3n2.A00;
                        } else {
                            Float f69 = c56368S3n2.A05;
                            float fFloatValue = (f69 != null ? f69.floatValue() : 0.0f) + AbstractC36435HSq.A04(c56368S3n2);
                            WeakReference weakReference2 = c56368S3n2.A09;
                            if (fFloatValue >= AbstractC36435HSq.A04(weakReference2 == null ? null : AbstractC36435HSq.A0h(weakReference2))) {
                                f66 = (-c56368S3n2.getWidth()) - c56368S3n2.A00;
                            } else {
                                z2 = false;
                            }
                        }
                        WeakReference weakReference3 = c56368S3n2.A09;
                        float fA052 = AbstractC36435HSq.A05(weakReference3 == null ? null : AbstractC36435HSq.A0h(weakReference3)) / 12.0f;
                        Float f70 = c56368S3n2.A06;
                        if ((f70 != null ? f70.floatValue() : 0.0f) - (AbstractC36435HSq.A05(c56368S3n2) / 2.0f) <= fA052) {
                            f67 = c56368S3n2.A00;
                        } else if (z2) {
                            Float f71 = c56368S3n2.A06;
                            float fFloatValue2 = (f71 != null ? f71.floatValue() : 0.0f) + AbstractC36435HSq.A05(c56368S3n2);
                            WeakReference weakReference4 = c56368S3n2.A09;
                            if (fFloatValue2 >= AbstractC36435HSq.A05(weakReference4 == null ? null : AbstractC36435HSq.A0h(weakReference4)) - fA052) {
                            }
                        } else {
                            f67 = (-c56368S3n2.getHeight()) - c56368S3n2.A00;
                        }
                        C58534TMe c58534TMe2 = SR2.A02;
                        SR2 sr23 = c56368S3n2.A04;
                        sr23.A00 = f66;
                        sr23.A01 = f67;
                        WeakReference weakReference5 = c56368S3n2.A09;
                        View viewA0h = weakReference5 == null ? null : AbstractC36435HSq.A0h(weakReference5);
                        float fA043 = AbstractC36435HSq.A04(c56368S3n2);
                        float fA053 = AbstractC36435HSq.A05(c56368S3n2);
                        float f72 = sr23.A00;
                        if (f72 + f64 < 0.0f) {
                            fA04 = -f64;
                        } else {
                            if (viewA0h != null && f64 + fA043 + f72 > AbstractC36435HSq.A04(viewA0h)) {
                                fA04 = (AbstractC36435HSq.A04(viewA0h) - f64) - fA043;
                            }
                            f = sr23.A01;
                            if (f + f65 >= 0.0f) {
                                fA05 = -f65;
                            } else {
                                if (viewA0h != null && f65 + fA053 + f > AbstractC36435HSq.A05(viewA0h)) {
                                    fA05 = (AbstractC36435HSq.A05(viewA0h) - f65) - fA053;
                                }
                                int iSave4 = canvas.save();
                                canvas.translate(f64 + sr23.A00, f65 + sr23.A01);
                                c56368S3n2.draw(canvas);
                                canvas.restoreToCount(iSave4);
                            }
                            sr23.A01 = fA05;
                            int iSave42 = canvas.save();
                            canvas.translate(f64 + sr23.A00, f65 + sr23.A01);
                            c56368S3n2.draw(canvas);
                            canvas.restoreToCount(iSave42);
                        }
                        sr23.A00 = fA04;
                        f = sr23.A01;
                        if (f + f65 >= 0.0f) {
                        }
                        sr23.A01 = fA05;
                        int iSave422 = canvas.save();
                        canvas.translate(f64 + sr23.A00, f65 + sr23.A01);
                        c56368S3n2.draw(canvas);
                        canvas.restoreToCount(iSave422);
                    }
                }
            }
            i49++;
        }
    }

    @Override // p000X.AbstractC56362S3g, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-763030538);
        float[] fArr = this.A0G;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        super.onSizeChanged(i, i2, i3, i4);
        TH2 th2 = super.A0F;
        th2.A00(th2.A06, this, true);
        C0DX.A0C(-760238218, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = C0DX.A05(661990726);
        super.onTouchEvent(motionEvent);
        S3Q s3q = super.A0C;
        boolean zOnTouch = false;
        if (s3q == null || super.A09 == null) {
            i = 246598158;
        } else if (this.A0M) {
            zOnTouch = s3q.onTouch(this, motionEvent);
            i = 708539697;
        } else {
            i = 219799738;
        }
        C0DX.A0B(i, iA05);
        return zOnTouch;
    }
}
