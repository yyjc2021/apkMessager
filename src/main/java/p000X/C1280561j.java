package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.61j */
/* loaded from: classes4.dex */
public final class C1280561j {
    public boolean A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        long j;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (threadKey.A15()) {
            j = 36319493291588968L;
        } else {
            if (!ThreadKey.A0q(threadKey) && !threadKey.A1L() && !threadKey.A1J() && !threadKey.A1H()) {
                return false;
            }
            j = 36319493291851114L;
        }
        return ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(C1DO.A0A, j);
    }

    public boolean A01(ThreadKey threadKey) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (threadKey.A15()) {
            return true;
        }
        if (ThreadKey.A0q(threadKey) || threadKey.A1L() || threadKey.A1J() || threadKey.A1H()) {
            return C18N.A1X(interfaceC90164IoA08, 36319493291851114L);
        }
        return false;
    }

    public boolean A02(ThreadKey threadKey) {
        long j;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (threadKey.A1R()) {
            return true;
        }
        if (threadKey.A1J()) {
            j = 36319493291326821L;
        } else {
            if (!threadKey.A1H()) {
                return false;
            }
            j = 36319493290868067L;
        }
        return C18N.A1X(interfaceC90164IoA08, j);
    }
}
