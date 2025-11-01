package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Locale;
import java.util.UUID;

/* renamed from: X.IXu */
/* loaded from: classes8.dex */
public final class C38757IXu extends AbstractC37739Hvr {
    public EnumC40052IzS A00;
    public EnumC40040IzG A01;
    public FbUserSession A02;
    public C0M4 A03;

    public static void A00(C62112rg c62112rg, C38757IXu c38757IXu, String str) {
        c62112rg.A7f("event", str);
        c62112rg.A5q(c38757IXu.A00, Property.SYMBOL_Z_ORDER_SOURCE);
        c62112rg.A5q(c38757IXu.A01, "surface");
        String upperCase = ((JB3) c38757IXu).A02;
        if (upperCase == null) {
            upperCase = UUID.randomUUID().toString().toUpperCase(Locale.US);
            ((JB3) c38757IXu).A02 = upperCase;
        }
        c62112rg.A7f("map_session_id", upperCase);
    }

    @Override // p000X.JB3
    public void A03() {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), C18M.A00(1472));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, this, "LIVE_MAP_VIEW_SCREEN_HIDDEN");
            c62112rgA0A.A0D("is_live_location_mapview");
            c62112rgA0A.A6X(C18M.A00(249), Long.valueOf(((JB3) this).A00 > 0 ? Calendar.getInstance().getTimeInMillis() - ((JB3) this).A00 : 0L));
            c62112rgA0A.Beo();
        }
        super.A03();
    }

    @Override // p000X.JB3
    public void A04() {
        super.A04();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), C18M.A00(1474));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, this, "LIVE_MAP_VIEW_SCREEN_SHOWN");
            c62112rgA0A.A0D("is_live_location_mapview");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.AbstractC37739Hvr
    public void A05() {
        super.A05();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), C18M.A00(1476));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, this, "LIVE_MAP_VIEW_SEND_PIN_ERROR");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.AbstractC37739Hvr
    public void A06() {
        super.A06();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), C18M.A00(1475));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, this, "LIVE_MAP_VIEW_SEND_PIN_COMPLETED");
            c62112rgA0A.A0D("is_live_location_mapview");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.AbstractC37739Hvr
    public void A07() {
        super.A07();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), "live_map_view_send_place_completed");
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, this, "LIVE_MAP_VIEW_SEND_PLACE_COMPLETED");
            c62112rgA0A.A0D("is_live_location_mapview");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.AbstractC37739Hvr
    public void A08() {
        super.A08();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), C18M.A00(1471));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, this, "LIVE_MAP_VIEW_RECENTER_CLICKED");
            c62112rgA0A.A0D("is_live_location_mapview");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.AbstractC37739Hvr
    public void A09(LiveLocationSession liveLocationSession) {
        super.A09(liveLocationSession);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), C18M.A00(1469));
        if (!c62112rgA0A.isSampled() || liveLocationSession.A0A) {
            return;
        }
        A00(c62112rgA0A, this, "LIVE_MAP_VIEW_LIVE_LOCATION_STARTED");
        c62112rgA0A.A6X("location_share_id", AbstractC36439HSu.A0n(c62112rgA0A, liveLocationSession, ((AbstractC37739Hvr) this).A00));
        c62112rgA0A.A6X("expiration_time_ms", Long.valueOf(liveLocationSession.A01));
        c62112rgA0A.A0D("is_live_location_mapview");
        c62112rgA0A.A5N("is_sharing", Boolean.valueOf(JDI.A00(liveLocationSession)));
        c62112rgA0A.A7f("message_id", liveLocationSession.A06);
        c62112rgA0A.Beo();
    }

    @Override // p000X.AbstractC37739Hvr
    public void A0A(LiveLocationSession liveLocationSession) {
        super.A0A(liveLocationSession);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), C18M.A00(1470));
        if (c62112rgA0A.isSampled()) {
            A00(c62112rgA0A, this, "LIVE_MAP_VIEW_LIVE_LOCATION_STOPPED");
            c62112rgA0A.A6X("location_share_id", AbstractC36439HSu.A0n(c62112rgA0A, liveLocationSession, ((AbstractC37739Hvr) this).A00));
            c62112rgA0A.A6X("expiration_time_ms", Long.valueOf(liveLocationSession.A01));
            c62112rgA0A.A0D("is_live_location_mapview");
            c62112rgA0A.A5N("is_sharing", Boolean.valueOf(JDI.A00(liveLocationSession)));
            c62112rgA0A.A7f("message_id", liveLocationSession.A06);
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.AbstractC37739Hvr
    public void A0B(LiveLocationSession liveLocationSession, ImmutableList immutableList, String str) {
        String str2;
        super.A0B(liveLocationSession, immutableList, str);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A03), C18M.A00(1473));
        if (c62112rgA0A.isSampled()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG it = immutableList.iterator();
            long j = 0;
            while (it.hasNext()) {
                LiveLocationSharer liveLocationSharer = (LiveLocationSharer) it.next();
                long j2 = liveLocationSharer.A00;
                if (j2 == -1 || j2 > jCurrentTimeMillis) {
                    long j3 = jCurrentTimeMillis - liveLocationSharer.A01.A04;
                    if (j3 > 0 && j3 < 3600000) {
                        C18N.A1R(arrayListA0t, j3);
                        j += j3;
                    }
                }
            }
            if (arrayListA0t.isEmpty()) {
                return;
            }
            Collections.sort(arrayListA0t);
            long size = j / arrayListA0t.size();
            int iFloor = (int) Math.floor(arrayListA0t.size() / 2);
            long jA07 = arrayListA0t.size() % 2 != 0 ? AnonymousClass001.A07(arrayListA0t.get(iFloor)) : (AnonymousClass001.A07(arrayListA0t.get(iFloor - 1)) + AnonymousClass001.A07(arrayListA0t.get(iFloor))) / 2;
            Long l = (Long) arrayListA0t.get(0);
            Long l2 = (Long) arrayListA0t.get(ECF.A06(arrayListA0t));
            Long lA0c = str != null ? C18O.A0c(C18O.A0g(C8A2.A01(str))) : null;
            C1F6 c1f6 = new C1F6();
            if (liveLocationSession != null && (str2 = liveLocationSession.A06) != null) {
                c1f6.A08(str2);
            }
            A00(c62112rgA0A, this, "LIVE_MAP_VIEW_SCREEN_REFRESHED");
            c62112rgA0A.A0D("is_live_location_mapview");
            c62112rgA0A.A6X("sharers_count", C18N.A0l(immutableList.size()));
            c62112rgA0A.A6X("avg_staleness_ms", Long.valueOf(size));
            c62112rgA0A.A6X("med_staleness_ms", Long.valueOf(jA07));
            c62112rgA0A.A6X("min_staleness_ms", l);
            c62112rgA0A.A6X("max_staleness_ms", l2);
            c62112rgA0A.A6X("thread_key", lA0c);
            c62112rgA0A.A5N("is_sharing", Boolean.valueOf(liveLocationSession != null && JDI.A00(liveLocationSession)));
            c62112rgA0A.A7a(AbstractC165597oP.A00(23), c1f6.build());
            c62112rgA0A.Beo();
        }
    }
}
