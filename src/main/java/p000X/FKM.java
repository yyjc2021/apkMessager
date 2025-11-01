package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FKM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FKM[] A01;
    public static final FKM A02;
    public static final FKM A03;

    static {
        FKM fkm = new FKM("GALLERY", 0);
        A03 = fkm;
        FKM fkm2 = new FKM("CAMERA", 1);
        A02 = fkm2;
        FKM[] fkmArr = {fkm, fkm2};
        A01 = fkmArr;
        A00 = AbstractC269016z.A00(fkmArr);
    }

    public FKM(String str, int i) {
    }

    public static FKM valueOf(String str) {
        return (FKM) Enum.valueOf(FKM.class, str);
    }

    public static FKM[] values() {
        return (FKM[]) A01.clone();
    }
}
