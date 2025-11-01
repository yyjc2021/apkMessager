package p000X;

/* renamed from: X.Mjt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47530Mjt {
    public static final OSM A00;

    static {
        OSM c49898O2z;
        synchronized (MNX.class) {
            c49898O2z = MNX.A00;
            if (c49898O2z == null) {
                c49898O2z = new C49898O2z();
                if (MNX.A00 != null) {
                    throw AnonymousClass001.A0P("init() already called");
                }
                MNX.A00 = c49898O2z;
            }
        }
        A00 = c49898O2z;
    }
}
