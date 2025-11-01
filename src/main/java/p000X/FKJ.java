package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKJ[] A01;
    public static final FKJ A02;
    public static final FKJ A03;

    static {
        FKJ fkj = new FKJ("DEFAULT", 0);
        A02 = fkj;
        FKJ fkj2 = new FKJ("FRIEND_LIKES", 1);
        A03 = fkj2;
        FKJ[] fkjArr = {fkj, fkj2, new FKJ("FRIEND_FOLLOWS", 2)};
        A01 = fkjArr;
        A00 = AbstractC269016z.A00(fkjArr);
    }

    public FKJ(String str, int i) {
    }

    public static FKJ valueOf(String str) {
        return (FKJ) Enum.valueOf(FKJ.class, str);
    }

    public static FKJ[] values() {
        return (FKJ[]) A01.clone();
    }
}
