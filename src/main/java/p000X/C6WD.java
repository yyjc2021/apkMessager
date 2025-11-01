package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6WD */
/* loaded from: classes4.dex */
public final class C6WD {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C6UO A03;
    public final Context A04;
    public final C1Ae A05;
    public final C6WE A06;

    public C6WD(C1Ae c1Ae) {
        this.A05 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A04 = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A00 = C273318u.A03(interfaceC76673fl, 115352);
        this.A06 = (C6WE) AbstractC272018e.A09(interfaceC76673fl, 67084);
        this.A03 = (C6UO) C272118f.A01(49324);
        this.A01 = C273518x.A00(32774);
        this.A02 = C273318u.A03(interfaceC76673fl, 66270);
    }

    private final void A00(FbUserSession fbUserSession, ThreadKey threadKey, CurrencyAmount currencyAmount, LBG lbg, LBH lbh, List list) {
        this.A06.A02(fbUserSession, list);
        C273418w.A0G(this.A01);
        String strA0j = AbstractC93744aC.A0j();
        C6UO c6uo = this.A03;
        LBJ lbj = LBJ.A01;
        c6uo.A03(fbUserSession, LBE.A00(lbg), LBI.SEND_OR_REQUEST, lbj, strA0j);
        Context context = this.A04;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        arrayListA0v.remove(str);
        NL2 nl2 = Nj0.A00;
        String str2 = lbh.mValue;
        C24750yX.A0C(str2);
        nl2.A02(context, fbUserSession, threadKey, str2, arrayListA0v, currencyAmount.A01.floatValue());
    }

    public static final void A01(FbUserSession fbUserSession, ThreadSummary threadSummary, CurrencyAmount currencyAmount, LBG lbg, LBH lbh, C6WD c6wd, String str) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator<ThreadParticipant> it = C2P5.A04(threadSummary).iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
            C2NN.A02(threadParticipantA0j);
            builderA0x.add((Object) C2NN.A02(threadParticipantA0j));
        }
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        ImmutableList.m411of((Object) str);
        c6wd.A00(fbUserSession, threadKey, currencyAmount, lbg, lbh, immutableListA01);
    }

    public void A02(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, CurrencyAmount currencyAmount, LBG lbg, LBH lbh, Integer num) {
        MarketplaceThreadData marketplaceThreadData;
        LBG lbg2 = lbg;
        AbstractC93764aE.A13(fbUserSession, context, threadKey);
        C24750yX.A0G(num, 4);
        if (threadSummary != null && (marketplaceThreadData = threadSummary.A0l) != null && marketplaceThreadData.A08) {
            MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A00;
            C24750yX.areEqual(marketplaceThreadUserData != null ? marketplaceThreadUserData.A08 : null, C273418w.A0D(this.A02));
        }
        if (num.intValue() == 2) {
            lbg2 = LBG.A02;
        }
        ImmutableList immutableListA05 = C2P5.A05(threadKey, threadSummary);
        C24750yX.A0F(immutableListA05);
        ImmutableList.m412of((Object) "REQUEST", (Object) "SEND");
        A00(fbUserSession, threadKey, currencyAmount, lbg2, lbh, immutableListA05);
    }
}
