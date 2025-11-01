package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.HEn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36097HEn implements Runnable {
    public static final String __redex_internal_original_name = "MobileConfigConfigurationComponent$getBatchComponentForPeriodicUpdate$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC90144Im A01;
    public final /* synthetic */ InterfaceC90144Im A02;
    public final /* synthetic */ C51O A03;

    public RunnableC36097HEn(FbUserSession fbUserSession, InterfaceC90144Im interfaceC90144Im, InterfaceC90144Im interfaceC90144Im2, C51O c51o) {
        this.A03 = c51o;
        this.A02 = interfaceC90144Im;
        this.A00 = fbUserSession;
        this.A01 = interfaceC90144Im2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51O c51o = this.A03;
        InterfaceC90144Im interfaceC90144Im = this.A02;
        if (interfaceC90144Im == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c51o.D5t(interfaceC90144Im, 2);
        boolean zUpdateConfigs = interfaceC90144Im.updateConfigs(new C94744c8());
        for (HOH hoh : c51o.A04) {
            if (zUpdateConfigs) {
                hoh.C7T(null);
            } else {
                new Exception("MobileConfig fetch failed.");
            }
        }
        FbUserSession fbUserSession = this.A00;
        InterfaceC90144Im interfaceC90144Im2 = this.A01;
        if (interfaceC90144Im2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (((FbUserSessionImpl) fbUserSession).A04) {
            return;
        }
        C51O.A00(fbUserSession, interfaceC90144Im2, c51o);
        interfaceC90144Im2.updateConfigs(new C94744c8());
    }
}
