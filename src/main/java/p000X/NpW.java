package p000X;

import com.facebook.auth.credentials.WorkUserSwitchCredentials;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NpW implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "WorkAccountSwitchMethod";
    public final N06 A01 = AbstractC44812L6r.A0J();
    public final C48340Mzb A02 = AbstractC44812L6r.A0R();
    public final C0M4 A03 = AbstractC44811L6q.A0F();
    public final C99164kC A00 = AbstractC44812L6r.A0I(AbstractC272018e.A00());

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        C46827MRr c46827MRr = (C46827MRr) obj;
        WorkUserSwitchCredentials workUserSwitchCredentials = c46827MRr.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("meta_inf_fbmeta", AbstractC44811L6q.A0W(this.A00)));
        arrayListA0t.add(new BasicNameValuePair("adid", this.A02.A00()));
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A03)));
        arrayListA0t.add(new BasicNameValuePair("email", "X"));
        arrayListA0t.add(new BasicNameValuePair("password", "X"));
        arrayListA0t.add(new BasicNameValuePair("family_device_id", "X"));
        arrayListA0t.add(new BasicNameValuePair("credentials_type", "personal_to_work_switch"));
        arrayListA0t.add(new BasicNameValuePair("community_id", workUserSwitchCredentials.A01));
        arrayListA0t.add(new BasicNameValuePair("access_token", workUserSwitchCredentials.A00));
        String str2 = ConstantsKt.CAMERA_ID_BACK;
        arrayListA0t.add(new BasicNameValuePair("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK));
        String str3 = c46827MRr.A01;
        if (str3 != null) {
            str = "machine_id";
            str2 = str3;
        } else {
            str = "generate_machine_id";
        }
        return AbstractC44813L6s.A0E(AbstractC44813L6s.A0F(new BasicNameValuePair(str, str2), arrayListA0t), "method/auth.login", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C46827MRr c46827MRr = (C46827MRr) obj;
        c867842a.A03();
        String str = c46827MRr.A00.A02;
        return this.A01.A00(c867842a.A01(), str, AnonymousClass001.A0X(this), c46827MRr.A02);
    }
}
