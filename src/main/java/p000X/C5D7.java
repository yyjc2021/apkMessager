package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5D7 */
/* loaded from: classes4.dex */
public final class C5D7 implements InterfaceC163617kk {
    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C5D8 c5d8 = (C5D8) e7d;
        AbstractC93754aD.A1K(fbUserSession, c5d8);
        C24145Bb4 c24145Bb4 = new C24145Bb4();
        c24145Bb4.A00 = fbUserSession;
        c24145Bb4.A01 = c5d8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24145Bb4;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C5D8.class;
    }
}
