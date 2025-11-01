package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0AY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0AY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C0AY[] A01;
    public static final C0AY A02;
    public static final C0AY A03;
    public static final C0AY A04;

    static {
        C0AY c0ay = new C0AY("COROUTINE_SUSPENDED", 0);
        A02 = c0ay;
        C0AY c0ay2 = new C0AY("UNDECIDED", 1);
        A04 = c0ay2;
        C0AY c0ay3 = new C0AY("RESUMED", 2);
        A03 = c0ay3;
        C0AY[] c0ayArr = {c0ay, c0ay2, c0ay3};
        A01 = c0ayArr;
        A00 = AbstractC269016z.A00(c0ayArr);
    }

    public static C0AY valueOf(String str) {
        return (C0AY) Enum.valueOf(C0AY.class, str);
    }

    public static C0AY[] values() {
        return (C0AY[]) A01.clone();
    }

    public C0AY(String str, int i) {
    }
}
