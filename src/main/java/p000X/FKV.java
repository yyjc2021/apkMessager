package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKV[] A01;
    public static final FKV A02;
    public static final FKV A03;

    static {
        FKV fkv = new FKV("DISCOVERABLE_PUBLIC_SOCIAL_CHAT", 0);
        A03 = fkv;
        FKV fkv2 = new FKV("DISCOVERABLE_PUBLIC_BROADCAST_CHAT", 1);
        A02 = fkv2;
        FKV[] fkvArr = {fkv, fkv2};
        A01 = fkvArr;
        A00 = AbstractC269016z.A00(fkvArr);
    }

    public FKV(String str, int i) {
    }

    public static FKV valueOf(String str) {
        return (FKV) Enum.valueOf(FKV.class, str);
    }

    public static FKV[] values() {
        return (FKV[]) A01.clone();
    }
}
