package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GKZ {
    public static final CommunityMemberListSource A0H = CommunityMemberListSource.A0J;
    public FbUserSession A00;
    public C52742Wq A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public InterfaceC76223ei A07;
    public C4GJ A08;
    public SettableFuture A09;
    public String A0A;
    public String A0B;
    public List A0C;
    public boolean A0D;
    public boolean A0E;
    public ThreadKey A0F;
    public boolean A0G;

    public static final void A00(GKZ gkz) throws NumberFormatException {
        ECI.A1M(gkz.A02);
        List<C32700FYh> list = gkz.A0C;
        C32700FYh c32700FYh = (C32700FYh) AbstractC11850Vz.A04(list);
        if (c32700FYh != null) {
            gkz.A0B = c32700FYh.A03;
            gkz.A09 = c32700FYh.A01;
            gkz.A0A = c32700FYh.A02;
            ThreadKey threadKey = c32700FYh.A00;
            gkz.A0F = threadKey;
            if (gkz.A0G || threadKey.A18()) {
                gkz.A0A = ConstantsKt.CAMERA_ID_FRONT;
            }
            for (C32700FYh c32700FYh2 : list) {
                SettableFuture settableFuture = c32700FYh2.A01;
                String strA0Z = AbstractC10760Rg.A0Z("Skipped mention ", c32700FYh2.A03);
                C24750yX.A0G(strA0Z, 1);
                settableFuture.setException(new FQ6(strA0Z));
            }
            list.clear();
            SettableFuture settableFuture2 = gkz.A09;
            if (settableFuture2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (settableFuture2.isCancelled()) {
                return;
            }
            gkz.A0D = true;
            AbstractC45281yp.A00(gkz.A07, gkz.A08);
            C52742Wq c52742Wq = gkz.A01;
            String str = gkz.A0A;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long j = Long.parseLong(str);
            CommunityMemberListSource communityMemberListSource = A0H;
            c52742Wq.A0H(Gy8.A00, AbstractC22357AkI.A0f(gkz.A05).A00("951388345621219"), j, communityMemberListSource.value);
            String str2 = gkz.A0A;
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C18O.A0c(str2).equals(0)) {
                C273418w.A06(gkz.A03).DBI("CommunityMentionsQueryManager", AbstractC22351AkC.A00(484));
                return;
            }
            List listA07 = C24750yX.A07(Integer.valueOf(CL8.A03.valueForMailbox));
            C52742Wq c52742Wq2 = gkz.A01;
            String str3 = gkz.A0A;
            if (str3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long j2 = Long.parseLong(str3);
            int i = communityMemberListSource.value;
            ThreadKey threadKey2 = gkz.A0F;
            if (threadKey2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Long lA0j = AbstractC165617oR.A0j(threadKey2);
            String str4 = gkz.A0B;
            C17700kr c17700kr = C17700kr.A00;
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(gkz.A05).A00("951388345621219");
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq2, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            if (interfaceExecutorC879147rA0P.CtE(new C59097TiA(c52742Wq2, mailboxFutureImplA04, privacyContextA00, false, lA0j, null, "", "", str4, listA07, c17700kr, i, j2, false))) {
                return;
            }
            mailboxFutureImplA04.cancel(false);
        }
    }

    public final SettableFuture A01(ThreadKey threadKey, String str, String str2) throws NumberFormatException {
        C24750yX.A0G(threadKey, 1);
        if (threadKey.A1L()) {
            this.A0G = true;
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        List list = this.A0C;
        C32700FYh c32700FYh = new C32700FYh();
        c32700FYh.A02 = str;
        c32700FYh.A00 = threadKey;
        c32700FYh.A03 = str2;
        c32700FYh.A01 = settableFutureA0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c32700FYh);
        if (!this.A0D) {
            A00(this);
        }
        return settableFutureA0f;
    }
}
