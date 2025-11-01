package com.facebook.messaging.communitymessaging.plugins.channellist.channellistserverqpbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.HashMap;
import p000X.AbstractC120575mF;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC272018e;
import p000X.AbstractC34254GEx;
import p000X.AbstractC44810L6p;
import p000X.AbstractC47187Mdv;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18Q;
import p000X.C22937Au9;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29931Lm;
import p000X.C44031wc;
import p000X.C52712Wn;
import p000X.C58342jQ;
import p000X.InterfaceC88964Cw;
import p000X.N63;
import p000X.ODX;

/* loaded from: classes9.dex */
public final class ChannelListServerPromotionBannerImplementation {
    public Context A00;
    public FbUserSession A01;
    public AbstractC90674Kz A02;
    public InterstitialTrigger A03;
    public InterstitialTriggerContext A04;
    public C273418w A05;
    public InterfaceC88964Cw A06;
    public C44031wc A07;
    public AbstractC120575mF A08;
    public QuickPromotionDefinition A09;
    public QuickPromotionDefinition A0A;
    public ParcelableSecondaryData A0B;

    public static final void A00(InterstitialTrigger interstitialTrigger, ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation) {
        if (!AbstractC165637oT.A1V()) {
            throw AnonymousClass001.A0P("Must run on UI thread!");
        }
        C273418w c273418wA00 = C273518x.A00(131098);
        FbUserSession fbUserSession = channelListServerPromotionBannerImplementation.A01;
        C44031wc c44031wc = channelListServerPromotionBannerImplementation.A07;
        ParcelableSecondaryData parcelableSecondaryData = channelListServerPromotionBannerImplementation.A0B;
        C18Q.A0W(fbUserSession, interstitialTrigger, c44031wc);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
        HashMap mapA0w = AnonymousClass001.A0w();
        ThreadKey threadKey = c44031wc.A01;
        if (threadKey != null) {
            long jA0w = threadKey.A0w();
            AbstractC44810L6p.A1N("community_id", mapA0w, jA0w);
            String strA01 = AbstractC34254GEx.A01(parcelableSecondaryData);
            if (strA01 != null) {
                mapA0w.put("fb_group_id", strA01);
            }
            mapA0w.put("is_community_messaging_can_create_channel_capability", ((C52712Wn) c29931LmA0L.get()).A00(0, jA0w) ? "true" : "false");
        }
        channelListServerPromotionBannerImplementation.A03 = new InterstitialTrigger(interstitialTrigger, new InterstitialTriggerContext(mapA0w));
        if (C18N.A1X(C22937Au9.A01((C22937Au9) C273418w.A0D(channelListServerPromotionBannerImplementation.A05)), 36317440297284110L)) {
            AbstractC93734aB.A1F(16436).execute(new ODX(AbstractC165627oS.A0N(), c273418wA00, channelListServerPromotionBannerImplementation));
            return;
        }
        InterstitialTrigger interstitialTrigger2 = channelListServerPromotionBannerImplementation.A03;
        if (interstitialTrigger2 == null) {
            C24750yX.A0O("interstitialTrigger");
            throw C0RU.createAndThrow();
        }
        A01(channelListServerPromotionBannerImplementation, AbstractC47187Mdv.A00(fbUserSession, (C58342jQ) C273418w.A0D(c273418wA00), interstitialTrigger2));
    }

    public static final void A01(ChannelListServerPromotionBannerImplementation channelListServerPromotionBannerImplementation, AbstractC120575mF abstractC120575mF) {
        QuickPromotionDefinition quickPromotionDefinitionA00;
        if (!AbstractC165637oT.A1V()) {
            throw AnonymousClass001.A0P("Must run on UI thread!");
        }
        AbstractC272018e.A05(69398);
        Context context = channelListServerPromotionBannerImplementation.A00;
        FbUserSession fbUserSession = channelListServerPromotionBannerImplementation.A01;
        if (abstractC120575mF == null || (quickPromotionDefinitionA00 = N63.A00(context, fbUserSession, abstractC120575mF)) == null) {
            return;
        }
        channelListServerPromotionBannerImplementation.A09 = quickPromotionDefinitionA00;
        channelListServerPromotionBannerImplementation.A08 = abstractC120575mF;
        channelListServerPromotionBannerImplementation.A06.CrY("cm_channel_list_server_banner", null, false);
    }
}
