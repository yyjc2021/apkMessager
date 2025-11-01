package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "Use MetaAiIconName instead")
/* renamed from: X.IvJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39812IvJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39812IvJ[] A01;
    public static final EnumC39812IvJ A02;
    public static final EnumC39812IvJ A03;
    public static final EnumC39812IvJ A04;
    public static final EnumC39812IvJ A05;

    static {
        EnumC39812IvJ enumC39812IvJ = new EnumC39812IvJ("MEMU_SHUTTER_BUTTON_ENABLED", 0);
        A03 = enumC39812IvJ;
        EnumC39812IvJ enumC39812IvJ2 = new EnumC39812IvJ("MEMU_SHUTTER_BUTTON_DISABLED", 1);
        A02 = enumC39812IvJ2;
        EnumC39812IvJ enumC39812IvJ3 = new EnumC39812IvJ("VOICE_NUX_VIDEO_ARTWORK_DARK", 2);
        A04 = enumC39812IvJ3;
        EnumC39812IvJ enumC39812IvJ4 = new EnumC39812IvJ("VOICE_NUX_VIDEO_ARTWORK_LIGHT", 3);
        A05 = enumC39812IvJ4;
        EnumC39812IvJ[] enumC39812IvJArr = {enumC39812IvJ, enumC39812IvJ2, enumC39812IvJ3, enumC39812IvJ4};
        A01 = enumC39812IvJArr;
        A00 = AbstractC269016z.A00(enumC39812IvJArr);
    }

    public EnumC39812IvJ(String str, int i) {
    }

    public static EnumC39812IvJ valueOf(String str) {
        return (EnumC39812IvJ) Enum.valueOf(EnumC39812IvJ.class, str);
    }

    public static EnumC39812IvJ[] values() {
        return (EnumC39812IvJ[]) A01.clone();
    }
}
