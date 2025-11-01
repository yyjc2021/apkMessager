package p000X;

import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QhO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53854QhO {
    public static final C53854QhO A01;
    public static volatile C53854QhO A02;
    public Map A00 = AnonymousClass001.A0w();

    static {
        C53854QhO c53854QhO = new C53854QhO();
        c53854QhO.A00 = Collections.emptyMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53854QhO;
    }

    public C53854QhO() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x0025, TRY_ENTER, TryCatch #1 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0012, B:14:0x0021, B:13:0x001f, B:15:0x0023), top: B:24:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C53854QhO A00() {
        C53854QhO c53854QhO;
        C53854QhO c53854QhO2 = A02;
        if (c53854QhO2 != null) {
            return c53854QhO2;
        }
        synchronized (C53854QhO.class) {
            c53854QhO = A02;
            if (c53854QhO == null) {
                Class cls = QCJ.A00;
                if (cls != null) {
                    try {
                        c53854QhO = (C53854QhO) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                    if (c53854QhO == null) {
                        c53854QhO = A01;
                    }
                    A02 = c53854QhO;
                }
            }
        }
        return c53854QhO;
    }
}
