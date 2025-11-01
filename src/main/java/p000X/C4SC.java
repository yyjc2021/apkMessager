package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4SC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4SC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C4SC[] A01;
    public static final C4SC A02;
    public static final C4SC A03;
    public final int intMode;

    static {
        C4SC c4sc = new C4SC("ACTIVE", 0, 0);
        A02 = c4sc;
        C4SC c4sc2 = new C4SC("PASSIVE", 1, 1);
        A03 = c4sc2;
        C4SC[] c4scArr = {c4sc, c4sc2, new C4SC("STALE", 2, 2)};
        A01 = c4scArr;
        A00 = AbstractC269016z.A00(c4scArr);
    }

    public C4SC(String str, int i, int i2) {
        this.intMode = i2;
    }

    public static C4SC valueOf(String str) {
        return (C4SC) Enum.valueOf(C4SC.class, str);
    }

    public static C4SC[] values() {
        return (C4SC[]) A01.clone();
    }
}
