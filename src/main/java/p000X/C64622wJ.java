package p000X;

import android.util.Pair;
import java.util.Comparator;

/* renamed from: X.2wJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64622wJ implements Comparator {

    /* renamed from: $t */
    public final int f277$t;

    public C64622wJ(int i) {
        this.f277$t = i;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.f277$t) {
            case 0:
                C0Io c0Io = (C0Io) ((Pair) obj).second;
                double d = c0Io.userTimeS + c0Io.systemTimeS;
                C0Io c0Io2 = (C0Io) ((Pair) obj2).second;
                return Double.compare(d, c0Io2.userTimeS + c0Io2.systemTimeS);
            case 1:
                return C06B.A00(Double.valueOf(((C116165dE) obj).A01), Double.valueOf(((C116165dE) obj2).A01));
            default:
                return 0;
        }
    }
}
