package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1IC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1IC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C1IC[] A01;
    public static final C1IC A02;
    public static final C1IC A03;
    public static final C1IC A04;
    public static final C1IC A05;
    public static final C1IC A06;
    public static final C1IC A07;
    public static final C1IC A08;

    static {
        C1IC c1ic = new C1IC("COLD_START", 0);
        A02 = c1ic;
        C1IC c1ic2 = new C1IC("OTHER_STARTUP", 1);
        A03 = c1ic2;
        C1IC c1ic3 = new C1IC("THREAD_NAVIGATION", 2);
        A07 = c1ic3;
        C1IC c1ic4 = new C1IC("SEND_SPEED", 3);
        A06 = c1ic4;
        C1IC c1ic5 = new C1IC("SCROLL", 4);
        A05 = c1ic5;
        C1IC c1ic6 = new C1IC("RTC", 5);
        A04 = c1ic6;
        C1IC c1ic7 = new C1IC("UNCATEGORIZED", 6);
        A08 = c1ic7;
        C1IC[] c1icArr = {c1ic, c1ic2, c1ic3, c1ic4, c1ic5, c1ic6, c1ic7};
        A01 = c1icArr;
        A00 = AbstractC269016z.A00(c1icArr);
    }

    public C1IC(String str, int i) {
    }

    public static C1IC valueOf(String str) {
        return (C1IC) Enum.valueOf(C1IC.class, str);
    }

    public static C1IC[] values() {
        return (C1IC[]) A01.clone();
    }
}
