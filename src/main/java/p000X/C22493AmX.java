package p000X;

import com.facebook.advancedcryptotransportmedia.mca.MailboxAdvancedCryptoTransportMediaJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.scheduledbreaks.ScheduledBreaksMailboxLifecycleListener;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.AmX */
/* loaded from: classes6.dex */
public final class C22493AmX implements MailboxCallback {

    /* renamed from: $t */
    public final int f949$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public C22493AmX(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f949$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NativeHolder nativeHolder;
        MailboxObservableImpl mailboxObservableImpl;
        Object obj2;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        C1070751e c1070751e;
        int iA00;
        int i;
        switch (this.f949$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String str = (String) C1290766h.A00.A00(2);
                NotificationScope notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C56243Rys(str, this, 10), str);
                ((MailboxFutureImpl) this.A02).setNotification(str, notificationScopeA00);
                MailboxAdvancedCryptoTransportMediaJNI.dispatchVOOOZ(0, accountSession, this.A01, notificationScopeA00, this.A03);
                return;
            case 1:
                nativeHolder = (NativeHolder) MailboxCommunityJNI.dispatchOIOOZ(2, 4, obj, C22388Ako.A00(this, 18), this.A03);
                mailboxObservableImpl = (MailboxObservableImpl) this.A01;
                obj2 = this.A02;
                break;
            case 2:
                nativeHolder = (NativeHolder) MailboxCommunityJNI.dispatchOOOOZ(22, obj, null, C22388Ako.A00(this, 22), this.A03);
                mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                obj2 = this.A01;
                break;
            case 3:
                C46749MOd c46749MOd = (C46749MOd) obj;
                C24750yX.A0G(c46749MOd, 0);
                boolean z2 = c46749MOd.A00;
                C124325tI c124325tI = (C124325tI) this.A02;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                boolean z3 = this.A03;
                InterfaceC30077E7o interfaceC30077E7o = (InterfaceC30077E7o) this.A00;
                if (z2) {
                    String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                    if (AbstractC10760Rg.A0Z("should_present_security_alert/", str2) != null) {
                        C06F c06fAQD = c124325tI.A00.AQD();
                        c06fAQD.A0C(AbstractC10760Rg.A0Z("should_present_security_alert/", str2), z3);
                        c06fAQD.A05();
                        C25704C6b c25704C6b = ((DON) interfaceC30077E7o).A00;
                        c25704C6b.A04 = z3;
                        C1CI c1ci = c25704C6b.A01;
                        if (c1ci == null) {
                            C24750yX.A0O("threadUtil");
                            throw C0RU.createAndThrow();
                        }
                        c1ci.A06(new RunnableC28616Ddr(c25704C6b));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                C46749MOd c46749MOd2 = (C46749MOd) obj;
                C24750yX.A0G(c46749MOd2, 0);
                boolean z4 = c46749MOd2.A00;
                C124325tI c124325tI2 = (C124325tI) this.A02;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                boolean z5 = this.A03;
                InterfaceC30077E7o interfaceC30077E7o2 = (InterfaceC30077E7o) this.A00;
                if (z4) {
                    String str3 = ((FbUserSessionImpl) fbUserSession2).A00;
                    if (AbstractC10760Rg.A0Z("should_present_peer_device_change_security_alert/", str3) != null) {
                        C06F c06fAQD2 = c124325tI2.A00.AQD();
                        c06fAQD2.A0C(AbstractC10760Rg.A0Z("should_present_peer_device_change_security_alert/", str3), z5);
                        c06fAQD2.A05();
                        interfaceC30077E7o2.D2i(z5);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
                if (ecsA0n == null) {
                    C48c c48cA0A = C273418w.A0A((C273418w) this.A00);
                    c48cA0A.Co4(((C25A) AbstractC165617oR.A0o(this.A01)).A01());
                    c48cA0A.commit();
                    return;
                }
                long jA0A = AbstractC22358AkJ.A0A(ecsA0n, 0);
                long j = ecsA0n.mResultSet.getLong(0, 2);
                String strA0p = AbstractC22357AkI.A0p(ecsA0n, 0);
                C48c c48cA0A2 = C273418w.A0A((C273418w) this.A00);
                C0M4 c0m4 = ((C273418w) this.A01).A00;
                c48cA0A2.CkB(((C25A) c0m4.get()).A03(), jA0A);
                c48cA0A2.CkB(((C25A) c0m4.get()).A00(), j);
                c48cA0A2.CkF(((C25A) c0m4.get()).A01(), strA0p);
                c48cA0A2.commit();
                if (this.A03) {
                    ScheduledBreaksMailboxLifecycleListener scheduledBreaksMailboxLifecycleListener = (ScheduledBreaksMailboxLifecycleListener) this.A02;
                    C24750yX.A0K(((ScheduledExecutorService) C272118f.A01(16431)).scheduleAtFixedRate(new RunnableC21635AUh(AbstractC29061Hl.A02(scheduledBreaksMailboxLifecycleListener.A01, 67935), scheduledBreaksMailboxLifecycleListener, new C0BN(), new C0BN()), 0L, 10L, TimeUnit.SECONDS), AbstractC165597oP.A00(660));
                    return;
                }
                return;
            default:
                Number number = (Number) ((MailboxNullable) obj).value;
                if (number != null) {
                    long jLongValue = number.longValue();
                    if (jLongValue > 0) {
                        D3Q d3q = (D3Q) this.A02;
                        C31761EsB c31761EsB = (C31761EsB) this.A01;
                        boolean z6 = this.A03;
                        Object obj3 = this.A00;
                        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(d3q.A04);
                        String str4 = c31761EsB.A05;
                        PrivacyContext privacyContext = d3q.A05;
                        if (z6) {
                            L7P l7p = new L7P(obj3, d3q, 11);
                            z = false;
                            interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                            c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                            iA00 = AbstractC62092re.A00(l7p, c1070751e, "runTamClientContactRestrict");
                            i = 4;
                        } else {
                            L7P l7p2 = new L7P(obj3, d3q, 12);
                            z = false;
                            interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                            c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                            iA00 = AbstractC62092re.A00(l7p2, c1070751e, "runTamClientContactUnrestrict");
                            i = 5;
                        }
                        C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C59055ThU(mailboxFeatureA0Z, privacyContext, c1070751e, str4, iA00, i, jLongValue), z), iA00);
                        return;
                    }
                }
                D3Q.A00((OTz) this.A00, (D3Q) this.A02, (C31761EsB) this.A01, this.A03);
                return;
        }
        AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) obj2;
        abstractC89134Dp.A01(nativeHolder);
        mailboxObservableImpl.setResult(abstractC89134Dp);
    }
}
