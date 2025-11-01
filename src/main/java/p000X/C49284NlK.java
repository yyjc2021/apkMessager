package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;

/* renamed from: X.NlK */
/* loaded from: classes9.dex */
public final class C49284NlK implements InterfaceC162087iA {
    public final Context A00 = FbInjector.A00();
    public final C0M4 A01 = C271918d.A00(82006);

    public static final C49284NlK A00() {
        return new C49284NlK();
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        try {
            if (!((FbUserSessionImpl) c51k.A00()).A04) {
                C0M4 c0m4 = this.A01;
                if (!((C60002nv) c0m4.get()).A00().A06 && ((C60002nv) c0m4.get()).A00().A05) {
                    return true;
                }
                Context context = this.A00;
                AbstractC93744aC.A17(context);
                if (C18N.A1X(C1CO.A03(), 72342728326849589L)) {
                    AbstractC47265MfE.A00(context, false);
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
