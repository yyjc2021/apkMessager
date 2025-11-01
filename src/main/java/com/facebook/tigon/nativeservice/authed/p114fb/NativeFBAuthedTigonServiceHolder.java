package com.facebook.tigon.nativeservice.authed.p114fb;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.concurrent.Callable;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CL;
import p000X.C1Ed;
import p000X.C271818c;
import p000X.C273518x;
import p000X.C27801Bb;
import p000X.C30631Ou;
import p000X.C49Y;
import p000X.C4BJ;
import p000X.InterfaceC89084Dk;

/* loaded from: classes2.dex */
public class NativeFBAuthedTigonServiceHolder extends NativeAuthedTigonServiceHolder {
    public Context A00;
    public final ViewerContext A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;

    public NativeFBAuthedTigonServiceHolder(FbUserSession fbUserSession) {
        ViewerContext viewerContextA02 = C1CL.A02(fbUserSession);
        final int i = 0;
        Callable callable = new Callable(i) { // from class: X.2sv

            /* renamed from: $t */
            public final int f207$t;

            {
                this.f207$t = i;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2;
                switch (this.f207$t) {
                    case 0:
                        C58792kd c58792kd = NativeAuthedTigonServiceHolder.Companion;
                        i2 = 65927;
                        break;
                    case 1:
                        C58792kd c58792kd2 = NativeAuthedTigonServiceHolder.Companion;
                        i2 = 68476;
                        break;
                    default:
                        return null;
                }
                return C272118f.A01(i2);
            }
        };
        final int i2 = 1;
        super(viewerContextA02.mAuthToken, callable, new Callable(i2) { // from class: X.2sv

            /* renamed from: $t */
            public final int f207$t;

            {
                this.f207$t = i2;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i22;
                switch (this.f207$t) {
                    case 0:
                        C58792kd c58792kd = NativeAuthedTigonServiceHolder.Companion;
                        i22 = 65927;
                        break;
                    case 1:
                        C58792kd c58792kd2 = NativeAuthedTigonServiceHolder.Companion;
                        i22 = 68476;
                        break;
                    default:
                        return null;
                }
                return C272118f.A01(i22);
            }
        });
        this.A01 = viewerContextA02;
        this.A04 = new C271818c(16590);
        this.A05 = new C271818c(66262);
        this.A02 = new C271818c(65727);
        this.A03 = C273518x.A00(131090);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A06 = new C27801Bb(contextA00, 65622);
        C02M.A05("NativeFBAuthedTigonServiceHolder.maybeLogSoftErrors", -1625259883);
        try {
            C0M4 c0m4 = this.A03;
            if (((C1Ed) c0m4.get()).Ac4(2324147532764035813L)) {
                int iAxI = (int) ((C1Ed) c0m4.get()).AxI(18585998527108455L);
                ViewerContext viewerContext = this.A01;
                if (viewerContext != null) {
                    if (TextUtils.isEmpty(viewerContext.mAuthToken)) {
                        C18N.A0I(this.A02).DBJ("NativeFBTigonNullTokenException", AbstractC10760Rg.A0x("Null auth token in Tigon init. VC id: ", viewerContext.mUserId, ". ", A00(fbUserSession)), iAxI);
                    }
                    String str = viewerContext.mUserId;
                    if (str != null && !str.equals(((FbUserSessionImpl) fbUserSession).A02)) {
                        C18N.A0I(this.A02).DBJ("NativeFBTigonUserIdMismatchException", AbstractC10760Rg.A0x("The UserIds of the provided FbUserSession and the injected ViewerContext don't match. VC id: ", viewerContext.mUserId, ". ", A00(fbUserSession)), iAxI);
                    }
                    C1CL.A02(fbUserSession);
                    C1CL.A02(fbUserSession);
                    if (TextUtils.isEmpty(C1CL.A02(fbUserSession).mAuthToken)) {
                        C18N.A0I(this.A02).DBJ("NativeFBTigonNullTokenInSessionException", AbstractC10760Rg.A0x("Null auth token in Session Tigon init. VC id: ", viewerContext.mUserId, ". ", A00(fbUserSession)), iAxI);
                    }
                } else {
                    C18N.A0I(this.A02).DBJ("NativeFBTigonNullViewerContext", AbstractC10760Rg.A0Z("Tigon got a null ViewerContext. ", A00(fbUserSession)), iAxI);
                }
            }
            C02M.A00(-2023992651);
        } catch (Throwable th) {
            C02M.A00(1095127705);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0069 A[PHI: r2
      0x0069: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:47:0x0055, B:49:0x005f, B:51:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A00(FbUserSession fbUserSession) {
        boolean z;
        boolean z2;
        boolean z3;
        C0M4 c0m4 = this.A05;
        boolean zBYw = ((C4BJ) c0m4.get()).BYw();
        ViewerContext viewerContextA02 = C1CL.A02(fbUserSession);
        String str = "";
        String str2 = viewerContextA02.mUserId;
        String str3 = viewerContextA02.mAuthToken;
        if (!TextUtils.isEmpty(str3)) {
            z = str3.equals("No Auth Token");
        }
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) c0m4.get()).Ax1();
        ViewerContext viewerContext = ViewerContext.A01;
        String str4 = viewerContextAx1 != viewerContext ? viewerContextAx1.mUserId : "";
        if (viewerContextAx1 != viewerContext) {
            String str5 = viewerContextAx1.mAuthToken;
            if (!TextUtils.isEmpty(str5)) {
                z2 = str5.equals("No Auth Token");
            }
        }
        ViewerContext viewerContextBLm = ((C4BJ) c0m4.get()).BLm();
        if (viewerContextBLm != null) {
            str = viewerContextBLm.mUserId;
            String str6 = viewerContextBLm.mAuthToken;
            z3 = TextUtils.isEmpty(str6) || str6.equals("No Auth Token");
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Debug User Info at callsite -> isLoggedIn: ");
        sbA0k.append(zBYw);
        sbA0k.append(", \ncurrentUser (Id: ");
        sbA0k.append(str2);
        sbA0k.append(", isTokenEmpty: ");
        sbA0k.append(z);
        sbA0k.append("), \nloggedInUser (Id:");
        sbA0k.append(str4);
        sbA0k.append(", isTokenEmpty: ");
        sbA0k.append(z2);
        sbA0k.append("), \nunderlyingUser (Id:");
        sbA0k.append(str);
        sbA0k.append(", isTokenEmpty: ");
        sbA0k.append(z3);
        sbA0k.append(") \nInformation from the FbUserSession: ");
        return AnonymousClass001.A0e(((FbUserSessionImpl) fbUserSession).A04 ? fbUserSession.toString() : AbstractC10760Rg.A0x(fbUserSession.toString(), AbstractC10760Rg.A1D(" \nSessionToken is empty: ", C1CL.A02(fbUserSession).mAuthToken.isEmpty()), AbstractC10760Rg.A1D(" \nLoggedInVC token is empty: ", C1CL.A00(fbUserSession).mAuthToken.isEmpty()), AbstractC10760Rg.A1D(" \nUnderlyingVC token is empty: ", C1CL.A01(fbUserSession).mAuthToken.isEmpty())), sbA0k);
    }

    @Override // com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder
    public void broadcastInvalidToken(String str, String str2, String str3) {
        String strA0Z = AbstractC10760Rg.A0Z("Broadcasting invalid OAuth token authHeader=", str);
        C18960nH.A0F("NativeFBAuthedTigonServiceHolder", strA0Z);
        C18N.A0I(this.A02).DBJ("NativeFBAuthedTigonServiceHolder", strA0Z, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
        Intent intentA08 = AnonymousClass001.A08("ACTION_MQTT_NO_AUTH");
        intentA08.putExtra("SVR_RESULT", str2);
        ((C49Y) this.A06.get()).Cur(intentA08);
        ((C30631Ou) this.A04.get()).A08(str2, str3);
    }
}
