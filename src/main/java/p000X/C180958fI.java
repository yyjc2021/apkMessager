package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8fI */
/* loaded from: classes5.dex */
public final class C180958fI {
    public final C273418w A02 = C273518x.A00(131091);
    public final C273418w A01 = C273318u.A00(67523);
    public final C273418w A00 = C273518x.A00(67424);

    public static final InterfaceC90164Io A00(C180958fI c180958fI) {
        return (InterfaceC90164Io) c180958fI.A02.A00.get();
    }

    public static final boolean A01() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343806363576518L);
    }

    @NeverInline
    public final boolean A02() {
        return C18N.A1X(A00(this), 36314674337555095L);
    }

    public final boolean A03() {
        this.A00.A00.get();
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36316035842058760L);
    }
}
