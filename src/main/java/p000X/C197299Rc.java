package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197299Rc extends C8r3 {
    public final C273418w A00;
    public final C273418w A01;
    public final InterfaceC22214Ahr A02;
    public final C205999pu A03;
    public final Context A04;
    public final FbUserSession A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197299Rc(FbUserSession fbUserSession, Context context) {
        super("HaloDrawerPagerPresenter");
        C18P.A1I(fbUserSession, context);
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A01 = C273518x.A00(69341);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A02 = new C9RB(this, 3);
        this.A03 = new C205999pu(this);
    }

    public static final void A00(C197299Rc c197299Rc, Boolean bool) {
        C0M4 c0m4 = c197299Rc.A00.A00;
        InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) c0m4.get();
        Object objPeek = ((C207009rs) C273418w.A0D(c197299Rc.A01)).A01.peek();
        C24750yX.A0C(objPeek);
        InterfaceC22286Aj6 interfaceC22286Aj6B6Q = interfaceC22289Aj9.B6Q(AnonymousClass001.A01(objPeek));
        if (interfaceC22286Aj6B6Q != null) {
            List listA1F = AbstractC16250gj.A1F(AbstractC165627oS.A0e(c0m4).B6Q(24));
            InterfaceC22286Aj6 interfaceC22286Aj6 = C8r3.A0T(c197299Rc) ? ((C9I4) C8r3.A0O(c197299Rc)).A00 : null;
            C9I4 c9i4 = new C9I4();
            c9i4.A03 = listA1F;
            c9i4.A00 = interfaceC22286Aj6B6Q;
            c9i4.A01 = interfaceC22286Aj6;
            c9i4.A02 = bool;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c197299Rc.A0a(c9i4);
        }
    }
}
