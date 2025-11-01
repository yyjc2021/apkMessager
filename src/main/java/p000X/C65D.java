package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.65D, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C65D {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C65D[] A01;
    public static final C65D A02;
    public static final C65D A03;
    public static final C65D A04;
    public final String value;

    static {
        C65D c65d = new C65D("INBOX", 0, "inbox_ads");
        A03 = c65d;
        C65D c65d2 = new C65D("DETAIL_VIEW", 1, "ads_details_extension");
        A02 = c65d2;
        C65D c65d3 = new C65D("MEDIA_VIEWER", 2, "media_viewer");
        A04 = c65d3;
        C65D[] c65dArr = {c65d, c65d2, c65d3};
        A01 = c65dArr;
        A00 = AbstractC269016z.A00(c65dArr);
    }

    public C65D(String str, int i, String str2) {
        this.value = str2;
    }

    public static C65D valueOf(String str) {
        return (C65D) Enum.valueOf(C65D.class, str);
    }

    public static C65D[] values() {
        return (C65D[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
