package p000X;

import android.net.Uri;
import android.os.Handler;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.8JN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8JN {
    public C4BO A00;
    public String A01 = AbstractC066106z.A00().toString();
    public final /* synthetic */ C8JM A02;

    public C8JN(C8JM c8jm) {
        this.A02 = c8jm;
    }

    public static final String A00(Uri uri, C8JN c8jn) {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderQuery;
        Uri uriBuild;
        String string;
        C8JM c8jm = c8jn.A02;
        long jNow = C8JM.A01(c8jm).now();
        String str = "";
        if (uri != null && (builderBuildUpon = uri.buildUpon()) != null && (builderQuery = builderBuildUpon.query("")) != null && (uriBuild = builderQuery.build()) != null && (string = uriBuild.toString()) != null) {
            str = string;
        }
        if (C24750yX.areEqual(c8jm.A01, str) && jNow - c8jm.A00 < 1000) {
            return "recreate_session_id_request_too_soon";
        }
        if (((C40531pn) c8jm.A09).A00 != 0) {
            return "reusing_session_id_call_in_progress";
        }
        return null;
    }

    public static final void A01(Uri uri, C8JN c8jn, String str) {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderQuery;
        Uri uriBuild;
        String string;
        C8JM c8jm = c8jn.A02;
        long jNow = C8JM.A01(c8jm).now();
        String str2 = "";
        if (uri != null && (builderBuildUpon = uri.buildUpon()) != null && (builderQuery = builderBuildUpon.query("")) != null && (uriBuild = builderQuery.build()) != null && (string = uriBuild.toString()) != null) {
            str2 = string;
        }
        if (((C40531pn) c8jm.A09).A00 == 0) {
            String strA05 = str != null ? C24750yX.A05(str, 0, Math.min(str.length(), 100)) : null;
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Funnel Session Id is %s", strA05);
            synchronized (c8jn) {
                if (strA05 != null) {
                    c8jn.A01 = strA05;
                    c8jm.A01 = str2;
                    c8jm.A00 = jNow;
                } else {
                    c8jm.A01 = str2;
                    c8jm.A00 = jNow;
                }
            }
            synchronized (c8jn) {
                if (c8jn.A00 == null) {
                    C21218ACz c21218ACz = new C21218ACz(c8jn, c8jm);
                    c8jn.A00 = c21218ACz;
                    c8jm.A07.A03(c21218ACz, C18170lm.A00);
                }
            }
            if (strA05 != null) {
                C208049uC c208049uC = (C208049uC) c8jm.A03.get();
                AbstractC12450a4.A00(c208049uC.A05);
                C19510oB.A06(AbstractC19630oQ.A9o, strA05);
                Handler handler = c208049uC.A01;
                Runnable runnable = c208049uC.A06;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }
        }
    }

    public final synchronized String A02() {
        return this.A01;
    }

    public final void A03(String str, String str2) {
        String str3;
        ImmutableMap immutableMapM424of;
        String queryParameter;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        String strA00 = A00(uriA04, this);
        if (strA00 == null) {
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            if (uriA042 == null || (queryParameter = uriA042.getQueryParameter("funnel_session_id")) == null || queryParameter.length() == 0) {
                C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Creating New Funnel Session Id", C18N.A1Z());
                A01(uriA042, this, C18O.A0e());
            } else {
                A01(uriA042, this, queryParameter);
            }
            str3 = "room_join_tap";
            immutableMapM424of = null;
        } else {
            str3 = "room_join_tap_duplicate";
            immutableMapM424of = ImmutableMap.m424of((Object) "room_reuse_session_id_reason", (Object) strA00);
        }
        C8JM c8jm = this.A02;
        C62112rg c62112rgA02 = AbstractC187008qz.A02();
        if (c62112rgA02.isSampled()) {
            AbstractC165637oT.A1B(c62112rgA02, str3);
            C49W c49w = c8jm.A09;
            if (c49w.BV1()) {
                C40531pn c40531pn = (C40531pn) c49w;
                AbstractC165647oU.A10(c62112rgA02, c40531pn);
                AbstractC165637oT.A1A(c62112rgA02, c40531pn);
            }
            C8JM.A04(c62112rgA02, c8jm);
            C8JM.A05(c62112rgA02, c8jm);
            C8JM.A03(c62112rgA02, c8jm);
            c62112rgA02.A6Z("event_details", immutableMapM424of);
            c62112rgA02.A7f("links_link_url", str);
            c62112rgA02.A7f("links_surface", str2);
            c62112rgA02.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s, url: %s, Surface: %s", str3, str, str2);
    }
}
