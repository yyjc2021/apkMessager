package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45181ye {
    public int A00;
    public C70463Lc A01;
    public AbstractC874845h A02;
    public final List A03 = new ArrayList();

    public static C45181ye A00(C45181ye c45181ye, C45181ye c45181ye2) {
        C45181ye c45181ye3 = new C45181ye();
        c45181ye3.A00 = 0;
        c45181ye3.A02 = null;
        c45181ye3.A01 = null;
        int i = c45181ye != null ? c45181ye.A00 : 0;
        int i2 = c45181ye2 != null ? c45181ye2.A00 : 0;
        List list = c45181ye3.A03;
        C70463Lc c70463LcA01 = c45181ye != null ? c45181ye.A01 : null;
        C70463Lc c70463Lc = c45181ye2 != null ? c45181ye2.A01 : null;
        if (c45181ye != null) {
            Iterator it = c45181ye.A03.iterator();
            while (it.hasNext()) {
                list.add(it.next());
            }
        }
        if (c45181ye2 != null) {
            for (C2Q9 c2q9 : c45181ye2.A03) {
                int i3 = c2q9.A02;
                int i4 = -1;
                if (i3 >= 0) {
                    i4 = i3 + i;
                }
                list.add(new C2Q9(c2q9.A04, c2q9.A07, c2q9.A06, c2q9.A05, c2q9.A03, c2q9.A01 + i, i4, c2q9.A00));
            }
        }
        c45181ye3.A00 = i + i2;
        if (c70463LcA01 != null) {
            if (c70463Lc != null) {
                c70463LcA01 = c70463LcA01.A01(c70463Lc);
            }
            c70463Lc = c70463LcA01;
        }
        c45181ye3.A01 = c70463Lc;
        return c45181ye3;
    }

    public void A01(C2Q9 c2q9) {
        int i;
        this.A03.add(c2q9);
        int i2 = c2q9.A03;
        if (i2 != -3) {
            i = -1;
            if (i2 == -1) {
                i = c2q9.A00;
            } else if (i2 == 1) {
                i = 1;
            } else if (i2 != 3) {
                i = 0;
            }
        } else {
            i = -c2q9.A00;
        }
        this.A00 += i;
        C70463Lc c70463Lc = this.A01;
        if (c70463Lc != null) {
            this.A01 = c70463Lc.A01(C70463Lc.A00(c2q9, i));
        }
    }
}
