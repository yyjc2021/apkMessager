package p000X;

import android.content.Context;
import android.util.DisplayMetrics;

/* renamed from: X.NFq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48665NFq {
    public Integer A00 = C0RG.A0Y;
    public Integer A01 = C0RG.A00;

    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            default:
                return 4;
        }
    }

    public final Object A01(Object obj, C47922MqX... c47922MqXArr) {
        C47922MqX c47922MqX = null;
        int i = 0;
        do {
            C47922MqX c47922MqX2 = c47922MqXArr[i];
            if (A00(c47922MqX2.A00) >= A00(this.A00) && this.A01.intValue() == 0 && (c47922MqX == null || A00(c47922MqX2.A00) < A00(c47922MqX.A00))) {
                c47922MqX = c47922MqX2;
            }
            i++;
        } while (i < 2);
        return c47922MqX != null ? c47922MqX.A01 : obj;
    }

    public void A02(Context context) {
        DisplayMetrics displayMetricsA08 = C18O.A08(context);
        int i = displayMetricsA08.densityDpi;
        float f = displayMetricsA08.widthPixels;
        float f2 = displayMetricsA08.density;
        float f3 = f / f2;
        float f4 = displayMetricsA08.heightPixels / f2;
        this.A00 = i == 120 ? C0RG.A00 : i == 160 ? C0RG.A01 : i == 240 ? C0RG.A0C : i == 320 ? C0RG.A0N : C0RG.A0Y;
        float fMin = Math.min(f3, f4);
        Integer num = C0RG.A0C;
        if (fMin < 720.0f) {
            num = C0RG.A01;
            if (fMin < 600.0f) {
                num = C0RG.A00;
            }
        }
        this.A01 = num;
    }
}
