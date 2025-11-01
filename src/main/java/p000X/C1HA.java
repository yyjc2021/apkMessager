package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1HA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1HA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C1HA[] A01;
    public static final C1HA A02;
    public static final C1HA A03;
    public static final C1HA A04;
    public static final C1HA A05;
    public static final C1HA A06;

    static {
        C1HA c1ha = new C1HA("VERBOSE", 0);
        A05 = c1ha;
        C1HA c1ha2 = new C1HA("DEBUG", 1);
        A02 = c1ha2;
        C1HA c1ha3 = new C1HA("WARNING", 2);
        A06 = c1ha3;
        C1HA c1ha4 = new C1HA("ERROR", 3);
        A03 = c1ha4;
        C1HA c1ha5 = new C1HA("FATAL", 4);
        A04 = c1ha5;
        C1HA[] c1haArr = {c1ha, c1ha2, c1ha3, c1ha4, c1ha5};
        A01 = c1haArr;
        A00 = AbstractC269016z.A00(c1haArr);
    }

    public C1HA(String str, int i) {
    }

    public static C1HA valueOf(String str) {
        return (C1HA) Enum.valueOf(C1HA.class, str);
    }

    public static C1HA[] values() {
        return (C1HA[]) A01.clone();
    }
}
