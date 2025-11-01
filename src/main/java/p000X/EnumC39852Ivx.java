package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39852Ivx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39852Ivx[] A01;
    public static final EnumC39852Ivx A02;
    public final String value = "graphql";

    static {
        EnumC39852Ivx enumC39852Ivx = new EnumC39852Ivx();
        A02 = enumC39852Ivx;
        EnumC39852Ivx[] enumC39852IvxArr = {enumC39852Ivx};
        A01 = enumC39852IvxArr;
        A00 = AbstractC269016z.A00(enumC39852IvxArr);
    }

    public static EnumC39852Ivx valueOf(String str) {
        return (EnumC39852Ivx) Enum.valueOf(EnumC39852Ivx.class, str);
    }

    public static EnumC39852Ivx[] values() {
        return (EnumC39852Ivx[]) A01.clone();
    }
}
