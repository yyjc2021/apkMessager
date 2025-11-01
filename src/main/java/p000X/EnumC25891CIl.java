package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25891CIl {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25891CIl[] A01;
    public static final EnumC25891CIl A02;
    public static final EnumC25891CIl A03;

    static {
        EnumC25891CIl enumC25891CIl = new EnumC25891CIl("PUBLIC_CHAT", 0);
        A03 = enumC25891CIl;
        EnumC25891CIl enumC25891CIl2 = new EnumC25891CIl("COMMUNITY_CHAT", 1);
        A02 = enumC25891CIl2;
        EnumC25891CIl[] enumC25891CIlArr = {enumC25891CIl, enumC25891CIl2};
        A01 = enumC25891CIlArr;
        A00 = AbstractC269016z.A00(enumC25891CIlArr);
    }

    public EnumC25891CIl(String str, int i) {
    }

    public static EnumC25891CIl valueOf(String str) {
        return (EnumC25891CIl) Enum.valueOf(EnumC25891CIl.class, str);
    }

    public static EnumC25891CIl[] values() {
        return (EnumC25891CIl[]) A01.clone();
    }
}
