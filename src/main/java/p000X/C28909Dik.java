package p000X;

import java.util.Comparator;

/* renamed from: X.Dik, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28909Dik implements Comparator {
    public static final C28909Dik A00 = new C28909Dik();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C03R c03r = (C03R) obj;
        C03R c03r2 = (C03R) obj2;
        if (AnonymousClass001.A07(c03r.first) == AnonymousClass001.A07(c03r2.first)) {
            ((Number) c03r.second).longValue();
            ((Number) c03r2.second).longValue();
        }
        return AnonymousClass001.A07(c03r.first) > AnonymousClass001.A07(c03r2.first) ? 1 : -1;
    }
}
