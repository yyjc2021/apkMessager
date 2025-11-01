package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.Executor;

/* renamed from: X.3jB */
/* loaded from: classes3.dex */
public final class RunnableC77653jB implements Runnable {
    public static final String __redex_internal_original_name = "LayoutThreadStrictModeEnforcer";
    public String A00;

    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A00 = Thread.currentThread().getName();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36319819708055228L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36319819708120765L);
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(36319819708186302L);
        boolean zAc44 = mobileConfigUnsafeContext.Ac4(36319819708251839L);
        boolean zAc45 = mobileConfigUnsafeContext.Ac4(36319819708448450L);
        boolean zAc46 = mobileConfigUnsafeContext.Ac4(36319819708513987L);
        boolean zAc47 = mobileConfigUnsafeContext.Ac4(36319819708579524L);
        boolean zAc48 = mobileConfigUnsafeContext.Ac4(36319819708645061L);
        if (zAc4 || zAc42 || zAc43) {
            z = true;
        } else {
            z = false;
            if (zAc44) {
            }
        }
        AbstractC77693jF.A00(new C77683jE(new C77673jD(new Executor() { // from class: X.3jC
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new C4MA(this, 0)), z, zAc4, zAc42, zAc43, zAc44, zAc45, zAc46, zAc47, zAc48));
    }
}
