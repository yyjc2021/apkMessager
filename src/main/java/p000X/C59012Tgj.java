package p000X;

import com.facebook.messengerencryptedbackups.mca.MailboxMessengerEncryptedBackupsJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.Tgj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59012Tgj implements MailboxCallback {

    /* renamed from: $t */
    public final int f3379$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C59012Tgj(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3379$t = i;
        this.A03 = obj4;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String string;
        Object obj2;
        switch (this.f3379$t) {
            case 0:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, false, 0, 1, AbstractC56224RyX.A0Z(CBS.A00, mailbox, this.A03), null, "MCAMailboxCuckoo", "UpdateAllowedThirdPartyIntegrators", C56231Ryf.A00(this, 114));
                break;
            case 1:
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 116);
                L7B l7b = CBS.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 1, "MCAMailboxCuckoo", "CUKClientThreadInsertOptimistic", c56231RyfA00);
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                SK4 sk4 = (SK4) mailboxNullable.value;
                if (sk4 != null) {
                    if (C18N.A04(sk4) == 0) {
                        TSA tsa = ((TAv) this.A00).A00;
                        if (tsa.A08 != null) {
                            TSA.A00(tsa);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    boolean z = sk4.mResultSet.getBoolean(0, 7);
                    int iA04 = C18N.A04(sk4);
                    for (int i = 0; i < iA04; i++) {
                        C37781kC c37781kC = (C37781kC) this.A01;
                        long j = sk4.mResultSet.getLong(i, 0);
                        long j2 = sk4.mResultSet.getLong(i, 1);
                        C59047ThM c59047ThM = new C59047ThM((SeI) this.A03, (TAv) this.A00, sk4, (List) this.A02, linkedHashMap, i, z);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
                        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
                        int iA00 = AbstractC62092re.A00(c59047ThM, c1070751e, "loadTamPollVotersList");
                        C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new C28288DTi(c1070751e, c37781kC, iA00, 2, j, j2), false), iA00);
                    }
                    break;
                }
                break;
            case 3:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C0Ma c0Ma = (C0Ma) this.A00;
                C24750yX.A0F(c0Ma);
                if (mailboxNullable2 == null || (obj2 = mailboxNullable2.value) == null || (string = obj2.toString()) == null) {
                    string = "-1";
                }
                EnumC56823SXl enumC56823SXl = (EnumC56823SXl) this.A01;
                EnumC77263iL enumC77263iL = (EnumC77263iL) this.A02;
                S9K s9k = new S9K();
                s9k.A07("thread_id", string);
                AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iL, c0Ma, s9k);
                break;
            default:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C56581SIv.A00, 2);
                NotificationScope notificationScopeA01 = C56233Ryh.A01((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 26, AbstractC56224RyX.A05());
                ECF.A1U(notificationScopeA01, this.A01, strA1G);
                MailboxMessengerEncryptedBackupsJNI.dispatchVOOOO(2, accountSession, this.A02, this.A03, notificationScopeA01);
                break;
        }
    }
}
