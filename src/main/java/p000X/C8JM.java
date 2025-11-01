package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8JM */
/* loaded from: classes5.dex */
public final class C8JM {
    public long A00;
    public String A01;
    public final FbUserSession A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C40561pr A07;
    public final C8JN A08;
    public final C49W A09;
    public final C273418w A0A;

    public C8JM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A0A = C273518x.A00(65754);
        this.A05 = C273518x.A00(16831);
        this.A06 = C273318u.A00(66849);
        this.A01 = "";
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66479);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 69138);
        this.A09 = (C49W) C1C7.A02(null, fbUserSession, 65713);
        this.A07 = (C40561pr) C1C7.A02(null, fbUserSession, 68177);
        this.A08 = new C8JN(this);
    }

    public static final C56332fO A00(C8JM c8jm, String str) {
        EnumC32488FMg enumC32488FMg;
        C56332fO c56332fO = new C56332fO(AbstractC187008qz.A02(), 221);
        if (!C0JZ.A00(c56332fO)) {
            return null;
        }
        c56332fO.A0C("links_event_name", str);
        c56332fO.A0B("event_fire_timestamp_client", Long.valueOf(SystemClock.elapsedRealtime()));
        C49W c49w = c8jm.A09;
        if (c49w.BV1()) {
            C40531pn c40531pn = (C40531pn) c49w;
            c56332fO.A0C("local_call_id", c40531pn.A0j);
            ThreadKey threadKey = c40531pn.A05;
            if (threadKey != null) {
                c56332fO.A0C("thread_type", threadKey.A1L() ? "group" : ThreadKey.A0q(threadKey) ? "canonical" : "");
            }
            String str2 = c40531pn.A0F;
            if (str2.length() != 0) {
                c56332fO.A0C("server_info_data", str2);
            }
        }
        VideoChatLink videoChatLink = ((C40611px) c8jm.A04.get()).A01;
        if (videoChatLink != null && (enumC32488FMg = videoChatLink.A04) != null) {
            c56332fO.A0C("client_lock_status", enumC32488FMg.toString());
        }
        String strA02 = A02(c8jm);
        if (strA02 != null) {
            c56332fO.A0C("links_link_url", strA02);
        }
        c56332fO.A0C("funnel_session_id", c8jm.A08.A02());
        c56332fO.A0B("client_mono_time_ms", Long.valueOf(A01(c8jm).now()));
        return c56332fO;
    }

    public static final C0Js A01(C8JM c8jm) {
        return (C0Js) C273418w.A0D(c8jm.A0A);
    }

    public static final String A02(C8JM c8jm) {
        return ((C40611px) c8jm.A04.get()).A09();
    }

    public static void A03(C62112rg c62112rg, C8JM c8jm) {
        c62112rg.A7f("funnel_session_id", c8jm.A08.A02());
        c62112rg.A6X("client_mono_time_ms", Long.valueOf(A01(c8jm).now()));
    }

    public static void A04(C62112rg c62112rg, C8JM c8jm) {
        EnumC32488FMg enumC32488FMg;
        VideoChatLink videoChatLink = ((C40611px) c8jm.A04.get()).A01;
        if (videoChatLink == null || (enumC32488FMg = videoChatLink.A04) == null) {
            return;
        }
        c62112rg.A7f("client_lock_status", enumC32488FMg.toString());
    }

    public static void A05(C62112rg c62112rg, C8JM c8jm) {
        String strA02 = A02(c8jm);
        if (strA02 != null) {
            c62112rg.A7f("links_link_url", strA02);
        }
    }

    @NeverInline
    public static final void A06(C8JM c8jm, String str) {
        C56332fO c56332fOA00 = A00(c8jm, str);
        if (c56332fOA00 != null) {
            c56332fOA00.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s.", str);
    }

    @NeverInline
    public static void A07(C8JM c8jm, String str, String str2) {
        C56332fO c56332fOA00 = A00(c8jm, str);
        if (c56332fOA00 != null) {
            c56332fOA00.A0C("links_link_url", str2);
            c56332fOA00.Beo();
        }
    }

    public static final void A08(C8JM c8jm, String str, String str2) {
        C62112rg c62112rgA02 = AbstractC187008qz.A02();
        if (c62112rgA02.isSampled()) {
            AbstractC165637oT.A1B(c62112rgA02, str);
            C49W c49w = c8jm.A09;
            if (c49w.BV1()) {
                C40531pn c40531pn = (C40531pn) c49w;
                AbstractC165647oU.A10(c62112rgA02, c40531pn);
                AbstractC165637oT.A1A(c62112rgA02, c40531pn);
            }
            A04(c62112rgA02, c8jm);
            A05(c62112rgA02, c8jm);
            A03(c62112rgA02, c8jm);
            c62112rgA02.A6Z("event_details", ImmutableMap.m424of((Object) "notif_type", (Object) "muted_by_another_user"));
            c62112rgA02.A7u("targeted_user_ids", ImmutableList.m411of((Object) str2));
            c62112rgA02.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. ParticipantIdOfIssuer: %s.", str, str2);
    }

    public static void A09(C8JM c8jm, String str, String str2, String str3) {
        C56332fO c56332fOA00 = A00(c8jm, str);
        if (c56332fOA00 != null) {
            c56332fOA00.A0C("links_link_url", str2);
            c56332fOA00.A0C("links_surface", str3);
            c56332fOA00.Beo();
        }
    }

    public static final void A0A(C8JM c8jm, String str, String str2, String str3, String str4) {
        boolean z;
        C62112rg c62112rgA02 = AbstractC187008qz.A02();
        if (c62112rgA02.isSampled()) {
            AbstractC165637oT.A1B(c62112rgA02, "mute_tap");
            z = true;
            C49W c49w = c8jm.A09;
            if (c49w.BV1()) {
                C40531pn c40531pn = (C40531pn) c49w;
                AbstractC165647oU.A10(c62112rgA02, c40531pn);
                AbstractC165637oT.A1A(c62112rgA02, c40531pn);
            }
            A04(c62112rgA02, c8jm);
            A05(c62112rgA02, c8jm);
            A03(c62112rgA02, c8jm);
            c62112rgA02.A7f("links_surface", str);
            c62112rgA02.A6Z("event_details", ImmutableMap.m424of((Object) "button_type", (Object) str2));
        } else {
            z = false;
        }
        if (str3 != null) {
            if (z) {
                c62112rgA02.A7u("targeted_user_ids", ImmutableList.m411of((Object) str3));
                c62112rgA02.Beo();
            }
        } else if (z) {
            c62112rgA02.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", str4, C18N.A1Z());
    }

    public static final boolean A0B(C8JM c8jm) {
        return ((C40611px) c8jm.A04.get()).A01 == null;
    }

    public final void A0C(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (A0B(this)) {
            return;
        }
        C56332fO c56332fOA00 = A00(this, "rooms_cancel_ring_and_add_people_tap");
        if (c56332fOA00 != null) {
            c56332fOA00.A0C("links_surface", str2);
            c56332fOA00.A0D("targeted_user_ids", ImmutableList.m411of((Object) str));
            c56332fOA00.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. Surface: %s, TargetUserIds: %s", "rooms_cancel_ring_and_add_people_tap", str2, str);
    }

    public final void A0D(String str, String str2) {
        String strA00 = ECE.A00(732);
        C56332fO c56332fOA00 = A00(this, "link_sent");
        if (c56332fOA00 != null) {
            c56332fOA00.A0C("links_link_url", str);
            c56332fOA00.A0C("links_share_to", str2);
            c56332fOA00.A0C("links_surface", strA00);
            c56332fOA00.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. url: %s. sharedTo: %s. surface: %s", "link_sent", str, str2, strA00);
    }

    public final void A0E(String str, String str2, String str3, String str4) {
        C62112rg c62112rgA02 = AbstractC187008qz.A02();
        if (c62112rgA02.isSampled()) {
            AbstractC165637oT.A1B(c62112rgA02, "error");
            C49W c49w = this.A09;
            if (c49w.BV1()) {
                C40531pn c40531pn = (C40531pn) c49w;
                AbstractC165647oU.A10(c62112rgA02, c40531pn);
                AbstractC165637oT.A1A(c62112rgA02, c40531pn);
            }
            A04(c62112rgA02, this);
            A05(c62112rgA02, this);
            A03(c62112rgA02, this);
            C0M4 c0m4 = this.A05.A00;
            c62112rgA02.A6Z("event_details", ImmutableMap.m425of((Object) AnonymousClass000.A00(316), (Object) ((FbDataConnectionManager) c0m4.get()).A07(), (Object) "network_bandwidth", (Object) ((FbDataConnectionManager) c0m4.get()).A04().toString()));
            c62112rgA02.A7f("links_error_type", str);
            c62112rgA02.A7f("links_error_details", str2);
            c62112rgA02.A7f("links_link_url", str3);
            c62112rgA02.A7f("links_surface", str4);
            c62112rgA02.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. errorType: %s. details: %s. url: %s. surface: %s.", "error", str, str2, str3, str4);
    }
}
