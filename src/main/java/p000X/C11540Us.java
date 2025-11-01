package p000X;

import java.util.Comparator;

/* renamed from: X.0Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11540Us implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int i = ((C0UV) obj).A00.versionNumber;
        int i2 = ((C0UV) obj2).A00.versionNumber;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }
}
