package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25897CIv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25897CIv[] A01;
    public static final EnumC25897CIv A02;
    public static final EnumC25897CIv A03;

    static {
        EnumC25897CIv enumC25897CIv = new EnumC25897CIv("COMMUNITY", 0);
        A02 = enumC25897CIv;
        EnumC25897CIv enumC25897CIv2 = new EnumC25897CIv("FRIENDS_FAMILY", 1);
        A03 = enumC25897CIv2;
        EnumC25897CIv[] enumC25897CIvArr = {enumC25897CIv, enumC25897CIv2};
        A01 = enumC25897CIvArr;
        A00 = AbstractC269016z.A00(enumC25897CIvArr);
    }

    public EnumC25897CIv(String str, int i) {
    }

    public static EnumC25897CIv valueOf(String str) {
        return (EnumC25897CIv) Enum.valueOf(EnumC25897CIv.class, str);
    }

    public static EnumC25897CIv[] values() {
        return (EnumC25897CIv[]) A01.clone();
    }
}
