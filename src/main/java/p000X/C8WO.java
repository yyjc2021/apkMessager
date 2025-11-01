package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8WO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8WO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8WO[] A01;
    public static final C8WO A02;
    public static final C8WO A03;
    public static final C8WO A04;
    public static final C8WO A05;
    public static final C8WO A06;
    public static final C8WO A07;
    public static final C8WO A08;

    static {
        C8WO c8wo = new C8WO("PENDING", 0);
        A05 = c8wo;
        C8WO c8wo2 = new C8WO("SENT_BY_ME_TO_SERVER", 1);
        A07 = c8wo2;
        C8WO c8wo3 = new C8WO("FAILED_TO_SEND", 2);
        A03 = c8wo3;
        C8WO c8wo4 = new C8WO("SENT_FROM_RECEIPT", 3);
        A08 = c8wo4;
        C8WO c8wo5 = new C8WO("READ", 4);
        A06 = c8wo5;
        C8WO c8wo6 = new C8WO("DELIVERED", 5);
        A02 = c8wo6;
        C8WO c8wo7 = new C8WO("GROUP_READ", 6);
        A04 = c8wo7;
        C8WO[] c8woArr = {c8wo, c8wo2, c8wo3, c8wo4, c8wo5, c8wo6, c8wo7};
        A01 = c8woArr;
        A00 = AbstractC269016z.A00(c8woArr);
    }

    public C8WO(String str, int i) {
    }

    public static C8WO valueOf(String str) {
        return (C8WO) Enum.valueOf(C8WO.class, str);
    }

    public static C8WO[] values() {
        return (C8WO[]) A01.clone();
    }
}
