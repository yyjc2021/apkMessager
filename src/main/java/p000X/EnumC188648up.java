package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC188648up {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC188648up[] A01;

    @Deprecated(message = "Please use MdsXmaProfileHeader in jcf/mds/litho/components instead")
    public static final EnumC188648up A02;
    public static final EnumC188648up A03;

    static {
        EnumC188648up enumC188648up = new EnumC188648up("DEFAULT", 0);
        A02 = enumC188648up;
        EnumC188648up enumC188648up2 = new EnumC188648up("TEXT_FOCUSED", 1);
        A03 = enumC188648up2;
        EnumC188648up[] enumC188648upArr = {enumC188648up, enumC188648up2};
        A01 = enumC188648upArr;
        A00 = AbstractC269016z.A00(enumC188648upArr);
    }

    public EnumC188648up(String str, int i) {
    }

    public static EnumC188648up valueOf(String str) {
        return (EnumC188648up) Enum.valueOf(EnumC188648up.class, str);
    }

    public static EnumC188648up[] values() {
        return (EnumC188648up[]) A01.clone();
    }
}
