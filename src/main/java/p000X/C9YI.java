package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YI[] A01;
    public static final C9YI A02;
    public static final C9YI A03;
    public static final C9YI A04;
    public static final C9YI A05;
    public static final C9YI A06;

    static {
        C9YI c9yi = new C9YI("UPDATE_DOWNLOAD_STATE", 0);
        A04 = c9yi;
        C9YI c9yi2 = new C9YI("UPDATE_SELECTION_STATE", 1);
        A06 = c9yi2;
        C9YI c9yi3 = new C9YI("SET_PENDING_STATE", 2);
        A02 = c9yi3;
        C9YI c9yi4 = new C9YI("UNSET_PENDING_STATE", 3);
        A03 = c9yi4;
        C9YI c9yi5 = new C9YI("UPDATE_FLM_DEACTIVATED_STATE", 4);
        A05 = c9yi5;
        C9YI[] c9yiArr = {c9yi, c9yi2, c9yi3, c9yi4, c9yi5};
        A01 = c9yiArr;
        A00 = AbstractC269016z.A00(c9yiArr);
    }

    public C9YI(String str, int i) {
    }

    public static C9YI valueOf(String str) {
        return (C9YI) Enum.valueOf(C9YI.class, str);
    }

    public static C9YI[] values() {
        return (C9YI[]) A01.clone();
    }
}
