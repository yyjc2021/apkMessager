package p000X;

import java.util.Comparator;
import java.util.Map;

/* renamed from: X.OGb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50193OGb implements Comparator {
    public static final /* synthetic */ C50193OGb A00 = new C50193OGb();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
    }
}
