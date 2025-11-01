package com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.peoplesummary;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart;
import com.meta.metaai.messaging.peoplesummary.repository.PeopleSummaryRepository;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC187088rA;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC99564kv;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C113085Ry;
import p000X.C131016Ek;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C18Q;
import p000X.C22556Anb;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2P5;
import p000X.C5Rw;
import p000X.C6Fb;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC21908AcS;
import p000X.InterfaceC22249AiT;
import p000X.InterfaceC30531Og;
import p000X.InterfaceC872644c;
import p000X.InterfaceC880948m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class PeopleSummaryFloatingPillEventHandler implements InterfaceC30531Og {
    public InterfaceC880948m A00;
    public boolean A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final ThreadKey A07;
    public final PeopleSummaryRepository A08;
    public final C5Rw A09;

    public PeopleSummaryFloatingPillEventHandler(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, threadKey, fbUserSession);
        this.A02 = context;
        this.A07 = threadKey;
        this.A03 = fbUserSession;
        PeopleSummaryRepository peopleSummaryRepository = new PeopleSummaryRepository();
        peopleSummaryRepository.A01 = fbUserSession;
        peopleSummaryRepository.A00 = AbstractC99564kv.A00(context, fbUserSession, C0RG.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = peopleSummaryRepository;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68870);
        this.A09 = (C5Rw) AbstractC272018e.A07(context, 99300);
        this.A04 = AbstractC93734aB.A0d();
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68329);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(ThreadKey threadKey, PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        String str;
        ParticipantInfo participantInfo;
        if (C23000AvB.A01(3, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(peopleSummaryFloatingPillEventHandler, interfaceC09350Kg, 3);
            }
        }
        Object objA01 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (!threadKey.A19()) {
                return AbstractC93734aB.A15(threadKey);
            }
            C113085Ry c113085RyA0a = AbstractC22360AkL.A0a(peopleSummaryFloatingPillEventHandler.A09, threadKey);
            c23000AvB.A00 = 1;
            objA01 = c113085RyA0a.A01(c23000AvB);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        ThreadSummary threadSummary = (ThreadSummary) objA01;
        if (threadSummary == null) {
            str = "Couldn't retrieve thread summary";
        } else {
            ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
            if (threadParticipantA02 != null && (participantInfo = threadParticipantA02.A05) != null) {
                return participantInfo.A0G.f3830id;
            }
            str = "Couldn't retrieve participant info";
        }
        C18960nH.A0E("PeopleSummaryFloatingPillEventHandler", str);
        return null;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        List listB9h;
        InterfaceC164647mX interfaceC164647mX;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode != -1991585123) {
            if (iHashCode != -798010397) {
                if (iHashCode == 1956440992 && str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    InterfaceC880948m interfaceC880948m = this.A00;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                        return;
                    }
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart")) {
                OnDataFetchRenderStart onDataFetchRenderStart = (OnDataFetchRenderStart) interfaceC872644c;
                C24750yX.A0G(onDataFetchRenderStart, 0);
                if (this.A01) {
                    this.A01 = false;
                    ThreadKey threadKey = this.A07;
                    InterfaceC22249AiT interfaceC22249AiT = onDataFetchRenderStart.A00;
                    if ((!ThreadKey.A0q(threadKey) && !ThreadKey.A0e(threadKey)) || (listB9h = interfaceC22249AiT.B9h()) == null || listB9h.isEmpty()) {
                        return;
                    }
                    List listA0p = AbstractC12100Xa.A0p(listB9h, 15);
                    if (!(listA0p instanceof Collection) || !listA0p.isEmpty()) {
                        Iterator it = listA0p.iterator();
                        while (it.hasNext()) {
                            if (((C131016Ek) ((InterfaceC21908AcS) it.next())).A00 instanceof C6Fb) {
                                return;
                            }
                        }
                    }
                    long jAvj = interfaceC22249AiT.Avj();
                    InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) AbstractC12100Xa.A0V(listB9h);
                    if (((interfaceC21908AcS == null || (interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00) == null) ? 0L : ((AbstractC187088rA) interfaceC164647mX).A02) <= jAvj) {
                        this.A00 = AbstractC42681u7.A02(null, null, new C22556Anb(threadKey, this, (InterfaceC09350Kg) null, 29), AbstractC93754aD.A10(), 3);
                        return;
                    }
                    return;
                }
                return;
            }
        } else if (AbstractC22353AkE.A1b(str)) {
            this.A01 = zA0Q;
            return;
        }
        throw C18P.A0c(str);
    }
}
