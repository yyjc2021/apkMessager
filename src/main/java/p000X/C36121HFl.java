package p000X;

import java.util.Comparator;
import java.util.Map;

/* renamed from: X.HFl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36121HFl implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return (((C34102G5i) ((Map.Entry) obj).getValue()).A07 > ((C34102G5i) ((Map.Entry) obj2).getValue()).A07 ? 1 : (((C34102G5i) ((Map.Entry) obj).getValue()).A07 == ((C34102G5i) ((Map.Entry) obj2).getValue()).A07 ? 0 : -1));
    }
}
