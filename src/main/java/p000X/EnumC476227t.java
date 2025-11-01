package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.27t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC476227t {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC476227t[] A01;
    public static final EnumC476227t A02;
    public static final EnumC476227t A03;
    public static final EnumC476227t A04;

    static {
        EnumC476227t enumC476227t = new EnumC476227t("NONE", 0);
        A02 = enumC476227t;
        EnumC476227t enumC476227t2 = new EnumC476227t("PREFETCH_STORIES_ONLY", 1);
        A04 = enumC476227t2;
        EnumC476227t enumC476227t3 = new EnumC476227t("PREFETCH_STORIES_AND_WARMUP_VIDEO_PLAYER", 2);
        A03 = enumC476227t3;
        EnumC476227t[] enumC476227tArr = {enumC476227t, enumC476227t2, enumC476227t3, new EnumC476227t("PREFETCH_THUMBNAILS", 3)};
        A01 = enumC476227tArr;
        A00 = AbstractC269016z.A00(enumC476227tArr);
    }

    public EnumC476227t(String str, int i) {
    }

    public static EnumC476227t valueOf(String str) {
        return (EnumC476227t) Enum.valueOf(EnumC476227t.class, str);
    }

    public static EnumC476227t[] values() {
        return (EnumC476227t[]) A01.clone();
    }
}
