package p000X;

import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.Editable;
import android.text.Layout;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JyX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42152JyX implements TextWatcher {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public EditText A04;
    public C42160Jyf A05;

    public static final ArrayList A00(PointF[] pointFArr, float f, boolean z) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Collections.addAll(arrayListA0t, Arrays.copyOf(pointFArr, pointFArr.length));
        int i = 0;
        while (i < (arrayListA0t.size() / 2) - 1) {
            int i2 = i * 2;
            PointF pointF = (PointF) arrayListA0t.get(i2);
            PointF pointF2 = (PointF) arrayListA0t.get(i2 + 1);
            PointF pointF3 = (PointF) arrayListA0t.get(i2 + 2);
            PointF pointF4 = (PointF) arrayListA0t.get(i2 + 3);
            if (((float) Math.abs(pointF2.x - pointF3.x)) < f) {
                arrayListA0t.remove(pointF2);
                arrayListA0t.remove(pointF3);
                double d = pointF.x;
                double d2 = pointF4.x;
                float fMax = (float) (z ? Math.max(d, d2) : Math.min(d, d2));
                pointF4.x = fMax;
                pointF.x = fMax;
                i--;
            }
            i++;
        }
        return arrayListA0t;
    }

    public final void A01(Editable editable) {
        Layout layout;
        Object obj = this.A05;
        if (obj != null) {
            editable.removeSpan(obj);
        }
        EditText editText = this.A04;
        if (editText == null || (layout = editText.getLayout()) == null) {
            return;
        }
        int i = this.A03;
        float f = this.A01;
        float f2 = this.A02;
        float f3 = this.A00;
        C42160Jyf c42160Jyf = new C42160Jyf();
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        c42160Jyf.A00 = paintA0V;
        paintA0V.setColor(i);
        paintA0V.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA0V.setPathEffect(new CornerPathEffect(f3));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int lineCount = layout.getLineCount();
        for (int i2 = 0; i2 < lineCount; i2++) {
            RectF rectFA0b = AbstractC36435HSq.A0b(layout.getLineLeft(i2), layout.getLineTop(i2), layout.getLineRight(i2), layout.getLineBottom(i2));
            if (rectFA0b.width() > 1.0f) {
                arrayListA0t2.add(rectFA0b);
            } else if (!arrayListA0t2.isEmpty()) {
                arrayListA0t.add(arrayListA0t2);
                arrayListA0t2 = AnonymousClass001.A0t();
            }
        }
        if (!arrayListA0t2.isEmpty()) {
            arrayListA0t.add(arrayListA0t2);
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        int size = arrayListA0t.size();
        for (int i3 = 0; i3 < size; i3++) {
            List list = (List) arrayListA0t.get(i3);
            Path pathA0W = AbstractC36435HSq.A0W();
            arrayListA0t3.add(pathA0W);
            int size2 = list.size();
            int i4 = size2 * 2;
            PointF[] pointFArr = new PointF[i4];
            PointF[] pointFArr2 = new PointF[i4];
            int i5 = size2 - 1;
            if (i5 >= 0) {
                int i6 = 0;
                while (true) {
                    RectF rectF = (RectF) list.get(i6);
                    int i7 = i6 * 2;
                    int i8 = i7 + 1;
                    AbstractC36439HSu.A1Z(pointFArr2, rectF.right + f, rectF.top - f2, i7);
                    AbstractC36439HSu.A1Z(pointFArr2, rectF.right + f, rectF.bottom + f2, i8);
                    AbstractC36439HSu.A1Z(pointFArr, rectF.left - f, rectF.top - f2, i7);
                    AbstractC36439HSu.A1Z(pointFArr, rectF.left - f, rectF.bottom + f2, i8);
                    if (i6 == i5) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            int length = pointFArr2.length;
            for (int i9 = 1; i9 < length; i9++) {
                PointF pointF = pointFArr2[i9];
                PointF pointF2 = pointFArr2[i9 - 1];
                C24750yX.A0F(pointF);
                float f4 = pointF.x;
                C24750yX.A0F(pointF2);
                float f5 = pointF2.x;
                if (f4 > f5) {
                    pointF2.y = pointF.y;
                } else if (pointF.x < f5) {
                    pointF.y = pointF2.y;
                }
            }
            int length2 = pointFArr.length;
            for (int i10 = 1; i10 < length2; i10++) {
                PointF pointF3 = pointFArr[i10];
                PointF pointF4 = pointFArr[i10 - 1];
                C24750yX.A0F(pointF3);
                float f6 = pointF3.x;
                C24750yX.A0F(pointF4);
                float f7 = pointF4.x;
                if (f6 > f7) {
                    pointF3.y = pointF4.y;
                } else if (pointF3.x < f7) {
                    pointF4.y = pointF3.y;
                }
            }
            ArrayList arrayListA00 = A00(pointFArr2, f3, true);
            ArrayList arrayListA002 = A00(pointFArr, f3, false);
            pathA0W.moveTo(((PointF) arrayListA00.get(0)).x, ((PointF) arrayListA00.get(0)).y);
            int size3 = arrayListA00.size();
            for (int i11 = 1; i11 < size3; i11++) {
                AbstractC36441HSw.A0N(pathA0W, arrayListA00, i11);
            }
            int iA06 = ECF.A06(arrayListA002);
            if (iA06 >= 0) {
                while (true) {
                    int i12 = iA06 - 1;
                    AbstractC36441HSw.A0N(pathA0W, arrayListA002, iA06);
                    if (i12 >= 0) {
                        iA06 = i12;
                    }
                }
            }
            pathA0W.close();
        }
        c42160Jyf.A01 = arrayListA0t3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c42160Jyf;
        editable.setSpan(c42160Jyf, 0, editable.length(), 0);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C24750yX.A0G(editable, 0);
        EditText editText = this.A04;
        if (editText == null || editText.getLayout() != null) {
            A01(editable);
            return;
        }
        EditText editText2 = this.A04;
        C24750yX.A0F(editText2);
        editText2.post(new KU6(editable, this));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
