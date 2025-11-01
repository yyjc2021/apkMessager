package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC64292vh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC64292vh[] A01;
    public static final EnumC64292vh A02;
    public static final EnumC64292vh A03;
    public static final EnumC64292vh A04;
    public final String value;

    static {
        EnumC64292vh enumC64292vh = new EnumC64292vh("DATA", 0, "DATA");
        A02 = enumC64292vh;
        EnumC64292vh enumC64292vh2 = new EnumC64292vh("VOICE", 1, "VOICE");
        A04 = enumC64292vh2;
        EnumC64292vh enumC64292vh3 = new EnumC64292vh("SMS", 2, "SMS");
        A03 = enumC64292vh3;
        EnumC64292vh[] enumC64292vhArr = {enumC64292vh, enumC64292vh2, enumC64292vh3};
        A01 = enumC64292vhArr;
        A00 = AbstractC269016z.A00(enumC64292vhArr);
    }

    public EnumC64292vh(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC64292vh valueOf(String str) {
        return (EnumC64292vh) Enum.valueOf(EnumC64292vh.class, str);
    }

    public static EnumC64292vh[] values() {
        return (EnumC64292vh[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
