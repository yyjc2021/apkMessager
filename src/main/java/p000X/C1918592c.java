package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.92c */
/* loaded from: classes5.dex */
public final class C1918592c extends AD0 implements InterfaceC22106Afo {
    public final C273418w A00 = C273318u.A00(66848);

    @NeverInline
    public C1918592c() {
    }

    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "ScreenSharing";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        C25245Bsy c25245Bsy = new C25245Bsy(context, null);
        c25245Bsy.A00 = C273318u.A00(66854);
        c25245Bsy.A01 = new AB2(c25245Bsy);
        AbstractC165627oS.A1J(new AnonymousClass209(((LithoView) c25245Bsy).A0A), c25245Bsy, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25245Bsy;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean BXV(FbUserSession fbUserSession) {
        return true;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean D9S(FbUserSession fbUserSession) {
        return true;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 5;
    }
}
