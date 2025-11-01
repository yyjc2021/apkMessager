package p000X;

import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Comparator;

/* renamed from: X.2sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62812sp implements Comparator {

    /* renamed from: $t */
    public final int f201$t;

    public C62812sp(int i) {
        this.f201$t = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        if (r2 == r0) goto L4;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0005 A[ORIG_RETURN, RETURN] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        switch (this.f201$t) {
            case 0:
                C3II c3ii = (C3II) obj;
                C3II c3ii2 = (C3II) obj2;
                RecyclerView recyclerView = c3ii.A03;
                if (AnonymousClass001.A1T(recyclerView) != AnonymousClass001.A1T(c3ii2.A03)) {
                    return recyclerView == null ? 1 : -1;
                }
                boolean z = c3ii.A04;
                if (z != c3ii2.A04) {
                    return z ? -1 : 1;
                }
                int i4 = c3ii2.A02 - c3ii.A02;
                if (i4 != 0) {
                    return i4;
                }
                int i5 = c3ii.A00 - c3ii2.A00;
                if (i5 != 0) {
                    return i5;
                }
                return 0;
            case 1:
                return ((C4LJ) obj).AnA().compareTo(((C4LJ) obj2).AnA());
            case 2:
                return ((String) ((Pair) obj).first).compareToIgnoreCase((String) ((Pair) obj2).first);
            case 3:
                C2I0 c2i0 = (C2I0) obj;
                C2I0 c2i02 = (C2I0) obj2;
                i = c2i0.A04.top;
                i2 = c2i02.A04.top;
                i3 = 1;
                if (i == i2) {
                    i = c2i0.A02;
                    i2 = c2i02.A02;
                    break;
                }
                if (i <= i2) {
                    return i3;
                }
                return -1;
            case 4:
                C2I0 c2i03 = (C2I0) obj;
                C2I0 c2i04 = (C2I0) obj2;
                i = c2i03.A04.bottom;
                i2 = c2i04.A04.bottom;
                i3 = 1;
                if (i == i2) {
                    int i6 = c2i03.A02;
                    int i7 = c2i04.A02;
                    if (i6 != i7) {
                        return i6 < i7 ? 1 : -1;
                    }
                    return 0;
                }
                if (i <= i2) {
                }
                break;
            case 5:
            case 6:
                return C06B.A00(((InterfaceC76593fb) obj).getValue(), ((InterfaceC76593fb) obj2).getValue());
        }
    }
}
