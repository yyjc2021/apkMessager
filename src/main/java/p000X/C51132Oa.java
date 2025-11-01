package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51132Oa {
    public static final C51132Oa A00 = new C51132Oa();

    /* JADX WARN: Multi-variable type inference failed */
    public static final int A00(C51132Oa c51132Oa, ImmutableList immutableList, int i, int i2, long j) {
        if (i >= i2) {
            return i2;
        }
        int i3 = (i2 + i) / 2;
        if (((ThreadSummary) immutableList.get(i3)).A0N == j) {
            return i3;
        }
        if (((ThreadSummary) immutableList.get(i3)).A0N < j) {
            i2 = i3 - 1;
        } else {
            i = i3 + 1;
        }
        return A00(c51132Oa, immutableList, i, i2, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final long A01(ImmutableList immutableList, int i) {
        if (immutableList.size() <= i) {
            if (immutableList.isEmpty()) {
                return 0L;
            }
            i = immutableList.size();
        }
        E e = immutableList.get(i - 1);
        C24750yX.A0C(e);
        return ((ThreadSummary) e).A0N;
    }
}
