package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iww, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39913Iww {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39913Iww[] A01;
    public static final EnumC39913Iww A02;
    public static final EnumC39913Iww A03;
    public final C28u alignSelf;
    public final float flexGrow;

    static {
        EnumC39913Iww enumC39913Iww = new EnumC39913Iww(C28u.STRETCH, "FLEXIBLE", 1.0f, 0);
        A03 = enumC39913Iww;
        EnumC39913Iww enumC39913Iww2 = new EnumC39913Iww(C28u.CENTER, "CONSTRAINED", 0.0f, 1);
        A02 = enumC39913Iww2;
        EnumC39913Iww[] enumC39913IwwArr = {enumC39913Iww, enumC39913Iww2};
        A01 = enumC39913IwwArr;
        A00 = AbstractC269016z.A00(enumC39913IwwArr);
    }

    public EnumC39913Iww(C28u c28u, String str, float f, int i) {
        this.alignSelf = c28u;
        this.flexGrow = f;
    }

    public static EnumC39913Iww valueOf(String str) {
        return (EnumC39913Iww) Enum.valueOf(EnumC39913Iww.class, str);
    }

    public static EnumC39913Iww[] values() {
        return (EnumC39913Iww[]) A01.clone();
    }
}
