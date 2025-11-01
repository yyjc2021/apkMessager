package p000X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TSM {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Paint.FontMetricsInt A06;
    public Rect A07;
    public Layout A08;
    public TextPaint A09;
    public TextUtils.TruncateAt A0A;
    public TFH A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public TXl[] A0G;
    public TF3 A0H;

    public static final float A00(TSM tsm, int i, boolean z) {
        return A02(tsm).A01(i, true, z) + (tsm.A08.getLineForOffset(i) == tsm.A04 + (-1) ? tsm.A00 + tsm.A01 : 0.0f);
    }

    public static final float A01(TSM tsm, int i, boolean z) {
        return A02(tsm).A01(i, false, z) + (tsm.A08.getLineForOffset(i) == tsm.A04 + (-1) ? tsm.A00 + tsm.A01 : 0.0f);
    }

    public static final TF3 A02(TSM tsm) {
        TF3 tf3 = tsm.A0H;
        if (tf3 != null) {
            return tf3;
        }
        Layout layout = tsm.A08;
        TF3 tf32 = new TF3();
        tf32.A00 = layout;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iA0H = 0;
        do {
            int iA04 = AbstractC18130li.A04(tf32.A00.getText(), '\n', iA0H);
            iA0H = iA04 < 0 ? AbstractC56225RyY.A0H(tf32.A00) : iA04 + 1;
            AnonymousClass001.A1J(arrayListA0t, iA0H);
        } while (iA0H < AbstractC56225RyY.A0H(tf32.A00));
        tf32.A02 = arrayListA0t;
        int size = arrayListA0t.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        for (int i = 0; i < size; i++) {
            arrayListA0u.add(null);
        }
        tf32.A01 = arrayListA0u;
        tf32.A04 = new boolean[arrayListA0t.size()];
        tf32.A02.size();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tsm.A0H = tf32;
        return tf32;
    }

    public final float A03(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.A05 + ((i != this.A04 + (-1) || (fontMetricsInt = this.A06) == null) ? this.A08.getLineBaseline(i) : A05(i) - fontMetricsInt.ascent);
    }

    public final float A04(int i) {
        float lineBottom;
        int i2;
        Paint.FontMetricsInt fontMetricsInt;
        int i3 = this.A04 - 1;
        if (i != i3 || (fontMetricsInt = this.A06) == null) {
            lineBottom = this.A05 + this.A08.getLineBottom(i);
            i2 = i == i3 ? this.A02 : 0;
        } else {
            lineBottom = this.A08.getLineBottom(i - 1);
            i2 = fontMetricsInt.bottom;
        }
        return lineBottom + i2;
    }

    public final float A05(int i) {
        return this.A08.getLineTop(i) + (i == 0 ? 0 : this.A05);
    }
}
