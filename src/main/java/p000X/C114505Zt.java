package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114505Zt {
    public final C7TG A00;
    public final InterfaceC88924Cq A01;
    public final InterfaceC90164Io A02;

    @NeverInline
    public C114505Zt(C7TG c7tg) {
        C24750yX.A0G(c7tg, 1);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C24750yX.A0G(interfaceC90164IoA08, 1);
        this.A01 = interfaceC90164IoA08;
        this.A00 = c7tg;
        this.A02 = C1CO.A08();
    }

    public C0G0 A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36591931659190565L);
        C0G0 c0g0 = iAxI != -1 ? iAxI != 2 ? iAxI != 3 ? C114515Zu.A0A : C114515Zu.A0C : C114515Zu.A0B : C114515Zu.A09;
        C24750yX.A0D(c0g0);
        return c0g0;
    }
}
