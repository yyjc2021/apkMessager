package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Z0 */
/* loaded from: classes4.dex */
public final class C7Z0 {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public static final C7Z0 A00(C45U c45u) {
        C7Z0 c7z0 = new C7Z0();
        c7z0.A02 = new C271918d((InterfaceC76673fl) null, 66026);
        c7z0.A01 = C271818c.A00(49534);
        c7z0.A00 = AbstractC93744aC.A0F();
        c7z0.A04 = c45u.BBz();
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(null, 65552));
        Integer num = C1C7.A00;
        c7z0.A03 = new C29931Lm((InterfaceC76673fl) null, fbUserSessionA08, 66705);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7z0;
    }
}
