package p000X;

import com.facebook.auth.protocol.GetLoggedInUserGraphQLResult;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.Ghn */
/* loaded from: classes7.dex */
public final class C34934Ghn implements C4ZB, CallerContextable {
    public static final String __redex_internal_original_name = "VerifyRemoteUserBatchComponent";
    public C33702Fu6 A00;
    public final C0M4 A01 = C271818c.A00(32921);
    public final C0M4 A02 = C271818c.A00(65648);
    public final C0M4 A05 = C271918d.A00(131621);
    public final C0M4 A03 = C271818c.A00(99729);
    public final C0M4 A04 = C271918d.A00(131646);
    public final C0M4 A06 = C271818c.A00(16406);

    public void A00() {
        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36310491039072639L)) {
            return;
        }
        C18N.A14(this.A06).execute(new HEJ(AbstractC93744aC.A0C(this), this, ECG.A15(this)));
    }

    @Override // p000X.C4ZB
    public Iterable B3O() {
        InterfaceC93664a3 interfaceC93664a3 = (InterfaceC93664a3) this.A05.get();
        TriState triState = TriState.UNSET;
        return ImmutableList.m412of((Object) new C43S(triState, interfaceC93664a3, null, null, "user"), (Object) new C43S(triState, (InterfaceC93664a3) this.A04.get(), null, null, "fetchFacebookEmployeeStatus"));
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        C0M4 c0m4 = this.A02;
        User userAwz = ((C4BJ) c0m4.get()).Awz();
        if (userAwz == null || map == null || map.get("user") == null) {
            return;
        }
        GetLoggedInUserGraphQLResult getLoggedInUserGraphQLResult = (GetLoggedInUserGraphQLResult) map.get("user");
        Boolean bool = (Boolean) map.get("fetchFacebookEmployeeStatus");
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A02(getLoggedInUserGraphQLResult.A00);
        c1cpA0g.A1c = AbstractC22358AkJ.A1a(bool);
        c1cpA0g.A18 = __redex_internal_original_name;
        User userA11 = ECF.A11(c1cpA0g);
        String str = userAwz.A17;
        String str2 = userA11.A17;
        if (str.equals(str2) && userAwz.A0h.name().equals(userA11.A0h.name()) && userAwz.A2I == userA11.A2I && userAwz.A2A == userA11.A2A && userAwz.A2E == userA11.A2E && userAwz.A1z == userA11.A1z) {
            return;
        }
        C18960nH.A0E(__redex_internal_original_name, "user data is inconsistent, updating data");
        boolean z = userA11.A2A;
        if (z) {
            ((GDV) this.A03.get()).A02(userA11.A0j, str2, z);
        }
        AnonymousClass194 anonymousClass194 = (AnonymousClass194) ((AnonymousClass497) c0m4.get());
        if (C24750yX.areEqual(ECH.A0y(anonymousClass194.Awz()), str2)) {
            AnonymousClass194.A02(anonymousClass194, C1BN.A03(), userA11, true);
        }
        C33702Fu6 c33702Fu6 = this.A00;
        if (c33702Fu6 != null) {
            c33702Fu6.A00.runOnUiThread(new H9R(c33702Fu6));
        }
    }
}
