package com.facebook.messaging.nativepagereply.plugins.orders.threadviewbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.proxygen.TraceFieldType;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C06T;
import p000X.C18O;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C27294Cs9;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C47766Mnq;
import p000X.C49619Nra;
import p000X.C60P;
import p000X.C62112rg;
import p000X.C6Y8;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.ECJ;
import p000X.InterfaceC165037nE;
import p000X.LC1;
import p000X.LhE;
import p000X.MFO;
import p000X.ViewOnClickListenerC48803NbG;

/* loaded from: classes9.dex */
public final class BusinessInboxOrdersUpsellBanner {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC165037nE A03;

    public static final void A00(ThreadKey threadKey, AdsConversionsQPData adsConversionsQPData, BusinessInboxOrdersUpsellBanner businessInboxOrdersUpsellBanner) {
        C27791Ba.A02(businessInboxOrdersUpsellBanner.A00, 164046);
        String str = adsConversionsQPData.A02;
        FbUserSession fbUserSession = businessInboxOrdersUpsellBanner.A01;
        boolean zA1Z = AbstractC22357AkI.A1Z(fbUserSession);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, AbstractC93734aB.A15(threadKey), AbstractC93724aA.A00(1072));
        C06T.A00(c06tA0Q, String.valueOf(threadKey.A05), "page_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, AbstractC93724aA.A00(140));
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C99824lL c99824lL = new C99824lL((C84803wu) ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(LhE.class, "DismissMessengerConversionSuggestion", null, "data", "fbandroid", 290645710, 384, 3886932122L, 3886932122L, false, zA1Z)).A0N);
        AbstractC93734aB.A1N(c99824lL, 391254665174029L);
        c1obA02.A04(c99824lL);
    }

    public final void A01(C60P c60p, LC1 lc1) {
        AdsConversionsQPData adsConversionsQPData;
        ThreadKey threadKey;
        boolean zA0V = C24750yX.A0V(c60p, lc1);
        ThreadSummary threadSummary = c60p.A02;
        if (threadSummary == null || (adsConversionsQPData = threadSummary.A0j) == null || (threadKey = threadSummary.A0i) == null || !C24750yX.areEqual(adsConversionsQPData.A02, "CONFIRM_ORDER")) {
            return;
        }
        C47766Mnq c47766Mnq = (C47766Mnq) C273418w.A0D(this.A02);
        long j = threadKey.A05;
        long j2 = threadKey.A02;
        String str = adsConversionsQPData.A09;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c47766Mnq.A00), "smart_suggestion_impression");
        if (c62112rgA0A.isSampled()) {
            AbstractC44815L6u.A1C(c62112rgA0A, j, j2);
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f(TraceFieldType.RequestID, str);
            c62112rgA0A.A7f("channel", "MESSENGER");
            c62112rgA0A.Beo();
        }
        Context context = this.A00;
        String string = context.getString(2132019176);
        lc1.A01(new C6Y8(new C49619Nra(3, this, threadKey, adsConversionsQPData), lc1, new C27294Cs9(new ViewOnClickListenerC48803NbG(zA0V ? 1 : 0, threadKey, lc1, this, adsConversionsQPData), MFO.PRIMARY, context.getString(2132019174)), null, null, null, context.getString(2132019175), null, string));
    }
}
