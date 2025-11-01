package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8C9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8C9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8C9[] A01;
    public static final C8C9 A02;
    public static final C8C9 A03;
    public static final C8C9 A04;
    public static final C8C9 A05;

    static {
        C8C9 c8c9 = new C8C9("EARPIECE", 0);
        A03 = c8c9;
        C8C9 c8c92 = new C8C9("SPEAKERPHONE", 1);
        A05 = c8c92;
        C8C9 c8c93 = new C8C9("BLUETOOTH", 2);
        A02 = c8c93;
        C8C9 c8c94 = new C8C9("HEADSET", 3);
        A04 = c8c94;
        C8C9[] c8c9Arr = {c8c9, c8c92, c8c93, c8c94};
        A01 = c8c9Arr;
        A00 = AbstractC269016z.A00(c8c9Arr);
    }

    public C8C9(String str, int i) {
    }

    public static C8C9 valueOf(String str) {
        return (C8C9) Enum.valueOf(C8C9.class, str);
    }

    public static C8C9[] values() {
        return (C8C9[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 2) {
            return "bluetooth";
        }
        if (iOrdinal == 0) {
            return "earpiece";
        }
        if (iOrdinal == 3) {
            return "headset";
        }
        if (iOrdinal == 1) {
            return "speaker";
        }
        throw C18N.A16();
    }
}
