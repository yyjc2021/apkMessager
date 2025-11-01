package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.Gwo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35639Gwo implements MailboxCallback {

    /* renamed from: $t */
    public final int f1958$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C35639Gwo(int i, Object obj, Object obj2, boolean z) {
        this.f1958$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01db  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCompletion(Object obj) {
        ECS ecs;
        boolean z;
        boolean z2;
        String string;
        String str;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z3;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str2;
        String str3;
        int i2;
        switch (this.f1958$t) {
            case 0:
                C131226Fj c131226Fj = (C131226Fj) this.A00;
                boolean z4 = this.A02;
                if (!AnonymousClass001.A1U(obj)) {
                    throw new C36176HHp("Run query failed: story badging mode update");
                }
                C62112rg c62112rgA0A = C18O.A0A(((G89) c131226Fj.A04.get()).A00, "badging_controls");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "badging_controls_toggle_saved");
                    c62112rgA0A.A7f("new_value", z4 ? "enabled" : "disabled");
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                AbstractC22352AkD.A1R(this.A00);
                C30237EEj c30237EEj = (C30237EEj) this.A01;
                String str4 = c30237EEj.A0P;
                if (str4 == null || str4.length() == 0) {
                    return;
                }
                boolean z5 = this.A02;
                Object obj2 = mailboxNullable.value;
                if (obj2 != null) {
                    ECS ecs2 = (ECS) obj2;
                    if (C24750yX.areEqual(ecs2 != null ? ecs2.mResultSet.getString(0, 0) : null, c30237EEj.A0P) && (ecs = (ECS) mailboxNullable.value) != null && ecs.mResultSet.getInteger(0, 1) == 2) {
                        GIR gir = c30237EEj.A0H;
                        if (gir != null) {
                            ECS ecs3 = (ECS) mailboxNullable.value;
                            if (z5) {
                                string = ecs3 != null ? ecs3.mResultSet.getString(0, 0) : null;
                                str = "issue_server_query_end_cached";
                            } else {
                                string = ecs3 != null ? ecs3.mResultSet.getString(0, 0) : null;
                                str = "issue_server_query_end";
                            }
                            GIR.A00(gir, string, str, (short) 2);
                        }
                        C273418w.A0G(c30237EEj.A0D);
                        ECS ecs4 = (ECS) mailboxNullable.value;
                        if (ecs4 != null) {
                            ecs4.mResultSet.getString(0, 0);
                        }
                        ECS ecs5 = (ECS) mailboxNullable.value;
                        if (ecs5 != null) {
                            ecs5.mResultSet.getInteger(0, 1);
                        }
                        ECS ecs6 = (ECS) mailboxNullable.value;
                        if (ecs6 != null) {
                            ecs6.mResultSet.getInteger(0, 2);
                        }
                        ECS ecs7 = (ECS) mailboxNullable.value;
                        if (ecs7 != null && ECS.A00(ecs7, 0, 1) == 3) {
                            HPM hpm = c30237EEj.A0L;
                            if (hpm != null) {
                                hpm.C4G();
                                return;
                            }
                            return;
                        }
                        C32831Fcy c32831Fcy = c30237EEj.A0M;
                        if (c32831Fcy == null) {
                            C24750yX.A0O("param");
                            throw C0RU.createAndThrow();
                        }
                        C31768EsK c31768EsK = c30237EEj.A0G;
                        ECS ecs8 = (ECS) mailboxNullable.value;
                        if (ecs8 != null) {
                            z = ECS.A00(ecs8, 0, 1) == 2;
                        }
                        ECS ecs9 = (ECS) mailboxNullable.value;
                        if (ecs9 != null) {
                            z2 = ECS.A00(ecs9, 0, 2) == 2;
                        }
                        C30237EEj.A05(c31768EsK, c30237EEj, c32831Fcy, true, z, z2, z5);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 140);
                str2 = "MCAMailboxPushNotifications";
                str3 = "OptimisticallyUpdateBroadcastChannelInvitationNotificationsEnabled";
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 141);
                str2 = "MCAMailboxPushNotifications";
                str3 = "OptimisticallyUpdateCCNotificationsEnabled";
                break;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 142);
                str2 = "MCAMailboxPushNotifications";
                str3 = "OptimisticallyUpdateCMChannelInvitationNotifEnabled";
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 143);
                str2 = "MCAMailboxPushNotifications";
                str3 = "OptimisticallyUpdateCMPromotionalChannelNotifEnabled";
                break;
            case 6:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 144);
                str2 = "MCAMailboxPushNotifications";
                str3 = "OptimisticallyUpdateCommunityChatInvitationNotificationsEnabled";
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 145);
                str2 = "MCAMailboxPushNotifications";
                str3 = "OptimisticallyUpdateFBFriendRequestNotifEnabled";
                break;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 147);
                str2 = "MCAMailboxPushNotifications";
                str3 = "OptimisticallyUpdateNotesNotifEnabled";
                break;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 148);
                str2 = "MCAMailboxPushNotifications";
                str3 = "OptimisticallyUpdateShowMessagePreview";
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                z3 = false;
                dbConnectionResolutionCallbackA02 = C30184ECb.A00(this, 50);
                str2 = "MCAMailboxStories";
                str3 = "WriteBadgingStatusToServer";
                i2 = 1;
                L7B l7b = C2TU.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z3, i, i2, str2, str3, dbConnectionResolutionCallbackA02);
        }
        i2 = 1;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z3, i, i2, str2, str3, dbConnectionResolutionCallbackA02);
    }
}
