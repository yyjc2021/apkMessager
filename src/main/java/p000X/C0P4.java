package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rti.push.service.FbnsServiceDelegate;

/* renamed from: X.0P4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0P4 {
    public final C0G3 A00;
    public final C0P6 A01;
    public final Context A02;

    public boolean A02(FbUserSession fbUserSession) throws PackageManager.NameNotFoundException, SecurityException {
        C0G3 c0g3 = this.A00;
        Integer numA02 = c0g3.A02(fbUserSession);
        Integer num = numA02 != null ? numA02 : null;
        Boolean boolA0K = c0g3.A04(fbUserSession) ? AnonymousClass001.A0K() : null;
        C0Q1 c0q1 = new C0Q1();
        c0q1.A03 = null;
        c0q1.A00 = 0L;
        c0q1.A01 = boolA0K;
        c0q1.A02 = num;
        C0P6 c0p6 = this.A01;
        String strA00 = c0p6.A01.A00();
        if (strA00 == null) {
            C0PV.A00(c0p6.A00);
            return false;
        }
        if (C0G4.A02(strA00)) {
            C0PV.A00(c0p6.A00);
        }
        C0PV.A02(c0p6.A00, c0q1, FbnsServiceDelegate.A05(strA00), "init", strA00, "Orca.START", true);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(FbUserSession fbUserSession) throws PackageManager.NameNotFoundException {
        Context context;
        boolean zA04 = this.A00.A04(fbUserSession);
        C0P6 c0p6 = this.A01;
        if (zA04) {
            boolean zA00 = A00();
            String strA00 = c0p6.A01.A00();
            if (strA00 == null || !C0G4.A02(strA00)) {
                String strA002 = c0p6.A01.A00();
                if (strA002 == null) {
                    return;
                }
                context = c0p6.A00;
                String strA05 = FbnsServiceDelegate.A05(strA002);
                C072009u c072009u = C072009u.A00;
                if (context != null) {
                    C0PV.A01(context, new C072109v(context, null, c072009u, null), strA002, strA05, false);
                    return;
                }
            } else {
                context = c0p6.A00;
                if (!C0G4.A02(strA00)) {
                    throw AnonymousClass001.A0L("Calling Preload FBNS token registration from unpreload context");
                }
                String strA052 = FbnsServiceDelegate.A05(strA00);
                C072009u c072009u2 = C072009u.A00;
                if (context != null) {
                    C0PV.A01(context, new C072109v(context, null, c072009u2, null), strA00, strA052, zA00);
                    return;
                }
            }
        }
        C11M.A01(context);
        throw C0RU.createAndThrow();
    }

    public C0P4() {
        Context contextA00 = FbInjector.A00();
        this.A02 = contextA00;
        this.A00 = (C0G3) C272118f.A01(13);
        this.A01 = new C0P6(contextA00, new C0P5(C19p.A00((InterfaceC90234Iy) AbstractC272018e.A05(65552)), this));
    }

    public static boolean A00() {
        return ((MobileConfigUnsafeContext) C1CO.A07()).Ac4(36310667135091837L);
    }
}
