package com.facebook.messaging.cutover.plugins.secretconversations.legacyopenthreadbanner;

import android.content.Context;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import p000X.AbstractC47232Mef;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C139736gO;
import p000X.C171167ys;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22475AmF;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C27334Css;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2BR;
import p000X.C45761zk;
import p000X.C49574Nqp;
import p000X.C6YA;
import p000X.ECF;
import p000X.EnumC34131dQ;
import p000X.InterfaceC165037nE;
import p000X.LBf;
import p000X.LC1;
import p000X.ViewOnClickListenerC48812NbP;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class SecretConversationLegacyOpenThreadBannerImplementation {
    public LC1 A00;
    public final Context A01;
    public final Observer A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final C171167ys A06;
    public final InterfaceC165037nE A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;

    public SecretConversationLegacyOpenThreadBannerImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        C18P.A1J(context, interfaceC165037nE);
        this.A01 = context;
        this.A05 = threadKey;
        this.A07 = interfaceC165037nE;
        this.A03 = fbUserSession;
        this.A04 = C273518x.A00(65894);
        this.A06 = new C171167ys(context, fbUserSession, threadKey);
        Integer num = C0RG.A0C;
        this.A09 = AnonymousClass016.A00(num, new C22475AmF(this, 42));
        this.A08 = AnonymousClass016.A00(num, new C22475AmF(this, 41));
        this.A0A = AnonymousClass016.A00(num, new C22475AmF(this, 43));
        this.A02 = LBf.A00(this, 11);
    }

    public static final void A00(SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation) {
        C2BR c2br = (C2BR) C273318u.A05(secretConversationLegacyOpenThreadBannerImplementation.A01, 66826);
        UserKey userKeyA0P = AbstractC93744aC.A0P(secretConversationLegacyOpenThreadBannerImplementation.A05.A02);
        C24750yX.A0F(userKeyA0P);
        c2br.A01(userKeyA0P).A01(new C49574Nqp(secretConversationLegacyOpenThreadBannerImplementation));
        C171167ys c171167ys = secretConversationLegacyOpenThreadBannerImplementation.A06;
        ((C139736gO) C273418w.A0D(c171167ys.A05)).A0I(c171167ys.A0B, false);
    }

    public static final void A01(SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation, ThreadSummary threadSummary, LC1 lc1) {
        C27334Css c27334CssA00;
        if (lc1 == null || threadSummary == null) {
            C18960nH.A0F("SecretConversationLegacyOpenThreadBannerImplementation", "maybeShowBanner: updateHandler or threadSummary is null");
            return;
        }
        if (C171167ys.A01(threadSummary)) {
            secretConversationLegacyOpenThreadBannerImplementation.A06.A0D();
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            C27334Css c27334CssA002 = null;
            String str = (String) secretConversationLegacyOpenThreadBannerImplementation.A09.getValue();
            ECF.A1Y(str);
            Integer numValueOf = Integer.valueOf(c45761zk.A04(EnumC34131dQ.A63));
            String str2 = (String) secretConversationLegacyOpenThreadBannerImplementation.A08.getValue();
            ViewOnClickListenerC48818NbV viewOnClickListenerC48818NbVA00 = ViewOnClickListenerC48818NbV.A00(secretConversationLegacyOpenThreadBannerImplementation, 76);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36324758920910724L);
            String str3 = (String) secretConversationLegacyOpenThreadBannerImplementation.A0A.getValue();
            if (zA1X) {
                c27334CssA00 = AbstractC47232Mef.A00(ViewOnClickListenerC48818NbV.A00(secretConversationLegacyOpenThreadBannerImplementation, 74), str3);
                c27334CssA002 = AbstractC47232Mef.A00(ViewOnClickListenerC48812NbP.A00, AbstractC93744aC.A0k(secretConversationLegacyOpenThreadBannerImplementation.A01.getResources(), 2132032716));
            } else {
                c27334CssA00 = AbstractC47232Mef.A00(ViewOnClickListenerC48818NbV.A00(secretConversationLegacyOpenThreadBannerImplementation, 75), str3);
            }
            lc1.A01(new C6YA(null, viewOnClickListenerC48818NbVA00, null, null, c27334CssA00, c27334CssA002, null, null, str2, str, null, numValueOf, 0, false));
        }
    }
}
