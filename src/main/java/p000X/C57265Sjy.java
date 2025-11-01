package p000X;

import android.text.Layout;
import android.text.Spanned;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Sjy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57265Sjy {
    public int A00;
    public int A01;
    public Layout A02;
    public Spanned A03;
    public NMM A04;
    public List A05;

    public void A00(Pair pair, AbstractC58562TSq abstractC58562TSq) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iA07 = AbstractC50864Ofz.A07(pair);
        int iA06 = AbstractC50864Ofz.A06(pair);
        boolean z = false;
        for (C58376TCc c58376TCc : this.A05) {
            if (!z) {
                int i = c58376TCc.A01;
                if (iA06 <= i) {
                    arrayListA0t.add(new C58376TCc(Collections.singletonList(abstractC58562TSq), iA07, iA06));
                } else {
                    int iMax = Math.max(iA07, i);
                    int i2 = c58376TCc.A00;
                    int iMin = Math.min(iA06, i2);
                    if (iMax < iMin) {
                        if (iA07 != i) {
                            arrayListA0t.add(iMax == iA07 ? new C58376TCc(AnonymousClass001.A0v(c58376TCc.A02), i, iMax) : new C58376TCc(Collections.singletonList(abstractC58562TSq), iA07, iMax));
                        }
                        List list = c58376TCc.A02;
                        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
                        arrayListA0v.add(abstractC58562TSq);
                        arrayListA0t.add(new C58376TCc(arrayListA0v, iMax, iMin));
                        if (iA06 == i2) {
                            z = true;
                        } else if (iMin == iA06) {
                            c58376TCc = new C58376TCc(AnonymousClass001.A0v(list), iMin, i2);
                        } else {
                            iA07 = iMin;
                        }
                    }
                }
                arrayListA0t.add(c58376TCc);
                z = true;
            }
            arrayListA0t.add(c58376TCc);
        }
        if (!z) {
            arrayListA0t.add(new C58376TCc(Collections.singletonList(abstractC58562TSq), iA07, iA06));
        }
        this.A05 = arrayListA0t;
    }
}
