package com.facebook.tigon.nativeservice.authed.p114fb;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder;
import com.facebook.tigon.tigonhuc.HucClient;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass000;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C1CL;
import p000X.C271818c;
import p000X.C27801Bb;
import p000X.C30631Ou;
import p000X.C49Y;
import p000X.CallableC90894Mb;

/* loaded from: classes3.dex */
public class NativeFBAuthedWithUserSessionTigonServiceHolder extends NativeAuthedTigonServiceHolder {
    public Context A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public NativeFBAuthedWithUserSessionTigonServiceHolder(FbUserSession fbUserSession) {
        super(C1CL.A02(fbUserSession).mAuthToken, new CallableC90894Mb(3), new CallableC90894Mb(4));
        this.A01 = new C271818c(16590);
        this.A03 = new C271818c(65727);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A02 = new C27801Bb(contextA00, 65622);
    }

    @Override // com.facebook.tigon.nativeservice.authed.NativeAuthedTigonServiceHolder
    public void broadcastInvalidToken(String str, String str2, String str3) {
        String strA0Z = AbstractC10760Rg.A0Z(C18M.A00(273), str);
        C18960nH.A0F("NativeFBAuthedWithUserSessionTigonServiceHolder", strA0Z);
        C18N.A0I(this.A03).DBJ(C18M.A00(807), strA0Z, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
        Intent intent = new Intent(AnonymousClass000.A00(51));
        intent.putExtra("SVR_RESULT", str2);
        ((C49Y) this.A02.get()).Cur(intent);
        ((C30631Ou) this.A01.get()).A08(str2, str3);
    }
}
