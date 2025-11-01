package p000X;

import android.os.Bundle;
import android.os.PowerManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.instagram.common.notifications.push.intf.PushChannelType;

/* loaded from: classes9.dex */
public final class OG1 implements Runnable {
    public static final String __redex_internal_original_name = "FacebookPushServerRegistrar$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ PowerManager.WakeLock A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC50466OUd A03;
    public final /* synthetic */ EnumC32161Yh A04;
    public final /* synthetic */ C5JA A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public OG1(Bundle bundle, PowerManager.WakeLock wakeLock, FbUserSession fbUserSession, InterfaceC50466OUd interfaceC50466OUd, EnumC32161Yh enumC32161Yh, C5JA c5ja, String str, String str2) {
        this.A05 = c5ja;
        this.A02 = fbUserSession;
        this.A07 = str;
        this.A04 = enumC32161Yh;
        this.A06 = str2;
        this.A00 = bundle;
        this.A03 = interfaceC50466OUd;
        this.A01 = wakeLock;
    }

    @Override // java.lang.Runnable
    public void run() {
        FbUserSession fbUserSession = this.A02;
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        String str = this.A07;
        PushChannelType pushChannelTypeA01 = C5JA.A01(this.A04);
        EnumC56826SXo enumC56826SXo = EnumC56826SXo.FB;
        AbstractC93764aE.A13(interfaceC12540aGA0K, str, pushChannelTypeA01);
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0K, "client_registration_request_sent");
        if (c62112rgA0A.isSampled()) {
            NHQ.A00(enumC56826SXo, c62112rgA0A, pushChannelTypeA01, str);
            c62112rgA0A.Beo();
        }
        C5JA c5ja = this.A05;
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(this.A00, fbUserSession, CallerContext.A0B(AbstractC93724aA.A00(20)), (BlueServiceOperationFactory) c5ja.A03.get(), this.A06, 1261110931), true);
        C1E6.A0C(c5ja.A05, LFk.A00(this, 40), c1ezA00);
    }
}
