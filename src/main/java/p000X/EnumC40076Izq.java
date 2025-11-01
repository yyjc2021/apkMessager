package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Izq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40076Izq implements InterfaceC879647w {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40076Izq[] A01;
    public static final EnumC40076Izq A02;
    public static final EnumC40076Izq A03;
    public static final EnumC40076Izq A04;
    public static final EnumC40076Izq A05;
    public static final EnumC40076Izq A06;
    public static final EnumC40076Izq A07;
    public final String value;

    static {
        EnumC40076Izq enumC40076Izq = new EnumC40076Izq("ROBOTO", 0, "sans-serif");
        A07 = enumC40076Izq;
        EnumC40076Izq enumC40076Izq2 = new EnumC40076Izq("FB_SANS", 1, "Facebook Sans Variable");
        A02 = enumC40076Izq2;
        EnumC40076Izq enumC40076Izq3 = new EnumC40076Izq("OPTIMISTIC_DISPLAY_APP", 2, "Optimistic Display App");
        A03 = enumC40076Izq3;
        EnumC40076Izq enumC40076Izq4 = new EnumC40076Izq("OPTIMISTIC_DISPLAY_APP_MEDIUM", 3, "Optimistic Display App Medium");
        A04 = enumC40076Izq4;
        EnumC40076Izq enumC40076Izq5 = new EnumC40076Izq("OPTIMISTIC_TEXT_APP_REGULAR", 4, "Optimistic Text App Regular");
        A06 = enumC40076Izq5;
        EnumC40076Izq enumC40076Izq6 = new EnumC40076Izq("OPTIMISTIC_TEXT_APP_MEDIUM", 5, "Optimistic Text App Medium");
        A05 = enumC40076Izq6;
        EnumC40076Izq[] enumC40076IzqArr = {enumC40076Izq, enumC40076Izq2, enumC40076Izq3, enumC40076Izq4, enumC40076Izq5, enumC40076Izq6, new EnumC40076Izq("OPTIMISTIC_TEXT_APP_BOLD", 6, "Optimistic Text App Bold")};
        A01 = enumC40076IzqArr;
        A00 = AbstractC269016z.A00(enumC40076IzqArr);
    }

    public EnumC40076Izq(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC40076Izq valueOf(String str) {
        return (EnumC40076Izq) Enum.valueOf(EnumC40076Izq.class, str);
    }

    public static EnumC40076Izq[] values() {
        return (EnumC40076Izq[]) A01.clone();
    }

    @Override // p000X.InterfaceC879647w
    public String getValue() {
        return this.value;
    }
}
