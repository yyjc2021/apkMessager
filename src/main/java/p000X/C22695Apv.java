package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Apv */
/* loaded from: classes6.dex */
public final class C22695Apv extends AD0 implements InterfaceC22106Afo {
    public final C273418w A00;
    public final C273418w A01;
    public final C1Ae A02;

    public C22695Apv(C1Ae c1Ae) {
        this.A02 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 66848);
        this.A01 = C273318u.A03(interfaceC76673fl, 67058);
    }

    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "IgMediaShare";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        C25244Bsx c25244Bsx = new C25244Bsx(context, null);
        c25244Bsx.A01 = AnonymousClass016.A01(new EGH(c25244Bsx, 40));
        c25244Bsx.A02 = AnonymousClass016.A01(new EGH(c25244Bsx, 41));
        c25244Bsx.A00 = C273318u.A01(c25244Bsx.getContext(), 66204);
        AbstractC165627oS.A1J(AbstractC22354AkF.A0a(c25244Bsx), c25244Bsx, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25244Bsx;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean BXV(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((C177178Ri) C273418w.A0D(this.A01)).A00(fbUserSession);
    }

    @Override // p000X.AD0, p000X.InterfaceC22286Aj6
    public boolean BY1() {
        C273418w.A0G(this.A00);
        return true;
    }

    @Override // p000X.InterfaceC22106Afo
    public boolean D9S(FbUserSession fbUserSession) {
        return true;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 7;
    }
}
