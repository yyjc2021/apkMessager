package p000X;

import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessagesJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;

/* loaded from: classes11.dex */
public final class Th4 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3388$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public Th4(int i, int i2, long j, Object obj, Object obj2, Object obj3) {
        this.f3388$t = i2;
        this.A02 = obj;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C56231Ryf c56231RyfA00;
        PrivacyContext privacyContext;
        String strA00;
        String str;
        int i2;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        Object objA0R;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str2;
        String str3;
        int i3;
        int i4;
        switch (this.f3388$t) {
            case 0:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C52742Wq.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 81);
                privacyContext = null;
                strA00 = "MCAMailboxCommunity";
                str = "UpdateMemberRequestApprovalSetting";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, strA00, str, c56231RyfA00);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C56578SIs.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 134);
                privacyContext = null;
                strA00 = "MCAMailboxGraph";
                str = "AcceptFriendRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, strA00, str, c56231RyfA00);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C56578SIs.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 135);
                privacyContext = null;
                strA00 = "MCAMailboxGraph";
                str = "CancelFriendRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, strA00, str, c56231RyfA00);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C56578SIs.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 136);
                privacyContext = null;
                strA00 = "MCAMailboxGraph";
                str = "RejectFriendRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, strA00, str, c56231RyfA00);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                notificationScopeA0Z = AbstractC56224RyX.A0Z(C56578SIs.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                c56231RyfA00 = C56231Ryf.A00(this, 137);
                privacyContext = null;
                strA00 = "MCAMailboxGraph";
                str = "SendFriendRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, strA00, str, c56231RyfA00);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                privacyContext = (PrivacyContext) this.A04;
                c56231RyfA00 = C56231Ryf.A00(this, 138);
                notificationScopeA0Z = null;
                strA00 = ECE.A00(323);
                str = "OptimisticSetGroupInviteLinksMode";
                i2 = 1;
                L7B l7b = F87.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, privacyContext, strA00, str, c56231RyfA00);
                break;
            case 6:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 143);
                str2 = "MCAMailboxInbox";
                str3 = "GetThreadUnreadMessages";
                i3 = 0;
                i4 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, i3, i4, str2, str3, dbConnectionResolutionCallbackA00);
                break;
            case 7:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                objA0R = AbstractC165617oR.A0R();
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 23);
                str2 = "MCAMailboxMessageList";
                str3 = "TempMessageAttachmentListInterventionsForMediaIds";
                i3 = 0;
                i4 = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, i3, i4, str2, str3, dbConnectionResolutionCallbackA00);
                break;
            case 8:
                NativeHolder nativeHolder = (NativeHolder) MailboxMSGOrcaPinnedMessagesJNI.dispatchOIJOOZ(0, this.A00, this.A01, obj, new C56244Ryt(this, 20), false);
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) this.A03;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A04;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            case 9:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A04;
                i3 = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 114);
                str2 = "MCAMailboxShim";
                str3 = "SHIMClientThreadUpdateEphemeralSettingsWithSavedSettings";
                i4 = 1;
                L7B l7b2 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, i3, i4, str2, str3, dbConnectionResolutionCallbackA00);
                break;
            case 10:
                mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 154);
                str2 = "MCAMailboxTam";
                str3 = "TamClientRequestParticipantsAdd";
                i4 = 1;
                L7B l7b3 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, i3, i4, str2, str3, dbConnectionResolutionCallbackA00);
                break;
            default:
                mailbox2 = (Mailbox) obj;
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                i3 = 0;
                objA0R = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 155);
                str2 = "MCAMailboxTam";
                str3 = "TamClientRequestParticipantsRemove";
                i4 = 1;
                L7B l7b32 = C37781kC.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, objA0R, i3, i4, str2, str3, dbConnectionResolutionCallbackA00);
                break;
        }
    }
}
