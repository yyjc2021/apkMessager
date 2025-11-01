package p000X;

import com.facebook.securedaction.protocol.SecuredActionValidateChallengeParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhV */
/* loaded from: classes7.dex */
public final class C34916GhV implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SecuredActionValidateChallengeMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        SecuredActionValidateChallengeParams securedActionValidateChallengeParams = (SecuredActionValidateChallengeParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("method", "POST"));
        arrayListA0t.add(new BasicNameValuePair(AbstractC56223RyW.A00(123), securedActionValidateChallengeParams.A01));
        arrayListA0t.add(new BasicNameValuePair("challenge_params", securedActionValidateChallengeParams.A00));
        String str = securedActionValidateChallengeParams.A02;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("cuid", str));
        }
        String str2 = securedActionValidateChallengeParams.A03;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("machine_id", str2));
        }
        C864640t c864640t = new C864640t();
        c864640t.A0D = "validate_challenge";
        c864640t.A0E = "POST";
        ECH.A1H(c864640t, "secured_action/validate_challenge", arrayListA0t);
        Map map = securedActionValidateChallengeParams.A04;
        if (map.size() > 0) {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                arrayListA0t2.add(new C864240o(new C46046LoZ((byte[]) entryA13.getValue(), "image/jpeg", AnonymousClass001.A0j(entryA13)), AnonymousClass001.A0j(entryA13)));
            }
            c864640t.A0I = arrayListA0t2;
        }
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return ECL.A0A(c867842a);
    }
}
