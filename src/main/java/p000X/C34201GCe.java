package p000X;

import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;

/* renamed from: X.GCe */
/* loaded from: classes7.dex */
public final class C34201GCe {
    public final C0M4 A00 = AbstractC93744aC.A0H();
    public final C0M4 A02 = C271818c.A00(98432);
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C56Z A03 = (C56Z) C272118f.A01(98433);

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult) {
        boolean z;
        AuthenticationResult authenticationResult = accountSwitchingAuthenticationResult.A00;
        AnonymousClass066.A00(authenticationResult);
        AuthenticationResultImpl authenticationResultImpl = (AuthenticationResultImpl) authenticationResult;
        String str = authenticationResultImpl.A05;
        String str2 = accountSwitchingAuthenticationResult.A01;
        if (str2 != null) {
            C0M4 c0m4 = this.A02;
            MessengerAccountInfo messengerAccountInfoAX5 = ((InterfaceC36412HRm) c0m4.get()).AX5(str2);
            if (messengerAccountInfoAX5 != null) {
                String str3 = messengerAccountInfoAX5.A0A;
                String str4 = messengerAccountInfoAX5.A05;
                String str5 = messengerAccountInfoAX5.A07;
                String str6 = messengerAccountInfoAX5.A09;
                long j = messengerAccountInfoAX5.A02;
                MessengerAccountType messengerAccountType = messengerAccountInfoAX5.A03;
                boolean z2 = messengerAccountInfoAX5.A0D;
                boolean z3 = messengerAccountInfoAX5.A0E;
                boolean z4 = messengerAccountInfoAX5.A0F;
                boolean z5 = messengerAccountInfoAX5.A0G;
                boolean z6 = messengerAccountInfoAX5.A0C;
                boolean z7 = messengerAccountInfoAX5.A0B;
                String str7 = messengerAccountInfoAX5.A06;
                int i = messengerAccountInfoAX5.A00;
                String str8 = messengerAccountInfoAX5.A04;
                String str9 = messengerAccountInfoAX5.A08;
                long jA0D = C18P.A0D(this.A00);
                String str10 = accountSwitchingAuthenticationResult.A02;
                if (str10 != null) {
                    str6 = str10;
                }
                ((InterfaceC36412HRm) c0m4.get()).Ctb(new MessengerAccountInfo(messengerAccountType, str8, str4, str7, str5, str9, str6, str3, i, jA0D, j, z7, z6, z2, z3, z4, z5));
            }
        }
        this.A03.A04(str);
        FacebookCredentials facebookCredentials = authenticationResultImpl.A00;
        if (facebookCredentials != null) {
            z = facebookCredentials.A00 != null;
        }
        C0M4 c0m42 = this.A02;
        if (((InterfaceC36412HRm) c0m42.get()).AX5(str) != null || z) {
            return;
        }
        ((InterfaceC36412HRm) c0m42.get()).Ctb(new MessengerAccountInfo(MessengerAccountInfo.A0H, null, null, null, null, null, null, str, 0, -1L, 0L, false, false, false, false, false, false));
    }

    public void A01(boolean z) {
        C18N.A1I(C18P.A0V(this.A01), C30721Ph.A03, z);
    }
}
