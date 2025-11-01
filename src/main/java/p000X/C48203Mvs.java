package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;

/* renamed from: X.Mvs */
/* loaded from: classes9.dex */
public final class C48203Mvs {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public InterfaceC76673fl A0B;
    public C2LH A0C;

    public static void A00(FbUserSession fbUserSession, C48203Mvs c48203Mvs) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("flow", "account_switch_login_dbl_opt_in");
        C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, null, (BlueServiceOperationFactory) c48203Mvs.A02.get(), "get_dbl_nonce", -1472592861);
        c1erA00.A0A = true;
        C1ER.A00(c1erA00, true);
        Object obj = c48203Mvs.A08.get();
        Object obj2 = c48203Mvs.A04.get();
        AbstractC93754aD.A1N(obj2, fbUserSession, 1);
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A0N), new C22938AuA(obj, obj2, fbUserSession, (InterfaceC09350Kg) null, 30), AbstractC93754aD.A10(), 2);
    }
}
