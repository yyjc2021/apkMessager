package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4fh */
/* loaded from: classes4.dex */
public final class C96564fh implements C79a, CallerContextable {
    public static final String __redex_internal_original_name = "PaymentsSyncInitializationHandler";
    public final BlueServiceOperationFactory A00;
    public final C96554fg A01;
    public final InterfaceC12750aj A02;
    public final InterfaceC12750aj A03;

    public C96564fh() {
        C22473AmD c22473AmD = new C22473AmD(this, 4);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
        C22473AmD c22473AmD2 = new C22473AmD(this, 5);
        C96554fg c96554fg = (C96554fg) C272118f.A01(49571);
        this.A02 = c22473AmD;
        this.A00 = blueServiceOperationFactory;
        this.A01 = c96554fg;
        this.A03 = c22473AmD2;
    }

    @Override // p000X.C79a
    public void ARp(FbUserSession fbUserSession, EnumC96604fl enumC96604fl, String str) {
        if (((C39511nr) C272118f.A01(67322)).A00.Ac4(18311940959525940L)) {
            fbUserSession = C18O.A0C().A02();
        }
        C1ER c1erNewInstance = this.A00.newInstance(C18M.A00(179), C18N.A0G(), AbstractC93744aC.A0C(this), fbUserSession);
        c1erNewInstance.A0A = true;
        C1ER.A00(c1erNewInstance, true);
    }

    @Override // p000X.C79a
    public void ARq(FbUserSession fbUserSession, EnumC96604fl enumC96604fl) {
        if (this.A01.A03(GDR.A00(FLP.PAYMENTS_QUEUE_TYPE, ((ViewerContext) this.A03.get()).mUserId))) {
            return;
        }
        ARp(fbUserSession, enumC96604fl, "enter_app");
    }

    @Override // p000X.C79a
    public String B9A() {
        return null;
    }

    @Override // p000X.C79a
    public ImmutableList BHV() {
        return ImmutableList.m411of((Object) 34);
    }

    @Override // p000X.C79a
    public void Cls(FbUserSession fbUserSession, String str) {
    }

    @Override // p000X.C79a
    public boolean isEnabled() {
        return ((Boolean) this.A02.get()).booleanValue();
    }
}
