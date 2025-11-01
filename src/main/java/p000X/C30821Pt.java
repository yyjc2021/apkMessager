package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messenger.mcp.integration.MCPPluginsRegistryIntegration;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.AuthData;
import com.facebook.msys.mci.Execution;
import com.facebook.perf.background.BackgroundStartupDetector;

/* renamed from: X.1Pt */
/* loaded from: classes2.dex */
public final class C30821Pt {
    public C1SV A00;
    public FbUserSession A01;
    public final C0M4 A02 = new C271818c(16609);
    public final C0M4 A05 = new C271818c(68390);
    public final C0M4 A03 = new C271818c(67424);
    public final C0M4 A04 = new C271918d(16608);

    public C30821Pt(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized C1SV A00() {
        C1SV c1sv;
        int i;
        AuthData authDataA00;
        FbUserSession fbUserSession;
        boolean z;
        String strA0k;
        c1sv = this.A00;
        if (c1sv == null) {
            if ("background_e2ee".equals(C17890lF.A00().A04())) {
                this.A05.get();
                FbUserSession fbUserSession2 = this.A01;
                i = 0;
                C24750yX.A0G(fbUserSession2, 0);
                authDataA00 = C1Nm.A00(C1CL.A02(fbUserSession2));
                fbUserSession = fbUserSession2;
            } else {
                this.A05.get();
                FbUserSession fbUserSession3 = this.A01;
                i = 0;
                C24750yX.A0G(fbUserSession3, 0);
                ViewerContext viewerContextA00 = C1CL.A00(fbUserSession3);
                if (viewerContextA00 == ViewerContext.A01 && (fbUserSession3 instanceof C1BL)) {
                    Object obj = ((C1BL) fbUserSession3).A02.get();
                    C24750yX.A0C(obj);
                    InterfaceC89084Dk interfaceC89084Dk = (InterfaceC89084Dk) obj;
                    C18960nH.A0N("MsysAccountsHelper", "null viewerContext, %s", interfaceC89084Dk instanceof AnonymousClass497 ? AbstractC10760Rg.A1D("isMaskingCurrentCredentials = ", ((AnonymousClass194) ((AnonymousClass497) interfaceC89084Dk)).A0H.A04) : "");
                }
                authDataA00 = C1Nm.A00(viewerContextA00);
                fbUserSession = fbUserSession3;
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            boolean zAc4 = mobileConfigUnsafeContext.Ac4(36316637137218848L);
            boolean zAc42 = mobileConfigUnsafeContext.Ac4(36316637137349921L);
            if (!BackgroundStartupDetector.Companion.A07() || mobileConfigUnsafeContext.Ac4(36315885528820076L)) {
                this.A03.get();
                z = true;
            } else {
                z = false;
            }
            Integer num = C1C7.A00;
            C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68389);
            Execution.setUserScopedExecutionExperimentValue(true);
            AccountSession accountSessionCreateWithAuthData = AccountSession.createWithAuthData(authDataA00, i);
            this.A04.get();
            MCPPluginsRegistryIntegration.nativeRegisterAppAccountScope(accountSessionCreateWithAuthData, (MessengerSessionedMCPContext) c29931Lm.get());
            C1SS c1ssA00 = ((C1RO) this.A02.get()).A00(fbUserSession);
            C1ST c1st = new C1ST(c1ssA00.A07, c1ssA00.A0G, zAc42);
            C1SU c1su = new C1SU();
            String str = null;
            if (accountSessionCreateWithAuthData == null) {
                C1RM.A00(accountSessionCreateWithAuthData);
                throw C0RU.createAndThrow();
            }
            boolean zBooleanValue = Boolean.valueOf(z).booleanValue();
            C0M4 c0m4 = this.A03;
            c0m4.get();
            boolean zAc43 = mobileConfigUnsafeContext.Ac4(2342157709323150011L);
            boolean zAc44 = mobileConfigUnsafeContext.Ac4(2342157709323084474L);
            c0m4.get();
            Boolean boolValueOf = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342158894740220255L));
            boolean zAc45 = mobileConfigUnsafeContext.Ac4(36318385188910926L);
            boolean zAc46 = mobileConfigUnsafeContext.Ac4(36321696608831486L);
            boolean zAc47 = mobileConfigUnsafeContext.Ac4(36321696610273287L);
            boolean zAc48 = mobileConfigUnsafeContext.Ac4(36325166942345395L);
            boolean zAc49 = mobileConfigUnsafeContext.Ac4(36325166942410932L);
            String facebookUserID = authDataA00.getFacebookUserID();
            if (!TextUtils.isEmpty(facebookUserID)) {
                C17890lF c17890lFA00 = C17890lF.A00();
                if (!c17890lFA00.A05()) {
                    String strA04 = c17890lFA00.A04();
                    if (!TextUtils.isEmpty(strA04) && !"background_e2ee".equals(C17890lF.A00().A04()) && (strA0k = AbstractC10760Rg.A0k("msys_database_", facebookUserID, strA04)) != null) {
                        str = strA0k;
                    }
                }
            }
            c1sv = new C1SV(c1su, c1st, c1ssA00, accountSessionCreateWithAuthData, authDataA00, true, boolValueOf, str, zAc4 ? "PreloadedPersistentDatabase.db" : null, zAc48, zAc49, zBooleanValue, zAc43, zAc44, zAc45, zAc46, zAc47);
            this.A00 = c1sv;
        }
        return c1sv;
    }
}
