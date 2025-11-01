package p000X;

import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QhN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53853QhN {
    public static final C53853QhN A01;
    public static volatile C53853QhN A02;
    public Map A00 = AnonymousClass001.A0w();

    static {
        C53853QhN c53853QhN = new C53853QhN();
        c53853QhN.A00 = Collections.emptyMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53853QhN;
    }

    public C53853QhN() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x0025, TRY_ENTER, TryCatch #1 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0012, B:14:0x0021, B:13:0x001f, B:15:0x0023), top: B:24:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C53853QhN A00() {
        C53853QhN c53853QhN;
        C53853QhN c53853QhN2 = A02;
        if (c53853QhN2 != null) {
            return c53853QhN2;
        }
        synchronized (C53853QhN.class) {
            c53853QhN = A02;
            if (c53853QhN == null) {
                Class cls = QCH.A00;
                if (cls != null) {
                    try {
                        c53853QhN = (C53853QhN) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                    if (c53853QhN == null) {
                        c53853QhN = A01;
                    }
                    A02 = c53853QhN;
                }
            }
        }
        return c53853QhN;
    }
}
