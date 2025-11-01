package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLZ[] A01;
    public static final CLZ A02;
    public static final CLZ A03;

    /* renamed from: id */
    public final int f1144id;
    public final int labelId;

    static {
        CLZ clz = new CLZ("LARGEST", 0, 0, 2132034214);
        A02 = clz;
        CLZ clz2 = new CLZ("NEWEST", 1, 1, 2132034215);
        A03 = clz2;
        CLZ[] clzArr = {clz, clz2, new CLZ("OLDEST", 2, 2, 2132034216)};
        A01 = clzArr;
        A00 = AbstractC269016z.A00(clzArr);
    }

    public CLZ(String str, int i, int i2, int i3) {
        this.f1144id = i2;
        this.labelId = i3;
    }

    public static CLZ valueOf(String str) {
        return (CLZ) Enum.valueOf(CLZ.class, str);
    }

    public static CLZ[] values() {
        return (CLZ[]) A01.clone();
    }
}
