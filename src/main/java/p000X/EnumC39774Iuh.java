package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39774Iuh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39774Iuh[] A01;
    public static final EnumC39774Iuh A02;
    public static final EnumC39774Iuh A03;
    public static final EnumC39774Iuh A04;

    static {
        EnumC39774Iuh enumC39774Iuh = new EnumC39774Iuh("STICKER", 0);
        A04 = enumC39774Iuh;
        EnumC39774Iuh enumC39774Iuh2 = new EnumC39774Iuh("MEDIA_RESOURCE", 1);
        A03 = enumC39774Iuh2;
        EnumC39774Iuh enumC39774Iuh3 = new EnumC39774Iuh("GENERATED_STICKER_ENTRYPOINT", 2);
        A02 = enumC39774Iuh3;
        EnumC39774Iuh[] enumC39774IuhArr = {enumC39774Iuh, enumC39774Iuh2, enumC39774Iuh3};
        A01 = enumC39774IuhArr;
        A00 = AbstractC269016z.A00(enumC39774IuhArr);
    }

    public EnumC39774Iuh(String str, int i) {
    }

    public static EnumC39774Iuh valueOf(String str) {
        return (EnumC39774Iuh) Enum.valueOf(EnumC39774Iuh.class, str);
    }

    public static EnumC39774Iuh[] values() {
        return (EnumC39774Iuh[]) A01.clone();
    }
}
