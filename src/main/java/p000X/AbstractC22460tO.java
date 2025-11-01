package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0tO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC22460tO implements Iterable, C0SI {
    public char A00;
    public char A01;
    public int A02;

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        char c = this.A00;
        char c2 = this.A01;
        int i = this.A02;
        C22450tN c22450tN = new C22450tN();
        c22450tN.A02 = i;
        c22450tN.A00 = c2;
        boolean z = true;
        int iA00 = C24750yX.A00(c, c2);
        if (i <= 0 ? iA00 < 0 : iA00 > 0) {
            z = false;
        }
        c22450tN.A03 = z;
        if (!z) {
            c = c2;
        }
        c22450tN.A01 = c;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22450tN;
    }
}
