package p000X;

import com.facebook.push.fbpushtoken.RegisterPushTokenResult;
import com.facebook.push.fbpushtokencommon.RegisterPushTokenParams;
import com.facebook.push.fbpushtokencommon.ZRParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L9H implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GraphUserRegisterPushTokensMethod";
    public final C0M4 A00 = AbstractC93744aC.A0H();

    @NeverInline
    public L9H() {
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        String str2;
        String str3;
        RegisterPushTokenParams registerPushTokenParams = (RegisterPushTokenParams) obj;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        String str4 = registerPushTokenParams.A0J;
        if (str4.length() > 0) {
            c2l6A0w.A0r("url", str4);
        }
        String str5 = registerPushTokenParams.A0I;
        C24750yX.A0G(str5, 1);
        c2l6A0w.A0r("token", str5);
        String str6 = registerPushTokenParams.A0B;
        C24750yX.A0G(str6, 1);
        c2l6A0w.A0r("device_id", str6);
        String str7 = registerPushTokenParams.A0E;
        if (str7.length() > 0) {
            c2l6A0w.A0r("family_device_id", str7);
        }
        String str8 = registerPushTokenParams.A0A;
        if (str8 != null && str8.length() != 0) {
            c2l6A0w.A0r("app_version", str8);
        }
        c2l6A0w.A0n("sub_type", registerPushTokenParams.A03);
        String str9 = registerPushTokenParams.A0D;
        if (str9 != null && str9.length() != 0 && (str3 = registerPushTokenParams.A0C) != null && str3.length() != 0) {
            C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w2.A0r("key", str9);
            c2l6A0w2.A0o("key_id", registerPushTokenParams.A06);
            c2l6A0w2.A0r("algorithm", str3);
            c2l6A0w.A0i(c2l6A0w2, "encryption");
        }
        String str10 = registerPushTokenParams.A0F;
        if (str10 != null && str10.length() != 0 && (str = registerPushTokenParams.A0H) != null && str.length() != 0 && (str2 = registerPushTokenParams.A0G) != null && str2.length() != 0) {
            C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w3.A0r("hpke_ciphersuite", str10);
            c2l6A0w3.A0r("hpke_pubkey", str);
            c2l6A0w3.A0r("hpke_keystore_id", str2);
            c2l6A0w.A0i(c2l6A0w3, "hpke_params");
        }
        C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w4.A0n("android_build", registerPushTokenParams.A00);
        c2l6A0w4.A0n("android_setting_mask", registerPushTokenParams.A02);
        c2l6A0w4.A0o("orca_muted_until_ms", registerPushTokenParams.A07);
        c2l6A0w4.A0n("sys_notif", registerPushTokenParams.A04);
        int i = registerPushTokenParams.A01;
        if (i > -1) {
            c2l6A0w4.A0n("messaging_channel_mask", i);
        }
        long j = registerPushTokenParams.A05;
        if (j > 0) {
            c2l6A0w4.A0o("additional_profile_id", j);
        }
        c2l6A0w.A0i(c2l6A0w4, "extra_data");
        ZRParams zRParams = registerPushTokenParams.A08;
        if (zRParams != null) {
            C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w5.A0n(AbstractC93724aA.A00(1739), zRParams.A03 ? 1 : 0);
            c2l6A0w5.A0r(AbstractC93724aA.A00(1737), zRParams.A01);
            c2l6A0w5.A0r(AbstractC93724aA.A00(1738), zRParams.A02);
            c2l6A0w5.A0r(AbstractC93724aA.A00(1736), zRParams.A00);
            c2l6A0w.A0i(c2l6A0w5, "zr_params");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("return_structure", ConstantsKt.CAMERA_ID_BACK));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("protocol_params", c2l6A0w.toString()), arrayListA0t);
        ECF.A1P(c864640tA0M, "registerPush");
        ECH.A1H(c864640tA0M, "me/register_push_tokens", arrayListA0t);
        Long l = registerPushTokenParams.A09;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                c864640tA0M.A00 = jLongValue;
            }
        }
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        boolean zA0L = C0FA.A0L(abstractC38141kxA01.A0G("success"), false);
        boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA01, "previously_disabled", false);
        int iA02 = AbstractC93744aC.A02(abstractC38141kxA01, "disabled_source", 0);
        RegisterPushTokenResult registerPushTokenResult = new RegisterPushTokenResult(EnumC94414bQ.A06, C18P.A0D(this.A00));
        registerPushTokenResult.A02 = zA0L;
        registerPushTokenResult.A01 = zA1T;
        registerPushTokenResult.A00 = iA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return registerPushTokenResult;
    }
}
