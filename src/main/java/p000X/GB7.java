package p000X;

import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;

/* loaded from: classes7.dex */
public final class GB7 {
    public final C273418w A01 = AbstractC165607oQ.A0O();
    public final C273418w A02 = C18N.A0L();
    public final C273418w A04 = C273518x.A00(98432);
    public final C273418w A06 = C273318u.A00(98431);
    public final C273418w A03 = C273318u.A00(67724);
    public final C273418w A05 = C273518x.A00(98433);
    public final C273418w A00 = AbstractC93734aB.A0d();

    /* JADX WARN: Removed duplicated region for block: B:111:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult, FbUserSession fbUserSession, MessengerAccountInfo messengerAccountInfo, String str) {
        String str2;
        AuthenticationResult authenticationResult;
        AuthenticationResultImpl authenticationResultImpl;
        String str3;
        boolean zAc7;
        MessengerAccountInfo messengerAccountInfoAX5;
        MessengerAccountInfo messengerAccountInfo2 = messengerAccountInfo;
        C24750yX.A0G(fbUserSession, 0);
        String str4 = accountSwitchingAuthenticationResult.A01;
        if (str4 == null || (messengerAccountInfoAX5 = ((InterfaceC36412HRm) C273418w.A0D(this.A04)).AX5(str4)) == null) {
            if (messengerAccountInfo == null || (str2 = messengerAccountInfo2.A0A) == null || !str2.equals(str4)) {
                C273418w.A06(this.A01).DBI("Unable to retrieve outgoing user", str4);
            }
            authenticationResult = accountSwitchingAuthenticationResult.A00;
            if (authenticationResult != null || (str3 = (authenticationResultImpl = (AuthenticationResultImpl) authenticationResult).A05) == null) {
                throw AnonymousClass001.A0O();
            }
            FacebookCredentials facebookCredentials = authenticationResultImpl.A00;
            boolean zA1S = AnonymousClass001.A1S(facebookCredentials != null ? facebookCredentials.A00 : null);
            ((C56Z) C273418w.A0D(this.A05)).A04(str3);
            C0M4 c0m4 = this.A04.A00;
            if (((InterfaceC36412HRm) c0m4.get()).AX5(str3) == null && !zA1S) {
                ((InterfaceC36412HRm) c0m4.get()).Ctb(new MessengerAccountInfo(MessengerAccountInfo.A0H, null, null, null, null, null, null, str3, 0, -1L, 0L, false, false, false, false, false, false));
            }
            ((InterfaceC36412HRm) c0m4.get()).AFE(fbUserSession);
            C48c c48cA0A = C273418w.A0A(this.A02);
            C0M4 c0m42 = this.A03.A00;
            C48c c48cPutBoolean = c48cA0A.putBoolean(((C30721Ph) c0m42.get()).A01(), true);
            C28051Cd c28051Cd = C23A.A0c;
            C24750yX.A0D(c28051Cd);
            C48c c48cPutBoolean2 = c48cPutBoolean.putBoolean(c28051Cd, AbstractC44809L6o.A00(6).equals(str) || AbstractC44809L6o.A00(10).equals(str) || AbstractC44809L6o.A00(5).equals(str));
            c48cPutBoolean2.CkF(((C30721Ph) c0m42.get()).A00(), str);
            c48cPutBoolean2.commit();
            return;
        }
        messengerAccountInfo2 = messengerAccountInfoAX5;
        String str5 = messengerAccountInfo2.A0A;
        String str6 = messengerAccountInfo2.A05;
        String str7 = messengerAccountInfo2.A07;
        String str8 = messengerAccountInfo2.A09;
        long j = messengerAccountInfo2.A02;
        MessengerAccountType messengerAccountType = messengerAccountInfo2.A03;
        boolean z = messengerAccountInfo2.A0D;
        boolean z2 = messengerAccountInfo2.A0E;
        boolean z3 = messengerAccountInfo2.A0F;
        boolean z4 = messengerAccountInfo2.A0G;
        boolean z5 = messengerAccountInfo2.A0C;
        boolean z6 = messengerAccountInfo2.A0B;
        String str9 = messengerAccountInfo2.A06;
        int i = messengerAccountInfo2.A00;
        String str10 = messengerAccountInfo2.A04;
        String str11 = messengerAccountInfo2.A08;
        C0M4 c0m43 = this.A00.A00;
        long jA0F = C18P.A0F(c0m43);
        String str12 = accountSwitchingAuthenticationResult.A02;
        if (str12 != null) {
            str8 = str12;
        }
        String str13 = messengerAccountInfo2.A0A;
        if (str13 != null) {
            C0M4 c0m44 = this.A06.A00;
            C85343yH c85343yH = (C85343yH) c0m44.get();
            C85343yH.A00(c85343yH);
            C28051Cd c28051Cd2 = C30721Ph.A08;
            C28051Cd c28051CdA0K = C18O.A0K(c28051Cd2, str13);
            synchronized (c85343yH) {
                zAc7 = C85343yH.A00(c85343yH).Ac7(c28051CdA0K, false);
            }
            if (zAc7) {
                ((InterfaceC36412HRm) C273418w.A0D(this.A04)).Co6(str13);
                C85343yH c85343yH2 = (C85343yH) c0m44.get();
                C85343yH.A00(c85343yH2);
                C28051Cd c28051CdA0K2 = C18O.A0K(c28051Cd2, str13);
                synchronized (c85343yH2) {
                    C48c c48cEdit = C85343yH.A00(c85343yH2).edit();
                    c48cEdit.Cph(c28051CdA0K2);
                    c48cEdit.commitImmediately();
                }
                C85343yH c85343yH3 = (C85343yH) c0m44.get();
                long jA0F2 = C18P.A0F(c0m43);
                C85343yH.A00(c85343yH3);
                C28051Cd c28051CdA0K3 = C18O.A0K(C30721Ph.A0F, str13);
                synchronized (c85343yH3) {
                    C48c c48cEdit2 = C85343yH.A00(c85343yH3).edit();
                    c48cEdit2.CkB(c28051CdA0K3, jA0F2);
                    c48cEdit2.commit();
                }
            } else {
                ((InterfaceC36412HRm) C273418w.A0D(this.A04)).Ctb(new MessengerAccountInfo(messengerAccountType, str10, str6, str9, str7, str11, str8, str5, i, jA0F, j, z6, z5, z, z2, z3, z4));
            }
        }
        authenticationResult = accountSwitchingAuthenticationResult.A00;
        if (authenticationResult != null) {
        }
        throw AnonymousClass001.A0O();
    }
}
