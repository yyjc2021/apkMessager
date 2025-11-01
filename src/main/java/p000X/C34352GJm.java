package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.rtc.links.join.JoinVideoChatActivity;
import com.facebook.rtc.interfaces.LinkLogMetadata;
import com.facebook.rtc.interfaces.RtcCallVideoOptions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GJm */
/* loaded from: classes7.dex */
public final class C34352GJm {
    public final C273418w A00 = C273318u.A00(131303);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(Context context, Intent intent, Uri uri, FbUserSession fbUserSession, C34352GJm c34352GJm, RtcCallVideoOptions rtcCallVideoOptions, ImmutableList immutableList, Integer num, String str, String str2, String str3, ArrayList arrayList, int i, boolean z, boolean z2) {
        ImmutableMap immutableMapM424of;
        String str4;
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 68187);
        if (((FbUserSessionImpl) fbUserSession).A04) {
            C273418w.A0G(c34352GJm.A00);
        }
        C8JN c8jn = ((C8JM) c29931LmA0L.get()).A08;
        String queryParameter = uri.getQueryParameter("funnel_session_id");
        String strA03 = C24750yX.A03(uri.buildUpon().query("").build());
        String strA00 = C8JN.A00(uri, c8jn);
        if (queryParameter == null || queryParameter.length() == 0) {
            if (strA00 == null) {
                C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", AbstractC165597oP.A00(304), new Object[0]);
                C8JN.A01(uri, c8jn, C18O.A0e());
                immutableMapM424of = null;
                str4 = "public_link_opened";
            } else {
                immutableMapM424of = ImmutableMap.m424of((Object) AbstractC165597oP.A00(714), (Object) strA00);
                str4 = "public_link_opened_duplicate";
            }
            C8JM c8jm = c8jn.A02;
            C62112rg c62112rgA02 = AbstractC187008qz.A02();
            if (c62112rgA02.isSampled()) {
                AbstractC165637oT.A1B(c62112rgA02, str4);
                C49W c49w = c8jm.A09;
                if (c49w.BV1()) {
                    C40531pn c40531pn = (C40531pn) c49w;
                    AbstractC165647oU.A10(c62112rgA02, c40531pn);
                    AbstractC165637oT.A1A(c62112rgA02, c40531pn);
                }
                C8JM.A04(c62112rgA02, c8jm);
                String strA02 = C8JM.A02(c8jm);
                if (strA02 != null) {
                    c62112rgA02.A7f("links_link_url", strA02);
                }
                c62112rgA02.A7f("funnel_session_id", c8jm.A08.A02());
                c62112rgA02.A6X("client_mono_time_ms", Long.valueOf(C8JM.A01(c8jm).now()));
                c62112rgA02.A6Z("event_details", immutableMapM424of);
                c62112rgA02.A7f("links_link_url", strA03);
                c62112rgA02.A7f("links_surface", str);
                c62112rgA02.Beo();
            }
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. url: %s, Surface: %s", str4, strA03, str);
        } else {
            C8JN.A01(uri, c8jn, queryParameter);
        }
        LinkLogMetadata linkLogMetadataA00 = AbstractC33529Fr8.A00.A00(intent != null ? intent.getExtras() : null);
        String strA032 = C24750yX.A03(uri.buildUpon().query("").build());
        C8JM.A07((C8JM) c29931LmA0L.get(), "milestone_join_session_start", strA032);
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s.", "milestone_join_session_start");
        C2N6.A06(linkLogMetadataA00);
        String str5 = linkLogMetadataA00.A01;
        String str6 = linkLogMetadataA00.A02;
        String str7 = linkLogMetadataA00.A05;
        long j = linkLogMetadataA00.A00;
        LinkLogMetadata linkLogMetadata = new LinkLogMetadata();
        linkLogMetadata.A01 = str5;
        linkLogMetadata.A02 = str6;
        linkLogMetadata.A03 = str;
        linkLogMetadata.A04 = null;
        linkLogMetadata.A05 = str7;
        linkLogMetadata.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean zEquals = str.equals("messenger");
        Intent intentA0E = C18N.A0E(context, JoinVideoChatActivity.class);
        Bundle bundleA04 = ECH.A04("linkUrl", strA032);
        if (str2 != null) {
            bundleA04.putString("originalUserId", str2);
        }
        bundleA04.putInt("linkType", i);
        bundleA04.putBoolean("bypassInterstitial", z2);
        bundleA04.putBoolean("shouldLaunchInVideoChatHead", false);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("isVideoEnabled", rtcCallVideoOptions.A01);
        bundleA0G.putBoolean("isSetByUser", rtcCallVideoOptions.A00);
        bundleA04.putBundle("rtcCallVideoOptions", bundleA0G);
        bundleA04.putBoolean("isNotification", z);
        bundleA04.putBoolean("isXMA", zEquals);
        if (arrayList != null) {
            bundleA04.putStringArrayList("expectedParticipantIds", arrayList);
        }
        if (num != null) {
            bundleA04.putInt("expectedParticipantCount", num.intValue());
        }
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putLong("perf_touch_up_mono_time_ms", linkLogMetadata.A00);
        bundleA0G2.putString("perf_touch_up_endpoint", linkLogMetadata.A05);
        bundleA0G2.putString("fb_app_id", linkLogMetadata.A01);
        bundleA0G2.putString("fb_app_version", linkLogMetadata.A02);
        bundleA04.putBundle("linkLogMetadata", bundleA0G2);
        if (immutableList != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                arrayListA0t.add(c4ggA0e.next());
            }
            bundleA04.putStringArrayList("userIdsToRing", arrayListA0t);
        }
        if (str3 != null) {
            bundleA04.putString("rtc_call_trigger", str3);
        }
        intentA0E.putExtras(bundleA04);
        if (z) {
            intentA0E.putExtra(AbstractC93724aA.A00(1253), z);
            intentA0E.addFlags(268435456);
        }
        AbstractC10200Or.A09(context, intentA0E);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final C1FJ A01(Context context, Intent intent, Uri uri, FbUserSession fbUserSession, RtcCallVideoOptions rtcCallVideoOptions, ImmutableList immutableList, Integer num, String str, String str2, String str3, ArrayList arrayList, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1Z = AbstractC22357AkI.A1Z(uri);
        String authority = uri.getAuthority();
        int i = 3;
        if (authority != null) {
            switch (authority.hashCode()) {
                case -364826023:
                    if (authority.equals("facebook.com")) {
                        i = 4;
                        break;
                    }
                    break;
                case 3294905:
                    if (authority.equals("m.me")) {
                        i = 2;
                        break;
                    }
                    break;
                case 1404265510:
                    if (authority.equals("messenger.com")) {
                        i = 1;
                        break;
                    }
                    break;
            }
        }
        A00(context, intent, uri, fbUserSession, this, rtcCallVideoOptions, immutableList, num, str, str2, str3, arrayList, i, z, z2);
        return AbstractC76803hP.A0E(zA1Z);
    }
}
