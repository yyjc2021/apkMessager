package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56730STn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56730STn[] A01;
    public static final EnumC56730STn A02;

    static {
        EnumC56730STn enumC56730STn = new EnumC56730STn("PHOTO", 0);
        A02 = enumC56730STn;
        EnumC56730STn[] enumC56730STnArr = {enumC56730STn, new EnumC56730STn("GIF", 1)};
        A01 = enumC56730STnArr;
        A00 = AbstractC269016z.A00(enumC56730STnArr);
    }

    public EnumC56730STn(String str, int i) {
    }

    public static EnumC56730STn valueOf(String str) {
        return (EnumC56730STn) Enum.valueOf(EnumC56730STn.class, str);
    }

    public static EnumC56730STn[] values() {
        return (EnumC56730STn[]) A01.clone();
    }
}
