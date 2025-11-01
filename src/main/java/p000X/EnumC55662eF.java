package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2eF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC55662eF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC55662eF[] A01;
    public static final EnumC55662eF A02;
    public final String text;

    static {
        EnumC55662eF enumC55662eF = new EnumC55662eF("BOOKMARK_PROMO", 0, "bookmark_promo");
        A02 = enumC55662eF;
        EnumC55662eF[] enumC55662eFArr = {enumC55662eF, new EnumC55662eF("TAB_PROMO", 1, "tab_promo")};
        A01 = enumC55662eFArr;
        A00 = AbstractC269016z.A00(enumC55662eFArr);
    }

    public EnumC55662eF(String str, int i, String str2) {
        this.text = str2;
    }

    public static EnumC55662eF valueOf(String str) {
        return (EnumC55662eF) Enum.valueOf(EnumC55662eF.class, str);
    }

    public static EnumC55662eF[] values() {
        return (EnumC55662eF[]) A01.clone();
    }
}
