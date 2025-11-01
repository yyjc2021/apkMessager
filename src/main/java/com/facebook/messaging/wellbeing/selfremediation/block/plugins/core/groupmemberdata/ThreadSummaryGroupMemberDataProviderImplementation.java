package com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C114305Yu;
import p000X.C114325Yw;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C26G;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27525Cwh;
import p000X.C2NN;
import p000X.C2P5;
import p000X.C34138G8p;
import p000X.C34149G9k;
import p000X.C48332Ba;
import p000X.C4E6;
import p000X.C4EB;
import p000X.C57312hV;
import p000X.E8L;
import p000X.ED8;
import p000X.FNA;
import p000X.GAM;
import p000X.GGG;
import p000X.InterfaceC163557ke;

/* loaded from: classes7.dex */
public final class ThreadSummaryGroupMemberDataProviderImplementation {
    public Context A00;
    public FbUserSession A01;
    public C4EB A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;
    public ThreadSummary A08;
    public FNA A09;
    public C34138G8p A0A;
    public C34149G9k A0B;
    public E8L A0C;

    public static final void A00(ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation) {
        ThreadSummary threadSummary = threadSummaryGroupMemberDataProviderImplementation.A08;
        if (threadSummary != null) {
            C273418w c273418wA02 = AbstractC29061Hl.A02(threadSummaryGroupMemberDataProviderImplementation.A01, 65744);
            User userA0Y = C18P.A0Y();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C57312hV c57312hVA04 = C2P5.A04(threadSummary);
            if (!threadSummary.A0i.A1N()) {
                Iterator<ThreadParticipant> it = c57312hVA04.iterator();
                while (it.hasNext()) {
                    User userA00 = ((C48332Ba) C273418w.A0D(c273418wA02)).A00(C2NN.A00(AbstractC93734aB.A0j(it)));
                    if (userA00 != null) {
                        AbstractC22358AkJ.A1V(userA0Y.A0n, userA00.A0n, userA00, arrayListA0t);
                    }
                }
                A01(threadSummaryGroupMemberDataProviderImplementation, arrayListA0t);
                return;
            }
            C114305Yu c114305Yu = (C114305Yu) C273318u.A05(threadSummaryGroupMemberDataProviderImplementation.A00, 66827);
            ArrayList arrayListA1R = AnonymousClass177.A1R(c57312hVA04);
            Iterator<ThreadParticipant> it2 = c57312hVA04.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(C2NN.A00(AbstractC93734aB.A0j(it2)));
            }
            C114325Yw c114325YwA00 = c114305Yu.A00(C18N.A0d(arrayListA1R));
            GAM gam = new GAM(threadSummaryGroupMemberDataProviderImplementation, userA0Y, arrayListA0t);
            C4E6 c4e6A03 = C4E6.A03(c114325YwA00.A00());
            C24750yX.A0C(c4e6A03);
            C1E6.A0E(ED8.A00(c114325YwA00, gam, 19), c4e6A03, C26G.A01);
        }
    }

    public static final void A01(ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation, List list) {
        C273418w.A0G(threadSummaryGroupMemberDataProviderImplementation.A03);
        GGG.A00(threadSummaryGroupMemberDataProviderImplementation.A09, list);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC163557ke interfaceC163557keA01 = ((C27525Cwh) C273418w.A0D(threadSummaryGroupMemberDataProviderImplementation.A04)).A01(threadSummaryGroupMemberDataProviderImplementation.A01, threadSummaryGroupMemberDataProviderImplementation.A0C, C18N.A0Z(it));
            if (interfaceC163557keA01 != null) {
                builder.add((Object) interfaceC163557keA01);
            }
        }
        threadSummaryGroupMemberDataProviderImplementation.A0A.A00(C1C4.A01(builder));
    }
}
