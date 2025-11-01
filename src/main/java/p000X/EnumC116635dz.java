package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5dz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC116635dz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC116635dz[] A01;
    public static final EnumC116635dz A02;
    public static final EnumC116635dz A03;
    public static final EnumC116635dz A04;
    public static final EnumC116635dz A05;
    public static final EnumC116635dz A06;
    public static final EnumC116635dz A07;

    static {
        EnumC116635dz enumC116635dz = new EnumC116635dz("VIDEO_FRAME_PROCESSOR_RELEASE_FRAME_UPPER_THRESHOLD", 0);
        A06 = enumC116635dz;
        EnumC116635dz enumC116635dz2 = new EnumC116635dz("VIDEO_FRAME_PROCESSOR_RELEASE_FRAME_LOWER_THRESHOLD", 1);
        A05 = enumC116635dz2;
        EnumC116635dz enumC116635dz3 = new EnumC116635dz("EXOPLAYER_THREAD_POLLING_INTERVAL_MS", 2);
        A02 = enumC116635dz3;
        EnumC116635dz enumC116635dz4 = new EnumC116635dz("VIDEO_WIDTH_TO_ENABLE_SR_EFFECTS", 3);
        A07 = enumC116635dz4;
        EnumC116635dz enumC116635dz5 = new EnumC116635dz("THREAD_SLEEP_TIME_MS_FOR_DECODER_INIT_FAILURE", 4);
        A04 = enumC116635dz5;
        EnumC116635dz enumC116635dz6 = new EnumC116635dz("MAXIMUM_BUFFER_AHEAD_PERIODS", 5);
        A03 = enumC116635dz6;
        EnumC116635dz[] enumC116635dzArr = {enumC116635dz, enumC116635dz2, enumC116635dz3, enumC116635dz4, enumC116635dz5, enumC116635dz6};
        A01 = enumC116635dzArr;
        A00 = AbstractC269016z.A00(enumC116635dzArr);
    }

    public EnumC116635dz(String str, int i) {
    }

    public static EnumC116635dz valueOf(String str) {
        return (EnumC116635dz) Enum.valueOf(EnumC116635dz.class, str);
    }

    public static EnumC116635dz[] values() {
        return (EnumC116635dz[]) A01.clone();
    }
}
