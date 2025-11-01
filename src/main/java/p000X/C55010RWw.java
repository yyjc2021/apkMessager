package p000X;

import java.util.Comparator;

/* renamed from: X.RWw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55010RWw implements Comparator {
    public int A00 = -1;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int i = ((C52462Pnm) obj).A00;
        int i2 = this.A00;
        int iA0D = AbstractC36435HSq.A0D(i, i2);
        int iA0D2 = AbstractC36435HSq.A0D(((C52462Pnm) obj2).A00, i2);
        if (iA0D == iA0D2) {
            return 0;
        }
        return iA0D < iA0D2 ? -1 : 1;
    }
}
