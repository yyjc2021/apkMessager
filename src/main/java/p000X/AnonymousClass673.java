package p000X;

import android.util.DisplayMetrics;
import android.view.View;

/* renamed from: X.673, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass673 extends C4O8 {
    public int A00;
    public int A01;
    public C7YY A02;
    public boolean A03;

    @Override // p000X.C4O7
    public void A01() {
        C7YY c7yy = this.A02;
        if (c7yy != null) {
            c7yy.A01.A04(null);
        }
    }

    @Override // p000X.C4O8, p000X.C4O7
    public void A03() {
        super.A03();
        C7YY c7yy = this.A02;
        if (c7yy != null) {
            c7yy.A02.A02 = null;
            c7yy.A00.A1J(new C190748yV(c7yy, 0));
        }
    }

    @Override // p000X.C4O8
    public float A06(DisplayMetrics displayMetrics) {
        float f = 25.0f / displayMetrics.densityDpi;
        return !this.A03 ? f * 0.1f : f;
    }

    @Override // p000X.C4O8
    public int A07() {
        return this.A01;
    }

    @Override // p000X.C4O8
    public int A08() {
        return this.A01;
    }

    @Override // p000X.C4O8
    public int A0A(int i, int i2, int i3, int i4, int i5) {
        return this.A01 == Integer.MIN_VALUE ? (i3 + ((i4 - i3) / 2)) - (i + ((i2 - i) / 2)) : super.A0A(i, i2, i3, i4, i5);
    }

    @Override // p000X.C4O8
    public int A0B(View view, int i) {
        AbstractC882949k abstractC882949k = ((C4O7) this).A02;
        return super.A0B(view, i) + ((abstractC882949k == null || !abstractC882949k.A1n()) ? 0 : this.A00);
    }

    @Override // p000X.C4O8
    public int A0C(View view, int i) {
        AbstractC882949k abstractC882949k = ((C4O7) this).A02;
        return super.A0C(view, i) + ((abstractC882949k == null || !abstractC882949k.A1o()) ? 0 : this.A00);
    }

    public void A0D(String str) {
        int i = 0;
        if (str != null) {
            i = 1;
            switch (str.hashCode()) {
                case -1364013995:
                    if (str.equals("center")) {
                        i = Integer.MIN_VALUE;
                        break;
                    } else {
                        return;
                    }
                case 100571:
                    if (!str.equals("end")) {
                        return;
                    }
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        this.A01 = -1;
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
        this.A01 = i;
    }
}
