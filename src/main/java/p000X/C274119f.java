package p000X;

import java.util.Comparator;

/* renamed from: X.19f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C274119f implements Comparator {
    public static C274119f A00 = new C274119f();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C1C8 c1c8 = (C1C8) obj;
        C1C8 c1c82 = (C1C8) obj2;
        long jBBs = c1c8.BBs() - c1c82.BBs();
        return jBBs != 0 ? jBBs < 0 ? -1 : 1 : C19g.A00(c1c8, c1c82);
    }
}
