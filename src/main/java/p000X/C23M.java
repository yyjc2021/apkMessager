package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.23M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C23M {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C23M[] A01;
    public static final C23M A02;
    public static final C23M A03;
    public static final C23M A04;
    public static final C23M A05;
    public static final C23M A06;

    static {
        C23M c23m = new C23M("CONNECTED", 0);
        A02 = c23m;
        C23M c23m2 = new C23M("CONNECTED_CAPTIVE_PORTAL", 1);
        A03 = c23m2;
        C23M c23m3 = new C23M("CONNECTING", 2);
        A04 = c23m3;
        C23M c23m4 = new C23M("WAITING_TO_CONNECT", 3);
        A06 = c23m4;
        C23M c23m5 = new C23M("NO_INTERNET", 4);
        A05 = c23m5;
        C23M[] c23mArr = {c23m, c23m2, c23m3, c23m4, c23m5};
        A01 = c23mArr;
        A00 = AbstractC269016z.A00(c23mArr);
    }

    public C23M(String str, int i) {
    }

    public static C23M valueOf(String str) {
        return (C23M) Enum.valueOf(C23M.class, str);
    }

    public static C23M[] values() {
        return (C23M[]) A01.clone();
    }
}
