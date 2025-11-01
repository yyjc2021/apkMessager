package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.Executor;

/* renamed from: X.1oG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39701oG implements InterfaceC90464Kc {
    public final C273418w A00 = C273518x.A00(67028);
    public final C0K4 A01;
    public final Context A02;

    public C39701oG(Context context, EnumC39691oF enumC39691oF) {
        this.A02 = context;
        this.A01 = AnonymousClass016.A00(C0RG.A01, new C61862rG(24, enumC39691oF, this));
    }

    @Override // p000X.InterfaceC90464Kc
    public void execute(Runnable runnable) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310624183583664L)) {
            ((Executor) this.A01.getValue()).execute(runnable);
            return;
        }
        C273418w c273418wA01 = C273318u.A01(this.A02, 67032);
        C1IT c1it = (C1IT) this.A00.A00.get();
        C1I7 c1i7 = (C1I7) c273418wA01.A00.get();
        c1i7.A03("StaxEvents");
        AnonymousClass469 anonymousClass469 = (AnonymousClass469) this.A01.getValue();
        C24750yX.A0G(anonymousClass469, 0);
        c1i7.A00 = anonymousClass469;
        c1i7.A01 = runnable;
        c1it.A03(c1i7.A01(), "None");
    }
}
