package p000X;

import com.facebook.messaging.communitymessaging.plugins.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F7Z extends AbstractC63362tn {

    /* renamed from: $t */
    public final int f1738$t = 2;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7Z(GLK glk) {
        super("orca_contact_list");
        this.A00 = glk;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0080  */
    @Override // p000X.AbstractC63362tn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Set set) {
        long jA09;
        MailboxFeature mailboxFeature;
        PrivacyContext privacyContextA00;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        int i;
        switch (this.f1738$t) {
            case 0:
                CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation = (CommunityMessagingFolderSubheaderImplementation) this.A00;
                ThreadKey threadKey = communityMessagingFolderSubheaderImplementation.A07;
                if (threadKey != null) {
                    C32766FbC c32766FbC = (C32766FbC) AbstractC29061Hl.A06(communityMessagingFolderSubheaderImplementation.A01, 99146);
                    long j = threadKey.A04;
                    SettableFuture settableFutureA0f = C18N.A0f();
                    F7b f7b = (F7b) C273418w.A0D(c32766FbC.A03);
                    Long lValueOf = Long.valueOf(j);
                    PrivacyContext privacyContextA002 = AbstractC22357AkI.A0f(c32766FbC.A04).A00("681066249448173");
                    ECr eCr = new ECr(settableFutureA0f, 112);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = f7b.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, eCr);
                    C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rARm2, new C30265EFs(f7b, mailboxFutureImplA062, privacyContextA002, lValueOf, 3), false);
                    C0U1 c0u1 = communityMessagingFolderSubheaderImplementation.A00;
                    C24750yX.A0G(c0u1, 1);
                    H87 h87 = new H87();
                    h87.A00 = AbstractC93734aB.A1C(c0u1);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C273418w.A0J(communityMessagingFolderSubheaderImplementation.A04, h87, settableFutureA0f);
                    return;
                }
                return;
            case 1:
                C34408GPy c34408GPy = (C34408GPy) this.A00;
                Integer num = c34408GPy.A0T;
                if (num == C0RG.A0Y) {
                    ((C475527g) C273418w.A0D(c34408GPy.A0B)).A07(new ECZ(c34408GPy, 4), ImmutableList.m411of((Object) C18O.A0c(C34408GPy.A00(c34408GPy))));
                    return;
                }
                ECr eCrA00 = ECr.A00(c34408GPy, 107);
                if (num != C0RG.A00) {
                    boolean z2 = num == C0RG.A01;
                    if (z2) {
                        C32718Fa3 c32718Fa3 = c34408GPy.A0L;
                        if (c32718Fa3 != null) {
                            jA09 = AbstractC93734aB.A09(c34408GPy.A0S.A0n.f3830id);
                            mailboxFeature = c32718Fa3.A02;
                            privacyContextA00 = AbstractC22357AkI.A0f(c32718Fa3.A03).A00("529121621636450");
                            z = false;
                            interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCrA00);
                            i = 18;
                            break;
                        }
                        C24750yX.A0O("blockMailboxHelper");
                        throw C0RU.createAndThrow();
                    }
                    if (num == C0RG.A0C || num == C0RG.A0N) {
                        C32718Fa3 c32718Fa32 = c34408GPy.A0L;
                        if (c32718Fa32 != null) {
                            jA09 = AbstractC93734aB.A09(c34408GPy.A0S.A0n.f3830id);
                            mailboxFeature = c32718Fa32.A02;
                            privacyContextA00 = AbstractC22357AkI.A0f(c32718Fa32.A03).A00("529121621636450");
                            z = false;
                            interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCrA00);
                            i = 17;
                            break;
                        }
                        C24750yX.A0O("blockMailboxHelper");
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                break;
            default:
                GLK glk = (GLK) this.A00;
                BTN btn = glk.A0C;
                if (btn != null) {
                    C31761EsB c31761EsB = (C31761EsB) btn.A00;
                    jA09 = c31761EsB.A00;
                    ThreadKey threadKey2 = c31761EsB.A03;
                    boolean z3 = btn.A01;
                    C5T7 c5t7 = glk.A0D;
                    GxA gxA = new GxA(2, btn, c31761EsB, threadKey2, glk, z3);
                    mailboxFeature = c5t7.A03;
                    privacyContextA00 = AbstractC22357AkI.A0f(c5t7.A02).A00("529121621636450");
                    z = false;
                    interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, gxA);
                    i = 32;
                    break;
                } else {
                    return;
                }
        }
        if (interfaceExecutorC879147rARm.CtE(new C35646Gwv(i, jA09, privacyContextA00, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7Z(C34408GPy c34408GPy) {
        super("orca_contact_list");
        this.A00 = c34408GPy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7Z(CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation) {
        super("get_folder_active_count");
        this.A00 = communityMessagingFolderSubheaderImplementation;
    }
}
