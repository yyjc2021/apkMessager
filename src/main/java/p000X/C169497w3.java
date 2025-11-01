package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7w3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169497w3 implements InterfaceC22133AgJ {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final InterfaceC22036AeY A03;
    public final InterfaceC22290AjA A04;

    @NeverInline
    public C169497w3(Context context, FbUserSession fbUserSession, InterfaceC22036AeY interfaceC22036AeY, InterfaceC22290AjA interfaceC22290AjA) {
        C18Q.A0J(1, context, interfaceC22290AjA, interfaceC22036AeY, fbUserSession);
        this.A00 = context;
        this.A04 = interfaceC22290AjA;
        this.A03 = interfaceC22036AeY;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A01(context, 68485);
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* bridge */ /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C26u c26uA00 = C26D.A00(new C41681s6(this.A00));
        InterfaceC22290AjA interfaceC22290AjA = this.A04;
        InterfaceC22036AeY interfaceC22036AeY = this.A03;
        C9KF c9kf = new C9KF();
        c9kf.A00 = fbUserSession;
        c9kf.A02 = interfaceC22290AjA;
        c9kf.A01 = interfaceC22036AeY;
        return AbstractC165617oR.A0G(c26uA00, c9kf);
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* bridge */ /* synthetic */ boolean BWl(Object obj) {
        C186248pg c186248pgA0R = AbstractC165627oS.A0R((InterfaceC164647mX) obj, 0);
        if (c186248pgA0R == null || !c186248pgA0R.A00) {
            return false;
        }
        C273418w.A0G(this.A02);
        return C18N.A1V(C1DO.A07, C1CO.A0B(this.A01, 0), 2342159457373990000L);
    }
}
