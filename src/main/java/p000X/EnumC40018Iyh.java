package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iyh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40018Iyh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40018Iyh[] A01;
    public static final EnumC40018Iyh A02;
    public static final EnumC40018Iyh A03;
    public static final EnumC40018Iyh A04;
    public static final EnumC40018Iyh A05;
    public static final EnumC40018Iyh A06;
    public static final EnumC40018Iyh A07;
    public static final EnumC40018Iyh A08;
    public static final EnumC40018Iyh A09;
    public final String value;

    static {
        EnumC40018Iyh enumC40018Iyh = new EnumC40018Iyh("Debug", 0, "debug");
        A02 = enumC40018Iyh;
        EnumC40018Iyh enumC40018Iyh2 = new EnumC40018Iyh("Surface", 1, "surface");
        A06 = enumC40018Iyh2;
        EnumC40018Iyh enumC40018Iyh3 = new EnumC40018Iyh("ErrorMessage", 2, "error_message");
        A03 = enumC40018Iyh3;
        EnumC40018Iyh enumC40018Iyh4 = new EnumC40018Iyh("Target", 3, "target");
        A07 = enumC40018Iyh4;
        EnumC40018Iyh enumC40018Iyh5 = new EnumC40018Iyh("SelectedItem", 4, "selected_item");
        A05 = enumC40018Iyh5;
        EnumC40018Iyh enumC40018Iyh6 = new EnumC40018Iyh("ViewName", 5, "view_name");
        A09 = enumC40018Iyh6;
        EnumC40018Iyh enumC40018Iyh7 = new EnumC40018Iyh("ResponseId", 6, "response_id");
        A04 = enumC40018Iyh7;
        EnumC40018Iyh enumC40018Iyh8 = new EnumC40018Iyh("ThreadSessionId", 7, "thread_session_id");
        A08 = enumC40018Iyh8;
        EnumC40018Iyh[] enumC40018IyhArr = {enumC40018Iyh, enumC40018Iyh2, enumC40018Iyh3, enumC40018Iyh4, enumC40018Iyh5, enumC40018Iyh6, enumC40018Iyh7, enumC40018Iyh8};
        A01 = enumC40018IyhArr;
        A00 = AbstractC269016z.A00(enumC40018IyhArr);
    }

    public EnumC40018Iyh(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC40018Iyh valueOf(String str) {
        return (EnumC40018Iyh) Enum.valueOf(EnumC40018Iyh.class, str);
    }

    public static EnumC40018Iyh[] values() {
        return (EnumC40018Iyh[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
