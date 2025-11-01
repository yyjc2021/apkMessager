package p000X;

import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.1eL */
/* loaded from: classes2.dex */
public final class C34611eL {
    public final boolean A00(FbUserSession fbUserSession) {
        PackageManager packageManager;
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        return ((Boolean) AbstractC272018e.A05(98344)).booleanValue() && !((packageManager = FbInjector.A00().getPackageManager()) != null && C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 2342168803221658377L) && C0Nt.A04(packageManager, "com.facebook.pages.app")) && C18N.A1X(interfaceC90164IoA08, 36325794007767815L);
    }
}
