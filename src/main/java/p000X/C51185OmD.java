package p000X;

import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.OmD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51185OmD {
    public static final C51185OmD A01;
    public static volatile C51185OmD A02;
    public Map A00 = AnonymousClass001.A0w();

    static {
        C51185OmD c51185OmD = new C51185OmD();
        c51185OmD.A00 = Collections.emptyMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c51185OmD;
    }

    public C51185OmD() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x0025, TRY_ENTER, TryCatch #1 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x0012, B:14:0x0021, B:13:0x001f, B:15:0x0023), top: B:24:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C51185OmD A00() {
        C51185OmD c51185OmD;
        C51185OmD c51185OmD2 = A02;
        if (c51185OmD2 != null) {
            return c51185OmD2;
        }
        synchronized (C51185OmD.class) {
            c51185OmD = A02;
            if (c51185OmD == null) {
                Class cls = QCL.A00;
                if (cls != null) {
                    try {
                        c51185OmD = (C51185OmD) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                    if (c51185OmD == null) {
                        c51185OmD = A01;
                    }
                    A02 = c51185OmD;
                }
            }
        }
        return c51185OmD;
    }
}
