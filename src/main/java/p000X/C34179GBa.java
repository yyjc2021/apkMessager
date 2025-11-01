package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.GBa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34179GBa {
    public static final NHN A0C = new NHN();
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public ThreadKey A08;
    public ThreadSummary A09;
    public InterfaceC30127E9n A0A;
    public User A0B;

    public final C35533Gtw A00(FbUserSession fbUserSession) {
        Context context;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        GE9 ge9 = (GE9) C273418w.A0D(this.A07);
        ThreadKey threadKey = this.A08;
        EnumC34131dQ enumC34131dQ = ge9.A04(threadKey) ? EnumC34131dQ.A0p : EnumC34131dQ.A14;
        EnumC34141dR enumC34141dR = ((GE9) C273418w.A0D(this.A07)).A04(threadKey) ? EnumC34141dR.A0M : EnumC34141dR.A0U;
        GS9 gs9A00 = GS9.A00();
        if (!ECJ.A1Q(this.A04) || ThreadKey.A0a(this.A08)) {
            context = ((C33853Fww) C273418w.A0D(this.A03)).A00;
            i = 2132034435;
        } else {
            context = ((C33853Fww) C273418w.A0D(this.A03)).A00;
            i = 2132034436;
        }
        gs9A00.A05(C18N.A0t(context, i));
        User user = this.A0B;
        gs9A00.A02 = (user == null || !user.A0D()) ? FND.A1j : ECH.A0Q(this.A06).A0B(fbUserSession, this.A08) ? FND.A1k : FND.A1n;
        GS9.A03(gs9A00, FND.A1j);
        C40321pS c40321pSA0Q = ECH.A0Q(this.A06);
        ThreadKey threadKey2 = this.A08;
        NotificationSetting notificationSettingA02 = c40321pSA0Q.A02(threadKey2);
        boolean zA1H = threadKey2.A1H();
        C40321pS c40321pSA0Q2 = ECH.A0Q(this.A06);
        String strA07 = zA1H ? c40321pSA0Q2.A07(notificationSettingA02.A01(), notificationSettingA02.A00) : c40321pSA0Q2.A06(notificationSettingA02);
        C24750yX.A0C(strA07);
        gs9A00.A0D = strA07;
        gs9A00.A05 = new GL2(null, null, enumC34131dQ, null, null);
        gs9A00.A01 = new ViewOnClickListenerC34508Gag(fbUserSession, this, 48);
        if (ECJ.A1Q(this.A04)) {
            GS9.A02(enumC34141dR, null, gs9A00);
        }
        return new C35533Gtw(gs9A00);
    }
}
