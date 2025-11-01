package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52199Pfh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52199Pfh[] A01;
    public static final EnumC52199Pfh A02;
    public static final EnumC52199Pfh A03;
    public static final EnumC52199Pfh A04;
    public static final EnumC52199Pfh A05;
    public static final EnumC52199Pfh A06;
    public static final EnumC52199Pfh A07;
    public static final EnumC52199Pfh A08;
    public static final EnumC52199Pfh A09;
    public final int value;

    static {
        EnumC52199Pfh enumC52199Pfh = new EnumC52199Pfh("UNSPECIFIED", 0, 0);
        A08 = enumC52199Pfh;
        EnumC52199Pfh enumC52199Pfh2 = new EnumC52199Pfh("LLM_OUTPUT", 1, 1);
        A02 = enumC52199Pfh2;
        EnumC52199Pfh enumC52199Pfh3 = new EnumC52199Pfh("SEND_QUERY", 2, 2);
        A05 = enumC52199Pfh3;
        EnumC52199Pfh enumC52199Pfh4 = new EnumC52199Pfh("START_TYPING", 3, 3);
        A06 = enumC52199Pfh4;
        EnumC52199Pfh enumC52199Pfh5 = new EnumC52199Pfh("STOP_TYPING", 4, 4);
        A07 = enumC52199Pfh5;
        EnumC52199Pfh enumC52199Pfh6 = new EnumC52199Pfh("VIDEO_ABOUT_TO_FINISH", 5, 5);
        A09 = enumC52199Pfh6;
        EnumC52199Pfh enumC52199Pfh7 = new EnumC52199Pfh("LLM_STREAMING_FINISHED", 6, 6);
        A04 = enumC52199Pfh7;
        EnumC52199Pfh enumC52199Pfh8 = new EnumC52199Pfh("LLM_STREAMING", 7, 7);
        A03 = enumC52199Pfh8;
        EnumC52199Pfh[] enumC52199PfhArr = {enumC52199Pfh, enumC52199Pfh2, enumC52199Pfh3, enumC52199Pfh4, enumC52199Pfh5, enumC52199Pfh6, enumC52199Pfh7, enumC52199Pfh8};
        A01 = enumC52199PfhArr;
        A00 = AbstractC269016z.A00(enumC52199PfhArr);
    }

    public EnumC52199Pfh(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC52199Pfh valueOf(String str) {
        return (EnumC52199Pfh) Enum.valueOf(EnumC52199Pfh.class, str);
    }

    public static EnumC52199Pfh[] values() {
        return (EnumC52199Pfh[]) A01.clone();
    }
}
