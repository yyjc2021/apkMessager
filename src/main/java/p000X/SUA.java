package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SUA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ SUA[] A01;
    public static final SUA A02;
    public static final SUA A03;

    static {
        SUA sua = new SUA("AM", 0);
        A02 = sua;
        SUA sua2 = new SUA("PM", 1);
        A03 = sua2;
        SUA[] suaArr = {sua, sua2};
        A01 = suaArr;
        A00 = AbstractC269016z.A00(suaArr);
    }

    public SUA(String str, int i) {
    }

    public static SUA valueOf(String str) {
        return (SUA) Enum.valueOf(SUA.class, str);
    }

    public static SUA[] values() {
        return (SUA[]) A01.clone();
    }
}
