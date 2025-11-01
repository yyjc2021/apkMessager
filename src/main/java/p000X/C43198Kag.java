package p000X;

import java.util.Comparator;

/* renamed from: X.Kag, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43198Kag implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        J5T j5t = (J5T) obj;
        J5T j5t2 = (J5T) obj2;
        boolean zA0Q = C24750yX.A0Q(0, j5t, j5t2);
        long j = j5t.A01;
        long j2 = j5t2.A01;
        if (j < j2) {
            return -1;
        }
        if (j == j2) {
            return 0;
        }
        return zA0Q ? 1 : 0;
    }
}
