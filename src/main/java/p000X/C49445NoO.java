package p000X;

import android.content.Context;
import com.facebook.auth.protocol.messengeronlyaccountlogin.ConfirmedMessengerOnlyUserCredentials;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.HashMap;

/* renamed from: X.NoO */
/* loaded from: classes9.dex */
public final class C49445NoO implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "LoginBypassWithSoftmatchedMessengerOnlyUserMethod";
    public Context A00;
    public N06 A01;
    public C30841Pv A02;
    public C44965LEo A03;
    public C1Ae A04;
    public C273418w A05;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ConfirmedMessengerOnlyUserCredentials confirmedMessengerOnlyUserCredentials = (ConfirmedMessengerOnlyUserCredentials) obj;
        C24750yX.A0G(confirmedMessengerOnlyUserCredentials, 0);
        C65592y4 c65592y4 = (C65592y4) this.A03.A00("register_messenger_only_user").get();
        String str = c65592y4 != null ? c65592y4.A03 : null;
        String strA0d = AbstractC44813L6s.A0d(this.A05);
        String strA04 = this.A02.A04(C1QL.A0n);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("format", "json");
        mapA0w.put("encrypted_account_id", confirmedMessengerOnlyUserCredentials.A01);
        mapA0w.put("device_id", strA0d);
        mapA0w.put("family_device_id", strA04);
        mapA0w.put("secure_family_device_id", str);
        String str2 = confirmedMessengerOnlyUserCredentials.A02;
        if (str2 != null && str2.length() != 0) {
            mapA0w.put("instagram_access_token", str2);
        }
        String str3 = confirmedMessengerOnlyUserCredentials.A00;
        if (str3 != null && str3.length() != 0) {
            mapA0w.put("drive_recovered_device_id", str3);
        }
        mapA0w.put("currently_logged_in_userid", ((FbUserSessionImpl) AbstractC93754aD.A0M(this.A00)).A00);
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "bypassLoginWithConfirmedMessengerOnlyUser");
        c864640tA0G.A0F = "login_softmatched_messenger_only_user";
        c864640tA0G.A07(mapA0w);
        return AbstractC44812L6r.A0U(c864640tA0G, C0RG.A01);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC44814L6t.A1D(c867842a);
        return this.A01.A00(c867842a.A01(), "", AnonymousClass001.A0X(this), false);
    }
}
