package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N0J {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public C51p A03;

    public static final N0J A00(C45U c45u) {
        N0J n0j = new N0J();
        n0j.A00 = ECH.A03();
        n0j.A03 = (C51p) AbstractC272018e.A06(49243);
        n0j.A01 = AbstractC93744aC.A0G();
        n0j.A02 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n0j;
    }

    public void A01(FbUserSession fbUserSession, InterfaceC50537OXl interfaceC50537OXl) {
        Context contextA00 = AnonymousClass039.A00(this.A00, FbFragmentActivity.class);
        if (contextA00 != null) {
            C6F3 c6f3 = new C6F3();
            c6f3.A00 = 2;
            this.A03.A00(contextA00).AHe(new RequestPermissionsConfig(c6f3), new M0n(2, interfaceC50537OXl, fbUserSession, this), new String[]{"android.permission.CAMERA"});
        }
    }
}
