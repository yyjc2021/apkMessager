package p000X;

import java.util.Comparator;

/* renamed from: X.RWy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55012RWy implements Comparator {
    public static int A00(RWX rwx, RWX rwx2) {
        int iIntValue = rwx.A05.intValue() - rwx2.A05.intValue();
        return iIntValue == 0 ? rwx.A00 - rwx2.A00 : iIntValue;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return A00((RWX) obj, (RWX) obj2);
    }
}
