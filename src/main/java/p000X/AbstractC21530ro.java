package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0ro */
/* loaded from: classes.dex */
public abstract class AbstractC21530ro implements Iterable, C0SI {
    public long A00;
    public long A01;
    public long A02;

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        long j = this.A00;
        long j2 = this.A01;
        long j3 = this.A02;
        C21520rn c21520rn = new C21520rn();
        c21520rn.A02 = j3;
        c21520rn.A00 = j2;
        boolean z = true;
        if (j3 <= 0 ? j < j2 : j > j2) {
            z = false;
        }
        c21520rn.A03 = z;
        if (!z) {
            j = j2;
        }
        c21520rn.A01 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21520rn;
    }
}
