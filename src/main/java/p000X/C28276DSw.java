package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointitemsupplier.InsightsDashboardEntryPointItemSupplierImplementation;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DSw */
/* loaded from: classes6.dex */
public final class C28276DSw implements MailboxCallback {

    /* renamed from: $t */
    public final int f1328$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public C28276DSw(int i, long j, Object obj, Object obj2) {
        this.f1328$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        CLH clh;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i2;
        Object objA0R;
        C22420AlK c22420AlKA01;
        String strA00;
        String str;
        int i3;
        switch (this.f1328$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 2);
                strA00 = "MCAMailboxActAttachments";
                str = "ActAttachmentsMetadata";
                i2 = 0;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 10);
                strA00 = "MCAMailboxCommunity";
                str = "FetchAllThreadPendingMemberRequestsCountsForCommunity";
                i3 = 1;
                L7B l7b = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 12);
                strA00 = "MCAMailboxCommunity";
                str = "IssueConfirmMembershipInCommunityTask";
                i3 = 1;
                L7B l7b2 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 13);
                strA00 = "MCAMailboxCommunity";
                str = "IssueFetchChatAdminAssistCommandSequences";
                i3 = 1;
                L7B l7b22 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 14);
                strA00 = "MCAMailboxCommunity";
                str = "IssueMarkAdminAssistUpsellSeen";
                i3 = 1;
                L7B l7b222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 15);
                strA00 = "MCAMailboxCommunity";
                str = "LeaveChatsAndHideContainerFromInbox";
                i3 = 1;
                L7B l7b2222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 6:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 16);
                strA00 = "MCAMailboxCommunity";
                str = "LoadThreadViolationInfo";
                i3 = 1;
                L7B l7b22222 = C52742Wq.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 24);
                strA00 = "MCAMailboxCommunity";
                str = "GetChatCreationUserVisibleErrorByTaskId";
                i2 = 0;
                L7B l7b3 = C52742Wq.A00;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 25);
                strA00 = "MCAMailboxCommunity";
                str = "GetCommunityFolderByGroupId";
                i2 = 0;
                L7B l7b32 = C52742Wq.A00;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 9:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 34);
                strA00 = "MCAMailboxCuckoo";
                str = "CUKQueryContactUsername";
                i2 = 0;
                L7B l7b4 = CBS.A00;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 10:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 42);
                strA00 = "MCAMailboxEncryptedBackupsMinos";
                str = "MinosFetchOtidForPointQuery";
                i2 = 0;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 11:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 49);
                strA00 = "MCAMailboxFilteredThreadsRanges";
                str = "ClearFilteredThreadsRanges";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 12:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 52);
                strA00 = AbstractC44809L6o.A00(243);
                str = "DismissAdContextBannerOptimistically";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 13:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 53);
                strA00 = "MCAMailboxLocationSharing";
                str = "OptimisticDeleteLiveLocationSession";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 14:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 54);
                strA00 = "MCAMailboxLocationSharing";
                str = "PingLiveLocationSharers";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 15:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 55);
                strA00 = "MCAMailboxLocationSharing";
                str = "GetLocationAddresses";
                i2 = 0;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 16:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 58);
                strA00 = "MCAMailboxMarkInboxSeen";
                str = "MarkFolderSeen";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 17:
                if (((C5RU) obj).A00 == 0) {
                    SettableFuture settableFutureA0f = C18N.A0f();
                    C52742Wq c52742Wq = (C52742Wq) this.A01;
                    long j = this.A00;
                    InsightsDashboardEntryPointItemSupplierImplementation insightsDashboardEntryPointItemSupplierImplementation = (InsightsDashboardEntryPointItemSupplierImplementation) this.A02;
                    c52742Wq.A01(C22388Ako.A00(settableFutureA0f, 45), AbstractC22361AkM.A0c(insightsDashboardEntryPointItemSupplierImplementation.A04), j);
                    C273418w.A0J(insightsDashboardEntryPointItemSupplierImplementation.A03, C28534DcO.A00(insightsDashboardEntryPointItemSupplierImplementation, 21), settableFutureA0f);
                    break;
                }
                break;
            case 18:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(mailboxNullable, 0);
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs != null) {
                    long j2 = this.A00;
                    C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA14);
                    Iterator it = c066307bA14.iterator();
                    while (it.hasNext()) {
                        int iA03 = AbstractC22352AkD.A03(it);
                        long jA0A = AbstractC22358AkJ.A0A(ecs, iA03);
                        Long nullableLong = ecs.mResultSet.getNullableLong(iA03, 2);
                        Long nullableLong2 = ecs.mResultSet.getNullableLong(iA03, 3);
                        String strA0q = AbstractC22357AkI.A0q(ecs, iA03);
                        C24750yX.A0C(strA0q);
                        String strA0r = AbstractC22357AkI.A0r(ecs, iA03);
                        String strA0s = AbstractC22357AkI.A0s(ecs, iA03);
                        C24750yX.A0C(strA0s);
                        long j3 = ecs.mResultSet.getLong(iA03, 7);
                        long j4 = ecs.mResultSet.getLong(iA03, 8);
                        boolean zA1X = AbstractC22359AkK.A1X(ecs.mResultSet.getNullableBoolean(iA03, 13));
                        Integer nullableInteger = ecs.mResultSet.getNullableInteger(iA03, 11);
                        CLH[] clhArrValues = CLH.values();
                        int length = clhArrValues.length;
                        while (true) {
                            if (i < length) {
                                clh = clhArrValues[i];
                                i = (nullableInteger == null || clh.value != nullableInteger.intValue()) ? i + 1 : 0;
                            } else {
                                clh = CLH.A07;
                            }
                        }
                        BQZ bqz = new BQZ();
                        bqz.A03 = j2;
                        bqz.A00 = jA0A;
                        bqz.A06 = nullableLong;
                        bqz.A05 = nullableLong2;
                        bqz.A07 = strA0q;
                        bqz.A09 = strA0r;
                        bqz.A08 = strA0s;
                        bqz.A01 = j3;
                        bqz.A02 = j4;
                        bqz.A0A = zA1X;
                        bqz.A04 = clh;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC22360AkL.A1T(bqz, arrayListA0v, arrayListA1R);
                    }
                }
                ((N3J) this.A02).A02.A00((MutableLiveData) this.A01, AbstractC07670Bu.A00(arrayListA0v));
                break;
            case 19:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                Long lValueOf = ecsA0e != null ? Long.valueOf(ecsA0e.mResultSet.getLong(0, 0)) : null;
                ((AbstractC62992t9) this.A01).set(lValueOf);
                if (lValueOf != null) {
                    C26115CSm c26115CSm = (C26115CSm) this.A02;
                    long j5 = this.A00;
                    long jLongValue = lValueOf.longValue();
                    Map map = c26115CSm.A01;
                    if (map.size() > 30) {
                        C78343kV.A03.A06("ThreadPkToMIThreadKeyCache", "too much data for call launcher ThreadPkToMIThreadKey cache, count: %d", AnonymousClass001.A1Z(map.size()));
                    }
                    AnonymousClass001.A1B(Long.valueOf(j5), jLongValue, map);
                    break;
                }
                break;
            case 20:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 68);
                strA00 = "MCAMailboxMessengerShoppingCartStatus";
                str = "GetMessengerShoppingCartStatus";
                i2 = 0;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 21:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 75);
                strA00 = "MCAMailboxProactiveWarningsNonCore";
                str = "ProactiveWarningClientThreadReportingContext";
                i2 = 0;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 22:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 77);
                strA00 = "MCAMailboxPublicChats";
                str = "OptimisticDeletePrompt";
                i3 = 1;
                L7B l7b5 = SJ0.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 23:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 81);
                strA00 = "MCAMailboxPublicChats";
                str = "PublicChatsPersonalInboxInfo";
                i2 = 0;
                L7B l7b6 = SJ0.A00;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 24:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 82);
                strA00 = "MCAMailboxPublicChats";
                str = "ArchiveBroadcastChannel";
                i3 = 1;
                L7B l7b52 = SJ0.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 25:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 89);
                strA00 = "MCAMailboxStatus";
                str = "RichStatusDeleteByOwnerId";
                i3 = 1;
                L7B l7b7 = C476027o.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 26:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 90);
                strA00 = "MCAMailboxStatus";
                str = "LyricsBySongId";
                i2 = 0;
                L7B l7b8 = C476027o.A00;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 27:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 99);
                strA00 = AbstractC56223RyW.A00(80);
                str = "LoadBannedUsers";
                i3 = 1;
                L7B l7b9 = C56583SIx.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            case 28:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i2 = 0;
                objA0R = false;
                c22420AlKA01 = C22420AlK.A01(this, 100);
                strA00 = "MCAMailboxThreadSubscriptions";
                str = "MsgrThreadSubsDispatchRemove";
                i3 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 103);
                strA00 = AbstractC56223RyW.A00(81);
                str = "TranslationQueryByID";
                i2 = 0;
                L7B l7b10 = C56584SIy.A00;
                i3 = i2;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i2, i3, strA00, str, c22420AlKA01);
                break;
        }
    }
}
