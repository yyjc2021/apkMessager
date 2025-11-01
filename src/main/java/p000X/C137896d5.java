package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6d5 */
/* loaded from: classes4.dex */
public final class C137896d5 {
    public final Context A00;

    public C137896d5() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
    }

    public static final boolean A00() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314889087165485L);
    }

    public final boolean A01() {
        DisplayMetrics displayMetrics = this.A00.getResources().getDisplayMetrics();
        return ((float) displayMetrics.widthPixels) / displayMetrics.density <= 320.0f;
    }
}
