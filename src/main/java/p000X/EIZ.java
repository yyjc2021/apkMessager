package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EIZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EIZ[] A01;
    public static final EIZ A02;
    public static final EIZ A03;
    public static final EIZ A04;
    public static final EIZ A05;
    public static final EIZ A06;
    public static final EIZ A07;

    static {
        EIZ eiz = new EIZ("THREAD", 0);
        A07 = eiz;
        EIZ eiz2 = new EIZ("ARCHIVE", 1);
        A02 = eiz2;
        EIZ eiz3 = new EIZ("END_CARD", 2);
        A04 = eiz3;
        EIZ eiz4 = new EIZ("DYNAMIC_END_CARD", 3);
        A03 = eiz4;
        EIZ eiz5 = new EIZ("NOTE_CARD", 4);
        A06 = eiz5;
        EIZ eiz6 = new EIZ("META_GALLERY_CARD", 5);
        A05 = eiz6;
        EIZ[] eizArr = {eiz, eiz2, eiz3, eiz4, eiz5, eiz6};
        A01 = eizArr;
        A00 = AbstractC269016z.A00(eizArr);
    }

    public EIZ(String str, int i) {
    }

    public static EIZ valueOf(String str) {
        return (EIZ) Enum.valueOf(EIZ.class, str);
    }

    public static EIZ[] values() {
        return (EIZ[]) A01.clone();
    }
}
