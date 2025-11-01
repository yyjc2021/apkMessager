package p000X;

import com.facebook.common.util.TriState;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1AD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1AD {
    public final TriState[] A00;
    public final TriState[] A01;
    public final TriState[] A02;

    public C1AD(int i) {
        TriState[] triStateArr = new TriState[i];
        for (int i2 = 0; i2 < i; i2++) {
            triStateArr[i2] = TriState.UNSET;
        }
        this.A02 = triStateArr;
        TriState[] triStateArr2 = new TriState[i];
        for (int i3 = 0; i3 < i; i3++) {
            triStateArr2[i3] = TriState.UNSET;
        }
        this.A01 = triStateArr2;
        TriState[] triStateArr3 = new TriState[i];
        for (int i4 = 0; i4 < i; i4++) {
            triStateArr3[i4] = TriState.UNSET;
        }
        this.A00 = triStateArr3;
    }

    public static void A00(C1AD c1ad, int i) {
        TriState[] triStateArr = c1ad.A00;
        TriState triState = c1ad.A02[i];
        TriState triState2 = c1ad.A01[i];
        if (TriState.UNSET.equals(triState2)) {
            triState2 = triState;
        }
        triStateArr[i] = triState2;
    }

    public synchronized TriState A01(int i) {
        return this.A00[i];
    }

    public synchronized void A02(int i) {
        this.A01[i] = TriState.UNSET;
        A00(this, i);
    }

    @NeverInline
    public synchronized void A03(int i) {
        this.A02[i] = TriState.UNSET;
        A00(this, i);
    }
}
