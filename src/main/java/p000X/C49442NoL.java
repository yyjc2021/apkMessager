package p000X;

import android.content.Context;
import com.facebook.auth.protocol.messengeraccountlogin.ConfirmedMessengerCredentials;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: X.NoL */
/* loaded from: classes9.dex */
public final class C49442NoL implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "LoginBypassWithMessengerCredentialsMethod";
    public Context A00;
    public N06 A01;
    public C1Ae A02;
    public C273418w A03;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MRs mRs = (MRs) obj;
        HashMap mapA0n = AbstractC44815L6u.A0n(mRs);
        mapA0n.put("format", "json");
        ConfirmedMessengerCredentials confirmedMessengerCredentials = mRs.A00;
        mapA0n.put("account_id", confirmedMessengerCredentials.A02);
        Calendar calendar = confirmedMessengerCredentials.A05;
        if (calendar != null) {
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(calendar.getTime());
            C24750yX.A0C(str);
            mapA0n.put("birthday", str);
        }
        mapA0n.put("device_id", AbstractC44813L6s.A0d(this.A03));
        if (mRs.A02) {
            mapA0n.put("generate_session_cookies", ConstantsKt.CAMERA_ID_BACK);
        }
        String str2 = mRs.A01;
        if (str2 != null) {
            mapA0n.put("machine_id", str2);
        } else {
            mapA0n.put("generate_machine_id", ConstantsKt.CAMERA_ID_BACK);
        }
        mapA0n.put("code", confirmedMessengerCredentials.A01);
        mapA0n.put("account_recovery_id", confirmedMessengerCredentials.A00);
        String str3 = confirmedMessengerCredentials.A03;
        if (str3 != null && str3.length() != 0) {
            mapA0n.put("new_account_recovery_id", str3);
        }
        mapA0n.put("currently_logged_in_userid", ((FbUserSessionImpl) AbstractC93754aD.A0M(this.A00)).A00);
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "loginBypassWithMessengerCredentials");
        c864640tA0G.A0F = "method/user.bypassLoginWithConfirmedMessengerCredentials";
        c864640tA0G.A07(mapA0n);
        return AbstractC44812L6r.A0U(c864640tA0G, C0RG.A01);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        MRs mRs = (MRs) obj;
        C24750yX.A0I(mRs, c867842a);
        c867842a.A03();
        String str = mRs.A00.A04;
        return this.A01.A00(c867842a.A01(), str, AnonymousClass001.A0X(this), mRs.A02);
    }
}
