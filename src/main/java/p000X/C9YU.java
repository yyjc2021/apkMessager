package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YU[] A01;
    public static final C9YU A02;
    public static final C9YU A03;
    public static final C9YU A04;
    public static final C9YU A05;
    public final Number type;

    static {
        C9YU c9yu = new C9YU(0, "META_IAP_PURCHASES_DISABLED", 0);
        A05 = c9yu;
        C9YU c9yu2 = new C9YU(2, "ANDROID_BILLING_CLIENT_NOT_READY", 1);
        A02 = c9yu2;
        C9YU c9yu3 = new C9YU(3, "ANDROID_CANNOT_CONNECT_PLAY_STORE", 2);
        A03 = c9yu3;
        C9YU c9yu4 = new C9YU(4, "META_COUNTRY_BLOCKLISTED", 3);
        A04 = c9yu4;
        C9YU[] c9yuArr = {c9yu, c9yu2, c9yu3, c9yu4};
        A01 = c9yuArr;
        A00 = AbstractC269016z.A00(c9yuArr);
    }

    public C9YU(Number number, String str, int i) {
        this.type = number;
    }

    public static C9YU valueOf(String str) {
        return (C9YU) Enum.valueOf(C9YU.class, str);
    }

    public static C9YU[] values() {
        return (C9YU[]) A01.clone();
    }
}
