package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4aW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC93924aW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC93924aW[] A01;

    @Deprecated(message = "Please use MdsTitleBar in jcf/mds/litho/components instead")
    public static final EnumC93924aW A02;

    static {
        EnumC93924aW enumC93924aW = new EnumC93924aW("NORMAL", 0);
        A02 = enumC93924aW;
        EnumC93924aW[] enumC93924aWArr = {enumC93924aW, new EnumC93924aW("LARGE", 1)};
        A01 = enumC93924aWArr;
        A00 = AbstractC269016z.A00(enumC93924aWArr);
    }

    public EnumC93924aW(String str, int i) {
    }

    public static EnumC93924aW valueOf(String str) {
        return (EnumC93924aW) Enum.valueOf(EnumC93924aW.class, str);
    }

    public static EnumC93924aW[] values() {
        return (EnumC93924aW[]) A01.clone();
    }
}
