package p000X;

import com.facebook.http.interfaces.RequestPriority;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Gh1 */
/* loaded from: classes7.dex */
public final class C34886Gh1 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "BlacklistPeopleYouMayInviteMethod";
    public String A00;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("contact_id", (String) obj));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("id", this.A00), arrayListA0t);
        ECF.A1P(c864640tA0M, "blacklistPeopleYouMayInvite");
        c864640tA0M.A0F = "me/blacklisted_pymi_contacts";
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A03(RequestPriority.NON_INTERACTIVE);
        c864640tA0M.A06 = C0RG.A01;
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return ECL.A0A(c867842a);
    }
}
