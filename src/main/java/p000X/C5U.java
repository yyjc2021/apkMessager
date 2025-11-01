package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5U extends AD0 implements InterfaceC22106Afo {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "RxPlaceholder";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A02);
        boolean zA02 = ((C8QY) C273418w.A0D(this.A01)).A02();
        C18P.A1I(fbUserSessionA08, migColorSchemeA0o);
        C24274Bd9 c24274Bd9 = new C24274Bd9();
        c24274Bd9.A00 = fbUserSessionA08;
        c24274Bd9.A01 = migColorSchemeA0o;
        c24274Bd9.A02 = zA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0N.A10(c24274Bd9);
        return lithoViewA0N;
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean BVB() {
        return true;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean BXV(FbUserSession fbUserSession) {
        return true;
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean BY1() {
        return true;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean D9S(FbUserSession fbUserSession) {
        return false;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 21;
    }
}
