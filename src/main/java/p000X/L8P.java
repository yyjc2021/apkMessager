package p000X;

import com.facebook.auth.credentials.CBLFacebookCredentials;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L8P implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SetCloudNonceMethod";
    public InterfaceC12750aj A00;
    public final C0L4 A01;
    public final C30851Pw A02;

    public L8P() {
        C0L4 c0l4A05 = AbstractC44811L6q.A05();
        C44818L6z c44818L6z = new C44818L6z(this, 6);
        C30851Pw c30851PwA0P = AbstractC44812L6r.A0P();
        this.A01 = c0l4A05;
        this.A00 = c44818L6z;
        this.A02 = c30851PwA0P;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        L8Q l8q = (L8Q) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("new_app_id", this.A01.AZO()));
        String str = l8q.A01;
        arrayListA0t.add(str != null ? new BasicNameValuePair("machine_id", str) : new BasicNameValuePair("generate_machine_id", ConstantsKt.CAMERA_ID_BACK));
        arrayListA0t.add(new BasicNameValuePair("pin", l8q.A03));
        arrayListA0t.add(new BasicNameValuePair("nonce_to_keep", l8q.A02));
        String strA0j = AbstractC44810L6p.A0j(this.A02);
        String string = Long.toString(AnonymousClass001.A06());
        arrayListA0t.add(new BasicNameValuePair("device_id", strA0j));
        arrayListA0t.add(new BasicNameValuePair("client_action_time", string));
        arrayListA0t.add(new BasicNameValuePair("flow", l8q.A00));
        String strA0k = l8q.A04;
        if (strA0k == null) {
            strA0k = AbstractC44811L6q.A0k(this.A00);
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("/%d/cblsetnonce", C18O.A0c(strA0k));
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "set_fb_cloud_based_login_nonce");
        return AbstractC44813L6s.A0E(c864640tA0G, strLocaleSafe, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        String strA0r = AbstractC93754aD.A0r(abstractC38141kxA01, "id");
        int iA02 = C0FA.A02(abstractC38141kxA01.A0G("time"), 0);
        String strA0J = C0FA.A0J(abstractC38141kxA01.A0G("name"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA01, "full_name", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA01, "username", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA01, "nonce", null);
        boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA01, "is_pin_set", false);
        boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kxA01, "is_primary_test_user", false);
        InterfaceC12750aj interfaceC12750aj = this.A00;
        String strA06 = interfaceC12750aj.get() != null ? ((User) interfaceC12750aj.get()).A06() : null;
        CBLFacebookCredentials cBLFacebookCredentials = new CBLFacebookCredentials();
        cBLFacebookCredentials.mUserId = strA0r;
        cBLFacebookCredentials.mTime = iA02;
        cBLFacebookCredentials.mName = strA0J;
        cBLFacebookCredentials.mFullName = strA0q;
        cBLFacebookCredentials.mUsername = strA0q2;
        cBLFacebookCredentials.mPicUrl = strA06;
        cBLFacebookCredentials.mNonce = strA0q3;
        cBLFacebookCredentials.mIsPinSet = Boolean.valueOf(zA1T);
        cBLFacebookCredentials.mAlternativeAccessToken = null;
        cBLFacebookCredentials.mLopNonce = null;
        cBLFacebookCredentials.mIsPrimaryTestUser = Boolean.valueOf(zA1T2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cBLFacebookCredentials;
    }
}
