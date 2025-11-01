package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FL4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FL4[] A01;

    @Deprecated(message = "")
    public static final FL4 A02;

    @Deprecated(message = "")
    public static final FL4 A03;

    @Deprecated(message = "")
    public static final FL4 A04;
    public static final FL4 A05;
    public static final FL4 A06;

    @Deprecated(message = "")
    public static final FL4 A07;
    public static final FL4 A08;

    static {
        FL4 fl4 = new FL4("PHOTO", 0);
        A05 = fl4;
        FL4 fl42 = new FL4("VIDEO", 1);
        A08 = fl42;
        FL4 fl43 = new FL4("STICKER", 2);
        A07 = fl43;
        FL4 fl44 = new FL4("EMOJI", 3);
        A02 = fl44;
        FL4 fl45 = new FL4("EMOJI_V2", 4);
        A03 = fl45;
        FL4 fl46 = new FL4("LOCATION_IMAGE", 5);
        A04 = fl46;
        FL4 fl47 = new FL4("SPONSORED_MESSAGE_IMAGE", 6);
        A06 = fl47;
        FL4[] fl4Arr = {fl4, fl42, fl43, fl44, fl45, fl46, fl47};
        A01 = fl4Arr;
        A00 = AbstractC269016z.A00(fl4Arr);
    }

    public FL4(String str, int i) {
    }

    public static FL4 valueOf(String str) {
        return (FL4) Enum.valueOf(FL4.class, str);
    }

    public static FL4[] values() {
        return (FL4[]) A01.clone();
    }
}
