package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NpU implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SmsInviteClickMethod";
    public final C47893Mq3 A00;
    public final C0L4 A01;
    public final C30851Pw A02;

    public NpU() {
        C30851Pw c30851PwA0P = AbstractC44812L6r.A0P();
        C0L4 c0l4A05 = AbstractC44811L6q.A05();
        C47893Mq3 c47893Mq3 = (C47893Mq3) C272118f.A01(131806);
        this.A02 = c30851PwA0P;
        this.A01 = c0l4A05;
        this.A00 = c47893Mq3;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        C46798MQl c46798MQl = (C46798MQl) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("invite_token", c46798MQl.A00));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A02)));
        C47893Mq3 c47893Mq3 = this.A00;
        synchronized (c47893Mq3) {
            if (c47893Mq3.A01 == null) {
                C0M4 c0m4 = c47893Mq3.A00.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28051Cd c28051Cd = AbstractC47474Mij.A00;
                String strBGH = fbSharedPreferencesA0R.BGH(c28051Cd);
                if (strBGH == null) {
                    strBGH = C18O.A0e();
                    C48c c48cA0U = C18P.A0U(c0m4);
                    c48cA0U.CkF(c28051Cd, strBGH);
                    c48cA0U.commit();
                }
                c47893Mq3.A01 = strBGH;
            }
            str = c47893Mq3.A01;
        }
        arrayListA0t.add(new BasicNameValuePair("app_install_id", str));
        arrayListA0t.add(new BasicNameValuePair("is_new_install", Boolean.toString(c46798MQl.A01)));
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d/%s", C18O.A0c(this.A01.AZO()), "messenger_invites");
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "messenger_invites");
        ECH.A1H(c864640tA0G, strLocaleSafe, arrayListA0t);
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return Boolean.valueOf(C0FA.A0L(c867842a.A01(), false));
    }
}
