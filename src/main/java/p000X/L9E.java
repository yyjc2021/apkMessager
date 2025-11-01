package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* loaded from: classes9.dex */
public final class L9E implements MailboxCallback {

    /* renamed from: $t */
    public final int f2663$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    @NeverInline
    public L9E(Object obj, Object obj2, String str, int i, long j) {
        this.f2663$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
        this.A03 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f2663$t == 0) {
            AccountSession accountSession = (AccountSession) obj;
            String str = (String) C2S9.A00.A00(60);
            NotificationScope notificationScopeA01 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C44816L6x(str, this, 13), str, 1);
            ((MailboxFutureImpl) this.A02).setNotification(str, notificationScopeA01);
            MailboxCoreJNI.dispatchVIIJOOOOO(6, 0, 0, this.A00, accountSession, this.A03, null, null, notificationScopeA01);
            return;
        }
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e == null || C18N.A04(ecsA0e) <= 0) {
            return;
        }
        int iA04 = C18N.A04(ecsA0e);
        for (int i = 0; i < iA04; i++) {
            int integer = ecsA0e.mResultSet.getInteger(i, 1);
            String string = ecsA0e.mResultSet.getString(i, 23);
            int integer2 = ecsA0e.mResultSet.getInteger(i, 2);
            C23Q c23q = (C23Q) this.A02;
            C48262MyE c48262MyE = (C48262MyE) C273418w.A0D(c23q.A01);
            FbUserSession fbUserSession = c23q.A00;
            long j = this.A00;
            String str2 = this.A03;
            Map map = (Map) this.A01;
            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(231)), 198);
            if (C0JZ.A00(c56332fOA0I)) {
                c56332fOA0I.A0B("promotion_id", Long.valueOf(j));
                c56332fOA0I.A0B("context_surface_id", C18N.A0l(integer));
                c56332fOA0I.A0C("instance_log_data", string);
                c56332fOA0I.A00.A6Z("extra_client_data", map);
                c56332fOA0I.Beo();
            }
            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession, 65707);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new NsL(mailboxFutureImplA04, mailboxFeature, integer, integer2, 2, 0, j), false);
            C0M4 c0m4 = c48262MyE.A00.A00;
            long jA0F = C18P.A0F(c0m4);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new C28288DTi(mailboxFeature, mailboxFutureImplA042, 0, 1, j, jA0F), false);
            if (str2 != null) {
                PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", C18M.A00(122));
                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                long jA0F2 = C18P.A0F(c0m4);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P3);
                C18P.A1A(mailboxFutureImplA043, interfaceExecutorC879147rA0P3, new NsU(mailboxFeature, privacyContextNewPrivacyContextNative, mailboxFutureImplA043, str2, 0, 1, j, jA0F2), false);
            }
        }
    }
}
