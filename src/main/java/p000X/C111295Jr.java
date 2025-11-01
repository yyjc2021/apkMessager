package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* renamed from: X.5Jr */
/* loaded from: classes4.dex */
public final class C111295Jr {
    public static final Comparator A06 = new C187398ri(0);
    public static final Comparator A07 = new C187398ri(1);
    public int A01;
    public int A02;
    public int A03;
    public final C111305Js[] A05 = new C111305Js[5];
    public final ArrayList A04 = new ArrayList();
    public int A00 = -1;

    @NeverInline
    public C111295Jr() {
    }

    public float A00() {
        if (this.A00 != 0) {
            Collections.sort(this.A04, A07);
            this.A00 = 0;
        }
        float f = 0.5f * this.A02;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.A04;
            if (i >= arrayList.size()) {
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                return ((C111305Js) arrayList.get(arrayList.size() - 1)).A00;
            }
            C111305Js c111305Js = (C111305Js) arrayList.get(i);
            i2 += c111305Js.A02;
            if (i2 >= f) {
                return c111305Js.A00;
            }
            i++;
        }
    }

    public void A01(int i, float f) {
        C111305Js c111305Js;
        int i2;
        C111305Js c111305Js2;
        int i3;
        if (this.A00 != 1) {
            Collections.sort(this.A04, A06);
            this.A00 = 1;
        }
        int i4 = this.A03;
        if (i4 > 0) {
            C111305Js[] c111305JsArr = this.A05;
            i4--;
            this.A03 = i4;
            c111305Js = c111305JsArr[i4];
        } else {
            c111305Js = new C111305Js();
        }
        int i5 = this.A01;
        this.A01 = i5 + 1;
        c111305Js.A01 = i5;
        c111305Js.A02 = i;
        c111305Js.A00 = f;
        ArrayList arrayList = this.A04;
        arrayList.add(c111305Js);
        int i6 = this.A02 + i;
        while (true) {
            this.A02 = i6;
            while (i6 > 2000) {
                i2 = i6 - 2000;
                c111305Js2 = (C111305Js) arrayList.get(0);
                i3 = c111305Js2.A02;
                if (i3 <= i2) {
                    i6 -= i3;
                    this.A02 = i6;
                    arrayList.remove(0);
                    int i7 = i4;
                    if (i4 < 5) {
                        C111305Js[] c111305JsArr2 = this.A05;
                        i4++;
                        this.A03 = i4;
                        c111305JsArr2[i7] = c111305Js2;
                    }
                }
            }
            return;
            c111305Js2.A02 = i3 - i2;
            i6 -= i2;
        }
    }
}
