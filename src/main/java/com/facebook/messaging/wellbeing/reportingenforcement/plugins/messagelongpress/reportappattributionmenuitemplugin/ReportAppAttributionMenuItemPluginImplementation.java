package com.facebook.messaging.wellbeing.reportingenforcement.plugins.messagelongpress.reportappattributionmenuitemplugin;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attribution.AttributionReportFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import p000X.AbstractC165597oP;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0X0;
import p000X.C135276Vx;
import p000X.C181278g2;
import p000X.C18N;
import p000X.C18P;
import p000X.C22724AqU;
import p000X.C2A7;
import p000X.C2N6;
import p000X.EnumC113315Th;
import p000X.EnumC113335Tj;
import p000X.GD9;
import p000X.GE3;
import p000X.HRJ;

/* loaded from: classes7.dex */
public abstract class ReportAppAttributionMenuItemPluginImplementation {
    public static final void A00(C0X0 c0x0, FbUserSession fbUserSession, C02P c02p, HRJ hrj, EnumC113335Tj enumC113335Tj, GE3 ge3, Message message, C181278g2 c181278g2, ThreadSummary threadSummary, EnumC113315Th enumC113315Th) {
        String strA0T;
        C18P.A1J(c181278g2, c02p);
        if (!c181278g2.A00(message)) {
            ImmutableList immutableList = C2A7.A06;
            ContentAppAttribution contentAppAttribution = message.A0A;
            if (contentAppAttribution == null || contentAppAttribution.A08 == null || c02p == C02P.A0G || (!c181278g2.A00(message))) {
                if (enumC113335Tj != null) {
                    ge3.A02(787560780, enumC113335Tj.serverLocation);
                    EnumC113335Tj enumC113335Tj2 = EnumC113335Tj.A14;
                    if (enumC113335Tj != enumC113335Tj2) {
                        hrj.DA1(c0x0, fbUserSession, enumC113335Tj, message, threadSummary, enumC113315Th);
                        return;
                    }
                    C135276Vx c135276Vx = (C135276Vx) hrj;
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                    boolean zA0k = ThreadKey.A0k(threadKeyA0b);
                    UserKey userKeyA0R = ThreadKey.A0R(threadKeyA0b);
                    if (zA0k) {
                        if (userKeyA0R == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (threadSummary.A0G != 0) {
                            enumC113335Tj2 = EnumC113335Tj.A0C;
                            strA0T = ThreadKey.A0T(ThreadKey.A0N(threadKeyA0b.A02, threadKeyA0b.A05));
                            GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
                            gd9A0b.A08 = enumC113315Th;
                            gd9A0b.A00 = enumC113335Tj2;
                            gd9A0b.A0B = strA0T;
                            C2N6.A07(strA0T, "objectId");
                            gd9A0b.A04 = threadKeyA0b;
                            gd9A0b.A05 = threadSummary;
                            gd9A0b.A07 = userKeyA0R;
                            gd9A0b.A03 = null;
                            FRXParams fRXParams = new FRXParams(gd9A0b);
                            c135276Vx.A05.A06(fbUserSession, enumC113335Tj2, threadKeyA0b, enumC113315Th, userKeyA0R.f3830id);
                            c135276Vx.A06.A03(c0x0, fbUserSession, fRXParams);
                            return;
                        }
                        enumC113335Tj2 = EnumC113335Tj.A0D;
                    } else if (userKeyA0R == null) {
                        throw AnonymousClass001.A0O();
                    }
                    strA0T = userKeyA0R.f3830id;
                    GD9 gd9A0b2 = AbstractC22360AkL.A0b(c135276Vx);
                    gd9A0b2.A08 = enumC113315Th;
                    gd9A0b2.A00 = enumC113335Tj2;
                    gd9A0b2.A0B = strA0T;
                    C2N6.A07(strA0T, "objectId");
                    gd9A0b2.A04 = threadKeyA0b;
                    gd9A0b2.A05 = threadSummary;
                    gd9A0b2.A07 = userKeyA0R;
                    gd9A0b2.A03 = null;
                    FRXParams fRXParams2 = new FRXParams(gd9A0b2);
                    c135276Vx.A05.A06(fbUserSession, enumC113335Tj2, threadKeyA0b, enumC113315Th, userKeyA0R.f3830id);
                    c135276Vx.A06.A03(c0x0, fbUserSession, fRXParams2);
                    return;
                }
                return;
            }
        }
        ContentAppAttribution contentAppAttribution2 = message.A0A;
        if (contentAppAttribution2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = contentAppAttribution2.A08;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AttributionReportFragment attributionReportFragment = new AttributionReportFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(AbstractC93724aA.A00(30), str);
        attributionReportFragment.setArguments(bundleA0G);
        attributionReportFragment.A0x(c0x0, "report_attribution_fragment");
    }

    public static final void A01(Message message, ThreadSummary threadSummary) {
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(AbstractC165597oP.A00(230), "admin");
        ThreadKey threadKey = threadSummary.A0g;
        String strValueOf = String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null);
        String strA0y = AbstractC22353AkE.A0y(threadSummary);
        String strA0x = AbstractC22353AkE.A0x(threadSummary.A0i);
        ParticipantInfo participantInfo = message.A0L;
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, strA0y, strA0x, participantInfo != null ? participantInfo.A0G.f3830id : null, AbstractC76793hO.A00(215), "more_actions_menu", AbstractC22351AkC.A00(709), "thread_view", null, mapA0w));
    }
}
