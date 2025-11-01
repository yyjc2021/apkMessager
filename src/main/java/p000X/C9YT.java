package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YT[] A01;
    public static final C9YT A02;
    public static final C9YT A03;
    public static final C9YT A04;
    public static final C9YT A05;
    public final String directionCurationSurface;

    static {
        C9YT c9yt = new C9YT("TAM_STATIC_LOCATION_XMA", 0, "tam_static_location_xma");
        A05 = c9yt;
        C9YT c9yt2 = new C9YT("LOCATION_XMA", 1, "messenger_location_map_view");
        A03 = c9yt2;
        C9YT c9yt3 = new C9YT("PLACES_TOGETHER_XMA", 2, "omni_m_places_view");
        A04 = c9yt3;
        C9YT c9yt4 = new C9YT("EVENT_DETAIL", 3, "messegner_event_detail_map_view");
        A02 = c9yt4;
        C9YT[] c9ytArr = {c9yt, c9yt2, c9yt3, c9yt4, new C9YT("LWEVENTS_SETTINGS", 4, "lightweight_events_location_map_view")};
        A01 = c9ytArr;
        A00 = AbstractC269016z.A00(c9ytArr);
    }

    public C9YT(String str, int i, String str2) {
        this.directionCurationSurface = str2;
    }

    public static C9YT valueOf(String str) {
        return (C9YT) Enum.valueOf(C9YT.class, str);
    }

    public static C9YT[] values() {
        return (C9YT[]) A01.clone();
    }
}
