package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25895CIt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25895CIt[] A01;
    public static final EnumC25895CIt A02;
    public static final EnumC25895CIt A03;

    static {
        EnumC25895CIt enumC25895CIt = new EnumC25895CIt("RESTORE_SUCCESS", 0);
        A03 = enumC25895CIt;
        EnumC25895CIt enumC25895CIt2 = new EnumC25895CIt("RESTORE_ERROR", 1);
        A02 = enumC25895CIt2;
        EnumC25895CIt[] enumC25895CItArr = {enumC25895CIt, enumC25895CIt2};
        A01 = enumC25895CItArr;
        A00 = AbstractC269016z.A00(enumC25895CItArr);
    }

    public EnumC25895CIt(String str, int i) {
    }

    public static EnumC25895CIt valueOf(String str) {
        return (EnumC25895CIt) Enum.valueOf(EnumC25895CIt.class, str);
    }

    public static EnumC25895CIt[] values() {
        return (EnumC25895CIt[]) A01.clone();
    }
}
