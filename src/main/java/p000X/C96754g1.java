package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.4g1 */
/* loaded from: classes4.dex */
public final class C96754g1 implements InterfaceC163497kY {
    public C42K A00;
    public InterfaceC76673fl A01;
    public C0M4[] A02;

    public static final C96754g1 A00(C45U c45u) {
        C96754g1 c96754g1 = new C96754g1();
        c96754g1.A01 = c45u.BBz();
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(null, 65552));
        Integer num = C1C7.A00;
        C0M4[] c0m4Arr = {new C29931Lm((InterfaceC76673fl) null, fbUserSessionA08, 131780), new C271918d((InterfaceC76673fl) null, 67115), C271818c.A00(65879), C271818c.A00(65606), C271818c.A00(68943), C271818c.A00(49577), C271818c.A00(49578), C271818c.A00(16644), new C271918d((InterfaceC76673fl) null, 49580)};
        c96754g1.A02 = c0m4Arr;
        c96754g1.A00 = new C42K((C02P) C272118f.A01(131141), new C02P[]{null, null, null, null, null, null, null, null, null}, c0m4Arr, new Integer[]{null, null, null, null, null, null, null, null, null}, new boolean[]{true, true, true, true, true, true, true, true, true}, new boolean[]{false, false, false, false, false, false, false, false, false});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c96754g1;
    }

    @Override // p000X.InterfaceC163497kY
    public int Bj3() {
        return this.A00.A04.length;
    }

    @Override // p000X.InterfaceC163497kY
    public C45X BlS() {
        C0M4 c0m4A00 = this.A00.A00();
        if (c0m4A00 != null) {
            return (C45X) c0m4A00.get();
        }
        return null;
    }
}
