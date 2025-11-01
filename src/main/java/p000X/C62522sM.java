package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.Execution;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import fxcache.model.FxCalAccountLinkageInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.2sM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62522sM implements MailboxCallback {

    /* renamed from: $t */
    public final int f172$t;
    public final Object A00;

    @NeverInline
    public C62522sM(Object obj, int i) {
        this.f172$t = i;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        FxCalAccountLinkageInfo fxCalAccountLinkageInfoA00;
        ECS ecs;
        C22B c22b;
        InterfaceC76223ei interfaceC76223ei;
        switch (this.f172$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                ((C22I) this.A00).A05(Optional.fromNullable(mailboxNullable.value));
                return;
            case 1:
                if (((MailboxNullable) obj).value == null || (interfaceC76223ei = (c22b = (C22B) this.A00).A01) == null) {
                    return;
                }
                C4GJ mailboxProvider = c22b.A04.getMailboxProvider();
                if (mailboxProvider != null) {
                    mailboxProvider.A09(new C22366AkS(interfaceC76223ei, 8));
                    return;
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 2:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C4KO c4ko = (C4KO) this.A00;
                if (mailboxNullable2 == null || (ecs = (ECS) mailboxNullable2.value) == null) {
                    C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
                    fxCalAccountLinkageInfoA00 = FxCalAccountLinkageInfo.Companion.A00();
                    fxCalAccountLinkageInfoA00.A02 = C2WR.A08;
                } else {
                    int iA04 = C18N.A04(ecs);
                    C47R[] c47rArr2 = FxCalAccountLinkageInfo.A03;
                    if (iA04 == 0) {
                        fxCalAccountLinkageInfoA00 = new FxCalAccountLinkageInfo(C17700kr.A00, C2WR.A08, System.currentTimeMillis());
                    } else {
                        C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecs));
                        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                        Iterator it = c066307bA09.iterator();
                        while (it.hasNext()) {
                            int iA00 = ((AbstractC09700Me) it).A00();
                            arrayListA1R.add(C05A.A0D(new C03R("account_id", String.valueOf(ecs.mResultSet.getLong(iA00, 0))), new C03R("account_name", ecs.mResultSet.getString(iA00, 1)), new C03R("account_type", ecs.mResultSet.getString(iA00, 2)), new C03R("profile_picture_url", ecs.mResultSet.getString(iA00, 3)), new C03R("username", ecs.mResultSet.getString(iA00, 5)), new C03R("obfuscated_id", ecs.mResultSet.getString(iA00, 6)), new C03R("instagram_id", ecs.mResultSet.getString(iA00, 7))));
                        }
                        fxCalAccountLinkageInfoA00 = FxCalAccountLinkageInfo.Companion.A01(arrayListA1R, C2WR.A08);
                    }
                }
                c4ko.A0B(CallerContext.A0B("FxMsgrMasterAccountCacheHelper"), fxCalAccountLinkageInfoA00);
                return;
            case 3:
            case 4:
            default:
                if (AnonymousClass001.A1U(obj)) {
                    return;
                }
                C18960nH.A0E("MsysCallAdminMessagesHandler", "Failed to batch write call event admin message");
                return;
            case 5:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                C59792nY c59792nY = (C59792nY) this.A00;
                if (mailboxNullable3 != null) {
                    ECS ecs2 = (ECS) mailboxNullable3.value;
                    if (ecs2 != null) {
                        ConcurrentHashMap concurrentHashMap = c59792nY.A05;
                        concurrentHashMap.clear();
                        int iA042 = C18N.A04(ecs2);
                        for (int i = 0; i < iA042; i++) {
                            concurrentHashMap.put(Long.valueOf(ecs2.mResultSet.getLong(i, 0)), ecs2.mResultSet.getString(i, 1));
                        }
                        InterfaceC89254Ef interfaceC89254Ef = c59792nY.A00;
                        if (interfaceC89254Ef != null) {
                            interfaceC89254Ef.CFT("thread_action_system", c59792nY.A01);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 6:
                Mailbox mailbox = (Mailbox) obj;
                if (mailbox == null) {
                    Preconditions.checkNotNull(mailbox);
                    throw C0RU.createAndThrow();
                }
                Execution.executeOnMainContext(new C2VN(mailbox), 0, 0L, true);
                if (C18N.A0B(C1CO.A08(), 36601784312403891L) != 0) {
                    MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                    C2VO c2vo = new C2VO(new C2SA(mailbox));
                    boolean zA1X = C18N.A1X(C1CO.A03(), 72340293080322769L);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2vo.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    if (interfaceExecutorC879147rARm.CtE(zA1X ? new L7P(c2vo, mailboxFutureImplA04, 1) : new L7P(c2vo, mailboxFutureImplA04, 0))) {
                        return;
                    }
                    mailboxFutureImplA04.cancel(false);
                    return;
                }
                return;
        }
    }
}
