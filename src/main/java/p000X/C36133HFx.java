package p000X;

import java.util.Comparator;

/* renamed from: X.HFx */
/* loaded from: classes7.dex */
public final class C36133HFx implements Comparator {
    public static final C36133HFx A00 = new C36133HFx();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int iCompare = GHR.A01.compare(obj, obj2);
        return iCompare == 0 ? GHR.A03.compare(obj, obj2) : iCompare;
    }
}
