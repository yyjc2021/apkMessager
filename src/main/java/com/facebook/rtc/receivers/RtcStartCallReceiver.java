package com.facebook.rtc.receivers;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.interfaces.RtcCallVideoOptions;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC165627oS;
import p000X.AbstractC193689Ce;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC78323kT;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0NL;
import p000X.C191188zH;
import p000X.C1929998q;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C34352GJm;
import p000X.C40531pn;
import p000X.C49W;
import p000X.C55322dd;
import p000X.C56332fO;
import p000X.C78343kV;
import p000X.C8JM;
import p000X.EnumC78313kS;
import p000X.InterfaceC22288Aj8;

/* loaded from: classes5.dex */
public final class RtcStartCallReceiver extends AbstractC193689Ce {
    public RtcStartCallReceiver() {
        super("RTC_DECLINE_CALL_ACTION", "ROOMS_SPEAKEASY_NOTIFICATION_JOIN_ROOM_ACTION", "RTC_MEETUPS_NOTIFICATION_DISMISS_ACTION");
    }

    @Override // p000X.AbstractC193689Ce
    public void A07(Context context, Intent intent, C0NL c0nl, String str) {
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0j(1, intent, c0nl, str);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        AbstractC272018e.A05(68444);
        C49W c49wA0w = AbstractC165627oS.A0w(fbUserSessionA08);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA08, 68187);
        InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) AbstractC29061Hl.A06(fbUserSessionA08, 65971);
        int iHashCode = str.hashCode();
        if (iHashCode != -2057557849) {
            if (iHashCode != -705976141) {
                if (iHashCode == 1550914640 && str.equals("RTC_DECLINE_CALL_ACTION")) {
                    if (((C40531pn) c49wA0w).A0Q) {
                        C8JM.A09((C8JM) C273418w.A0D(c273418wA02), "room_ringback_declined", null, "notification");
                        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s.", "room_ringback_declined");
                    }
                    AbstractC78323kT.A00(EnumC78313kS.A0K, null, intent.getStringExtra("LOCAL_CALL_ID"), null, null);
                    ((C191188zH) interfaceC22288Aj8).BfQ("DECLINE_CALL", ImmutableMap.m424of((Object) "tag_incomingCallSurface", (Object) "INCOMING_CALL_NOTIFICATION"));
                    C1929998q.A00(fbUserSessionA08, "RTC_DECLINE_CALL_ACTION received");
                    return;
                }
            } else if (str.equals("RTC_MEETUPS_NOTIFICATION_DISMISS_ACTION")) {
                String stringExtra = intent.getStringExtra("CONFERENCE_NAME");
                if (stringExtra == null) {
                    throw AnonymousClass001.A0R("Object is null!");
                }
                String stringExtra2 = intent.getStringExtra("VIDEO_CHAT_LINK");
                if (stringExtra2 == null) {
                    throw AnonymousClass001.A0R("Object is null!");
                }
                C56332fO c56332fOA00 = C8JM.A00((C8JM) AbstractC29061Hl.A06(fbUserSessionA08, 68187), "meetup_notification_dismissed");
                if (c56332fOA00 != null) {
                    c56332fOA00.A0C("links_surface", "vcl_meetups_notification");
                    c56332fOA00.A0C("links_link_url", stringExtra2);
                    c56332fOA00.A0C("conference_name", stringExtra);
                    c56332fOA00.Beo();
                }
                C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. surface: %s. link: %s", "meetup_notification_dismissed", "vcl_meetups_notification", stringExtra2);
                return;
            }
        } else if (str.equals("ROOMS_SPEAKEASY_NOTIFICATION_JOIN_ROOM_ACTION")) {
            String stringExtra3 = intent.getStringExtra("VIDEO_CHAT_LINK");
            if (stringExtra3 == null) {
                throw AnonymousClass001.A0R("Object is null!");
            }
            String stringExtra4 = intent.getStringExtra("EXTRA_VIDEO_CHAT_LINK_NOTIF_TAG");
            if (Build.VERSION.SDK_INT <= 30) {
                context.sendBroadcast(AnonymousClass001.A08("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            }
            new C55322dd(context).A00.cancel(stringExtra4, 10067);
            ((C8JM) AbstractC29061Hl.A06(fbUserSessionA08, 68187)).A08.A03(stringExtra3, "vcl_meetups_notification");
            C34352GJm c34352GJm = (C34352GJm) AbstractC272018e.A05(131302);
            Uri uriA0F = AbstractC93734aB.A0F(stringExtra3);
            RtcCallVideoOptions rtcCallVideoOptions = new RtcCallVideoOptions(true, false);
            C24750yX.A0G(fbUserSessionA08, 0);
            c34352GJm.A01(context, intent, uriA0F, fbUserSessionA08, rtcCallVideoOptions, null, 0, "vcl_meetups_notification", null, null, null, true, true);
            return;
        }
        C78343kV.A03.A08("RtcStartCallReceiver", "Unknown action for onReceive %s", str);
    }
}
