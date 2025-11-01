package p000X;

import java.util.Comparator;

/* renamed from: X.2NF */
/* loaded from: classes2.dex */
public final class C2NF implements Comparator {
    public static final C2NF A00 = new C2NF();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C74073aW c74073aW = (C74073aW) obj;
        C74073aW c74073aW2 = (C74073aW) obj2;
        if (!c74073aW.hasNext() && !c74073aW2.hasNext()) {
            return 0;
        }
        if (!c74073aW.hasNext()) {
            return 1;
        }
        if (!c74073aW2.hasNext()) {
            return -1;
        }
        Comparator comparator = C2ND.A00;
        Object objA00 = c74073aW.A00();
        if (objA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object objA002 = c74073aW2.A00();
        if (objA002 != null) {
            return comparator.compare(objA00, objA002);
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
