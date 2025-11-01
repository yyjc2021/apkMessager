package p000X;

import java.util.Comparator;

/* renamed from: X.Kah, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43199Kah implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        J7U j7u = (J7U) obj;
        J7U j7u2 = (J7U) obj2;
        long j = j7u.A02;
        long j2 = j7u2.A02;
        return j != j2 ? j < j2 ? -1 : 1 : j7u.A00 - j7u2.A00;
    }
}
