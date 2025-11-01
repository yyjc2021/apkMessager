package p000X;

import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatitemsupplier.SuggestedCommunityChatItemSupplierImplementation;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.messaging.search.lists.model.FTSMessageIndexProgress;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservable;
import com.facebook.msys.mca.MailboxObservableImpl;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.2vV */
/* loaded from: classes2.dex */
public final class C64182vV implements MailboxCallback {

    /* renamed from: $t */
    public final int f264$t;
    public final Object A00;

    @NeverInline
    public C64182vV(Object obj, int i) {
        this.f264$t = i;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C94294b9 c94294b9;
        int i;
        MailboxObservable mailboxObservable;
        Object obj2;
        Mailbox mailbox;
        InterfaceC76223ei interfaceC76223ei;
        GQY gqy;
        String str;
        ThreadListItemSupplierImplementation threadListItemSupplierImplementation;
        switch (this.f264$t) {
            case 0:
                C3Hp c3Hp = (C3Hp) this.A00;
                boolean zAreEqual = C24750yX.areEqual(((MailboxNullable) obj).value, AnonymousClass001.A0K());
                C3IK c3ik = c3Hp.A01;
                if (c3ik.A00) {
                    c3ik.A03.A02("media_reupload_task_exists_skipping");
                }
                c3ik.A00 = zAreEqual;
                Executor executor = c3Hp.A02;
                final C3Ho c3Ho = c3Hp.A00;
                executor.execute(new Runnable() { // from class: X.3WK
                    public static final String __redex_internal_original_name = "MediaTruncationEvictionPolicy$performMailboxActionTheEviction$1$onSuccess$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C3Ho c3Ho2 = c3Ho;
                        C70143Jm c70143Jm = c3Ho2.A01;
                        c70143Jm.A02("perform_mailbox_action_end");
                        C2X6 c2x6 = c3Ho2.A00;
                        File fileA03 = c2x6.A05.A03();
                        C3IK c3ik2 = c3Ho2.A02;
                        C3OU c3ou = new C3OU();
                        c3ou.A02 = c3ik2;
                        c3ou.A03 = AnonymousClass001.A0t();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c70143Jm.A02("file_tree_traversal_start");
                        C0PT.A00(c3ou, fileA03);
                        c70143Jm.A02("file_tree_traversal_end");
                        c2x6.A04.edit().putLong("timestamp_last_mediabank_directory_traversal_ms", System.currentTimeMillis()).apply();
                        long j = c3ou.A00;
                        if (!c3ik2.A00) {
                            long j2 = j - (c3ik2.A02 * 1048576);
                            if (j2 >= 0) {
                                long j3 = 0;
                                if (j2 != 0) {
                                    List<File> list = c3ou.A03;
                                    C0VB.A02(list, new C59753Two(new C22602AoL(c2x6, 6), 6));
                                    int i2 = 0;
                                    for (File file : list) {
                                        if (j3 > j2) {
                                            break;
                                        }
                                        long length = file.length();
                                        if (file.delete()) {
                                            j3 += length;
                                            i2++;
                                        }
                                    }
                                    list.size();
                                    c70143Jm.A01(c3ou.A01, j3, i2);
                                    c2x6.A01 = c3ou.A01 - j3;
                                    return;
                                }
                            }
                        }
                        c70143Jm.A02("nothing_to_delete_with_policy");
                        c70143Jm.A01(c3ou.A01, 0L, 0);
                    }
                });
                return;
            case 1:
                C94294b9 c94294b92 = (C94294b9) obj;
                C24750yX.A0G(c94294b92, 0);
                C2X2 c2x2 = (C2X2) this.A00;
                synchronized (c2x2) {
                    c94294b9 = c2x2.A00;
                }
                if (c94294b9 != null) {
                    c94294b9.DGk();
                }
                if (c2x2.A01) {
                    synchronized (c2x2) {
                        if (c2x2.A01) {
                            c2x2.A00 = c94294b92;
                        } else {
                            c94294b92.DGk();
                        }
                    }
                } else {
                    c94294b92.DGk();
                }
                c94294b92.addResultCallback((Executor) c2x2.A02.A00.get(), new ECr(c2x2, 19));
                return;
            case 2:
                C34Q c34q = (C34Q) obj;
                SuggestedCommunityChatItemSupplierImplementation suggestedCommunityChatItemSupplierImplementation = (SuggestedCommunityChatItemSupplierImplementation) this.A00;
                C34Q c34q2 = suggestedCommunityChatItemSupplierImplementation.A00;
                if (c34q2 != null) {
                    c34q2.DGk();
                }
                suggestedCommunityChatItemSupplierImplementation.A00 = c34q;
                c34q.addResultCallback(suggestedCommunityChatItemSupplierImplementation.A0I);
                return;
            case 3:
                C119685kb c119685kb = (C119685kb) obj;
                C36381hg c36381hg = (C36381hg) this.A00;
                c36381hg.A00 = c119685kb;
                i = 47;
                obj2 = c36381hg;
                mailboxObservable = c119685kb;
                mailboxObservable.addResultCallback(new ECr(obj2, i));
                return;
            case 4:
                i = 54;
                obj2 = this.A00;
                mailboxObservable = (MailboxObservableImpl) obj;
                mailboxObservable.addResultCallback(new ECr(obj2, i));
                return;
            case 5:
                mailbox = (Mailbox) obj;
                C24750yX.A0G(mailbox, 0);
                interfaceC76223ei = ((C41331rM) this.A00).A01;
                if (interfaceC76223ei == null) {
                    return;
                }
                mailbox.addStoredProcedureChangedListener(interfaceC76223ei);
                return;
            case 6:
                C122285pJ c122285pJ = (C122285pJ) obj;
                int iA03 = C18P.A03(c122285pJ.A03);
                Number number = c122285pJ.A01;
                int iIntValue = number != null ? number.intValue() : 0;
                FTSMessageIndexProgress fTSMessageIndexProgress = new FTSMessageIndexProgress();
                fTSMessageIndexProgress.A00 = iIntValue;
                fTSMessageIndexProgress.A01 = iA03;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((InterfaceC75823dg) this.A00).Bwh(fTSMessageIndexProgress);
                return;
            case 7:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                ECS ecs = (ECS) mailboxNullable.value;
                HND hnd = (HND) this.A00;
                if (ecs == null || C18N.A04(ecs) <= 0) {
                    hnd.Bwk(null);
                    return;
                } else {
                    hnd.Bwk(Long.valueOf(ecs.mResultSet.getLong(0, 0)));
                    return;
                }
            case 8:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                gqy = (GQY) this.A00;
                C18960nH.A0E("MsysSdkMutationService", "delete thread failed for Armadillo thread");
                C18P.A12(C273418w.A06(gqy.A01), "MsysSdkMutationService", "delete thread failed for Armadillo thread");
                str = "deleteThread";
                GQY.A02(gqy, str);
                return;
            case 9:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                gqy = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy.A01), "MsysSdkMutationService", "leave group failed for Armadillo thread");
                str = "leaveGroup";
                GQY.A02(gqy, str);
                return;
            case 10:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                gqy = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy.A01), "MsysSdkMutationService", "Archiving thread failed for Armadillo thread");
                str = "markThreadAsArchived";
                GQY.A02(gqy, str);
                return;
            case 11:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                gqy = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy.A01), "MsysSdkMutationService", "Un-archiving thread failed for Armadillo thread");
                str = "markThreadAsUnarchived";
                GQY.A02(gqy, str);
                return;
            case 12:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                gqy = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy.A01), "MsysSdkMutationService", "Mark thread as unread failed for Armadillo thread");
                str = "markThreadAsUnread";
                GQY.A02(gqy, str);
                return;
            case 13:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                gqy = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy.A01), "MsysSdkMutationService", "Mark thread as read failed for Armadillo thread");
                str = "sendReadReceipt";
                GQY.A02(gqy, str);
                return;
            case 14:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                gqy = (GQY) this.A00;
                C18P.A12(C273418w.A06(gqy.A01), "MsysSdkMutationService", "Failed to update nickname on Armadillo thread");
                str = "updateNickname";
                GQY.A02(gqy, str);
                return;
            case 15:
                ECS ecs2 = (ECS) ((MailboxNullable) obj).value;
                if (ecs2 != null) {
                    int iA04 = C18N.A04(ecs2);
                    threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A00;
                    if (iA04 > 0) {
                        ThreadListItemSupplierImplementation.A08(threadListItemSupplierImplementation, ecs2.mResultSet.getLong(0, 2), ecs2.mResultSet.getLong(0, 0));
                        return;
                    }
                    ThreadListItemSupplierImplementation.A08(threadListItemSupplierImplementation, Long.MAX_VALUE, Long.MAX_VALUE);
                    return;
                }
                return;
            case 16:
                ECS ecs3 = (ECS) ((MailboxNullable) obj).value;
                if (ecs3 == null || C18N.A04(ecs3) <= 0) {
                    return;
                }
                ThreadListItemSupplierImplementation.A07((ThreadListItemSupplierImplementation) this.A00, ecs3.mResultSet.getLong(0, 5), ecs3.mResultSet.getLong(0, 7));
                return;
            case 17:
                ECS ecs4 = (ECS) ((MailboxNullable) obj).value;
                if (ecs4 == null || C18N.A04(ecs4) != 0) {
                    return;
                }
                threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A00;
                StaticUnitConfig staticUnitConfig = ThreadListItemSupplierImplementation.A0h;
                ((AbstractC63092tJ) C273418w.A0D(threadListItemSupplierImplementation.A0G)).A0I("initialize_filtered_thread_range");
                ThreadListItemSupplierImplementation.A08(threadListItemSupplierImplementation, Long.MAX_VALUE, Long.MAX_VALUE);
                return;
            case 18:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                ECS ecs5 = (ECS) mailboxNullable2.value;
                if (ecs5 != null) {
                    ThreadListItemSupplierImplementation threadListItemSupplierImplementation2 = (ThreadListItemSupplierImplementation) this.A00;
                    if (C18N.A04(ecs5) <= 0) {
                        C18960nH.A0F("MsysThreadListItemSupplierImplementation", "[LoadMoreIndicatorDebug] orcaThreadListRemoteRange.count is 0 - no range data");
                        return;
                    }
                    StaticUnitConfig staticUnitConfig2 = ThreadListItemSupplierImplementation.A0h;
                    int i2 = threadListItemSupplierImplementation2.A02;
                    int integer = ecs5.mResultSet.getInteger(0, 0);
                    threadListItemSupplierImplementation2.A02 = integer;
                    C18960nH.A0F("MsysThreadListItemSupplierImplementation", AbstractC10760Rg.A0C(i2, integer, "[LoadMoreIndicatorDebug] remote thread range loaded, prevState=", ", newState="));
                    if (threadListItemSupplierImplementation2.A02 == 3) {
                        C18960nH.A0F("MsysThreadListItemSupplierImplementation", AbstractC10760Rg.A0V("[LoadMoreIndicatorDebug] State stuck at IS_LOADING_MORE_REMOTE, prevState=", i2));
                    }
                    threadListItemSupplierImplementation2.A0M.A00("MSYS_THREAD_LIST", AbstractC65732yL.A00(C0RG.A0N));
                    return;
                }
                return;
            case 19:
                mailbox = (Mailbox) obj;
                ThreadListItemSupplierImplementation threadListItemSupplierImplementation3 = (ThreadListItemSupplierImplementation) this.A00;
                StaticUnitConfig staticUnitConfig3 = ThreadListItemSupplierImplementation.A0h;
                mailbox.addStoredProcedureChangedListener(threadListItemSupplierImplementation3.A0W);
                interfaceC76223ei = threadListItemSupplierImplementation3.A0T;
                mailbox.addStoredProcedureChangedListener(interfaceC76223ei);
                return;
            case 20:
                Mailbox mailbox2 = (Mailbox) obj;
                ThreadListItemSupplierImplementation threadListItemSupplierImplementation4 = (ThreadListItemSupplierImplementation) this.A00;
                StaticUnitConfig staticUnitConfig4 = ThreadListItemSupplierImplementation.A0h;
                mailbox2.removeStoredProcedureChangedListener(threadListItemSupplierImplementation4.A0W);
                mailbox2.removeStoredProcedureChangedListener(threadListItemSupplierImplementation4.A0T);
                return;
            default:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C1NI.A00(ECE.A00(348), C0RG.A00, "Failed to update secure thread message visible timespan");
                throw new C74523bI("Failed to update secure thread message visible timespan");
        }
    }
}
