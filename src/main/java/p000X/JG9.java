package p000X;

/* loaded from: classes8.dex */
public abstract class JG9 {
    public static final void A00() {
        C09U c09uA00 = C09T.A00(new String[0]);
        if (c09uA00.hasNext()) {
            Object next = c09uA00.next();
            next.getClass();
            throw C18O.A0T("No implementation bound to key: %s", new Object[]{next});
        }
    }
}
