package com.facebook.messaging.communitymessaging.plugins.channellist.foldersubheader;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC63362tn;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0U1;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C23K;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C32766FbC;
import p000X.C33780Fvb;
import p000X.C35695Gyt;
import p000X.C4GJ;
import p000X.C52712Wn;
import p000X.C52742Wq;
import p000X.ECr;
import p000X.EDN;
import p000X.F7b;
import p000X.H88;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CommunityMessagingFolderSubheaderImplementation {
    public C0U1 A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public LithoView A05;
    public C33780Fvb A06;
    public ThreadKey A07;
    public AbstractC63362tn A08;
    public C28051Cd A09;
    public C35695Gyt A0A;
    public Long A0B;
    public AtomicBoolean A0C;
    public AtomicLong A0D;
    public AtomicLong A0E;

    public final void A00(C23K c23k) {
        C273418w c273418wA00 = C273518x.A00(65608);
        FbUserSession fbUserSession = this.A01;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 67855);
        if (this.A0B == null && AbstractC22360AkL.A1W(c273418wA00.A00)) {
            C52712Wn c52712Wn = (C52712Wn) C273418w.A0D(c273418wA02);
            ThreadKey threadKey = this.A07;
            if (threadKey != null) {
                long jA0w = threadKey.A0w();
                if (Long.valueOf(jA0w) != null) {
                    if (c52712Wn.A00(96, jA0w)) {
                        AbstractC22360AkL.A1B(this.A02, fbUserSession);
                        if (C18N.A1X(C1CO.A08(), 36317710879437636L)) {
                            c23k.A00(this.A08);
                            C273418w.A0B(this.A03).CmX(this.A0A, this.A09);
                            ThreadKey threadKey2 = this.A07;
                            if (threadKey2 == null || !threadKey2.A1K()) {
                                return;
                            }
                            long j = threadKey2.A04;
                            if (j != -14) {
                                FbUserSession fbUserSession2 = this.A01;
                                F7b f7b = new F7b((C4GJ) AbstractC29061Hl.A06(fbUserSession2, 16585));
                                List listAsList = Arrays.asList(Long.valueOf(j));
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7b, 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new EDN(13, listAsList, f7b, mailboxFutureImplA04), false);
                                C32766FbC c32766FbC = (C32766FbC) AbstractC29061Hl.A06(fbUserSession2, 99146);
                                SettableFuture settableFutureA0f = C18N.A0f();
                                ((C52742Wq) C273418w.A0D(c32766FbC.A02)).A01(new ECr(settableFutureA0f, 113), AbstractC22357AkI.A0f(c32766FbC.A04).A00("681066249448173"), j);
                                AtomicLong atomicLong = this.A0D;
                                C24750yX.A0G(atomicLong, 1);
                                H88 h88 = new H88();
                                h88.A00 = AbstractC93734aB.A1C(atomicLong);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C273418w.A0J(this.A04, h88, settableFutureA0f);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            throw AnonymousClass001.A0O();
        }
    }
}
