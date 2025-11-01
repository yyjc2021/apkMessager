package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56732STp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56732STp[] A01;
    public static final EnumC56732STp A02;

    static {
        EnumC56732STp enumC56732STp = new EnumC56732STp("EDUCATOR_NUX_AND_SET_DEFAULT_CHECKBOX_ENABLED", 0);
        A02 = enumC56732STp;
        EnumC56732STp[] enumC56732STpArr = {enumC56732STp, new EnumC56732STp("SET_DEFAULT_CHECKBOX_ENABLED", 1)};
        A01 = enumC56732STpArr;
        A00 = AbstractC269016z.A00(enumC56732STpArr);
    }

    public EnumC56732STp(String str, int i) {
    }

    public static EnumC56732STp valueOf(String str) {
        return (EnumC56732STp) Enum.valueOf(EnumC56732STp.class, str);
    }

    public static EnumC56732STp[] values() {
        return (EnumC56732STp[]) A01.clone();
    }
}
