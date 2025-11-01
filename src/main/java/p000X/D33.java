package p000X;

import android.content.res.Resources;

/* loaded from: classes6.dex */
public final class D33 {
    public int A00;
    public int A01;
    public static final C066307b A03 = new C066307b(12, 32);
    public static final C066307b A02 = new C066307b(720, 980);

    public D33(Resources resources) {
        int iA05 = AbstractC81593qX.A05(resources, resources.getDisplayMetrics().heightPixels);
        if (iA05 < 720) {
            iA05 = 720;
        } else if (iA05 > 980) {
            iA05 = 980;
        }
        C066307b c066307b = A02;
        C066307b c066307b2 = A03;
        float f = c066307b.A01 - c066307b.A00;
        int i = c066307b2.A01;
        int i2 = c066307b2.A00;
        int iA04 = AbstractC81593qX.A04(resources, i2 + ((int) ((iA05 - r3) / (f / (i - i2)))));
        this.A01 = iA04;
        this.A00 = iA04 * 2;
    }
}
