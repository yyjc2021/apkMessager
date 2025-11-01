package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iu0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39731Iu0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39731Iu0[] A01;
    public static final EnumC39731Iu0 A02;
    public static final EnumC39731Iu0 A03;

    static {
        EnumC39731Iu0 enumC39731Iu0 = new EnumC39731Iu0("DEFAULT", 0);
        A02 = enumC39731Iu0;
        EnumC39731Iu0 enumC39731Iu02 = new EnumC39731Iu0("ON_MEDIA", 1);
        A03 = enumC39731Iu02;
        EnumC39731Iu0[] enumC39731Iu0Arr = {enumC39731Iu0, enumC39731Iu02};
        A01 = enumC39731Iu0Arr;
        A00 = AbstractC269016z.A00(enumC39731Iu0Arr);
    }

    public EnumC39731Iu0(String str, int i) {
    }

    public static EnumC39731Iu0 valueOf(String str) {
        return (EnumC39731Iu0) Enum.valueOf(EnumC39731Iu0.class, str);
    }

    public static EnumC39731Iu0[] values() {
        return (EnumC39731Iu0[]) A01.clone();
    }
}
