package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46617MHz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46617MHz[] A01;
    public static final EnumC46617MHz A02;
    public static final EnumC46617MHz A03;
    public static final EnumC46617MHz A04;
    public final String analyticEventName;
    public final EnumC124815uB qpActionEventEnum;

    static {
        EnumC46617MHz enumC46617MHz = new EnumC46617MHz(EnumC124815uB.A05, "PRIMARY_ACTION", "primary", 0);
        A03 = enumC46617MHz;
        EnumC46617MHz enumC46617MHz2 = new EnumC46617MHz(EnumC124815uB.A06, "SECONDARY_ACTION", "secondary", 1);
        A04 = enumC46617MHz2;
        EnumC46617MHz enumC46617MHz3 = new EnumC46617MHz(EnumC124815uB.A03, "DISMISS_ACTION", "dismiss", 2);
        A02 = enumC46617MHz3;
        EnumC46617MHz[] enumC46617MHzArr = {enumC46617MHz, enumC46617MHz2, enumC46617MHz3};
        A01 = enumC46617MHzArr;
        A00 = AbstractC269016z.A00(enumC46617MHzArr);
    }

    public EnumC46617MHz(EnumC124815uB enumC124815uB, String str, String str2, int i) {
        this.analyticEventName = str2;
        this.qpActionEventEnum = enumC124815uB;
    }

    public static EnumC46617MHz valueOf(String str) {
        return (EnumC46617MHz) Enum.valueOf(EnumC46617MHz.class, str);
    }

    public static EnumC46617MHz[] values() {
        return (EnumC46617MHz[]) A01.clone();
    }
}
