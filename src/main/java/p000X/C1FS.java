package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1FS */
/* loaded from: classes2.dex */
public abstract class C1FS {
    public static boolean A00;
    public static final C18t A01 = new C18t(C0RG.A00, new C62652sZ(1));
    public static final AtomicBoolean A02 = new AtomicBoolean();

    public static C1RR A00() {
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        try {
            C1CL.A02(fbUserSessionA02);
        } catch (NullPointerException unused) {
        }
        return (C1RR) C1C7.A01(null, null, fbUserSessionA02, 16502);
    }
}
