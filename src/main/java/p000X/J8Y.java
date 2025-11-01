package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class J8Y {
    public C37911I0e A00;
    public C62O A01;
    public boolean A02;
    public int A03;

    public final int A00(View view) {
        C37911I0e c37911I0e;
        int i;
        int i2 = this.A03;
        if (i2 != 0 || (c37911I0e = this.A00) == null) {
            return i2;
        }
        switch (c37911I0e.A03.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
                i = 255;
                this.A03 = i;
                return i;
            case 5:
                i = 0;
                if (view != null) {
                    JTH jth = c37911I0e.A01;
                    if (jth == null) {
                        jth = new JTH(c37911I0e.A07);
                        c37911I0e.A01 = jth;
                    }
                    if (((HTD) C273418w.A0D(jth.A03)) != null) {
                        double dMax = (float) Math.max(AbstractC36435HSq.A04(view) / r3.A04(), AbstractC36435HSq.A05(view) / r3.A03());
                        if (dMax >= 0.2d) {
                            i = 13;
                            if (dMax <= 0.4d) {
                                i = 26;
                            }
                        }
                    }
                }
                this.A03 = i;
                return i;
            case 4:
                i = 38;
                this.A03 = i;
                return i;
            default:
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unsupported Overlay Type: ");
                sbA0k.append(c37911I0e);
                throw AnonymousClass001.A0M(".overlayType", sbA0k);
        }
    }

    public final C62O A01() {
        C37911I0e c37911I0e;
        C62O c62o = this.A01;
        if (c62o != null || (c37911I0e = this.A00) == null) {
            return c62o;
        }
        C62O c62oA0R = c37911I0e.A0R();
        this.A01 = c62oA0R;
        return c62oA0R;
    }
}
