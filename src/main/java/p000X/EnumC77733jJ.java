package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3jJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC77733jJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC77733jJ[] A01;
    public static final EnumC77733jJ A02;
    public static final EnumC77733jJ A03;
    public static final EnumC77733jJ A04;
    public static final EnumC77733jJ A05;
    public final String inboxItemViewType;
    public final C29L itemType;

    static {
        EnumC77733jJ enumC77733jJ = new EnumC77733jJ(C29L.A0d, "MARKETPLACE", "MARKETPLACE_FOLDER", 0);
        A02 = enumC77733jJ;
        EnumC77733jJ enumC77733jJ2 = new EnumC77733jJ(C29L.A0g, "MESSAGE_REQUEST", "MESSAGE_REQUEST_FOLDER", 1);
        A03 = enumC77733jJ2;
        EnumC77733jJ enumC77733jJ3 = new EnumC77733jJ(C29L.A0y, "NFB_OVERFLOW_FOLDER", "NFB_OVERFLOW_FOLDER", 2);
        A04 = enumC77733jJ3;
        EnumC77733jJ enumC77733jJ4 = new EnumC77733jJ(C29L.A1M, "SUPPORT", "SUPPORT_FOLDER", 3);
        A05 = enumC77733jJ4;
        EnumC77733jJ[] enumC77733jJArr = {enumC77733jJ, enumC77733jJ2, enumC77733jJ3, enumC77733jJ4};
        A01 = enumC77733jJArr;
        A00 = AbstractC269016z.A00(enumC77733jJArr);
    }

    public EnumC77733jJ(C29L c29l, String str, String str2, int i) {
        this.itemType = c29l;
        this.inboxItemViewType = str2;
    }

    public static EnumC77733jJ valueOf(String str) {
        return (EnumC77733jJ) Enum.valueOf(EnumC77733jJ.class, str);
    }

    public static EnumC77733jJ[] values() {
        return (EnumC77733jJ[]) A01.clone();
    }
}
