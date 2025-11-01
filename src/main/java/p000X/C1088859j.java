package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import redex.C$StoreFenceHelper;

/* renamed from: X.59j */
/* loaded from: classes4.dex */
public final class C1088859j implements InterfaceC163577kg, CallerContextable {
    public static final String __redex_internal_original_name = "KeyVerificationStateLayoutCreator";

    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1088959k c1088959k = (C1088959k) interfaceC163557ke;
        AbstractC93754aD.A1K(fbUserSession, c1088959k);
        C24113BaY c24113BaY = new C24113BaY();
        c24113BaY.A00 = fbUserSession;
        c24113BaY.A01 = c1088959k;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24113BaY;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1088959k.class;
    }
}
