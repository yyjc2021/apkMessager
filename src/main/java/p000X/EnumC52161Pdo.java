package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52161Pdo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52161Pdo[] A01;
    public static final EnumC52161Pdo A02;
    public static final EnumC52161Pdo A03;

    static {
        EnumC52161Pdo enumC52161Pdo = new EnumC52161Pdo("REEL", 0);
        A02 = enumC52161Pdo;
        EnumC52161Pdo enumC52161Pdo2 = new EnumC52161Pdo("VOD", 1);
        A03 = enumC52161Pdo2;
        EnumC52161Pdo[] enumC52161PdoArr = {enumC52161Pdo, enumC52161Pdo2};
        A01 = enumC52161PdoArr;
        A00 = AbstractC269016z.A00(enumC52161PdoArr);
    }

    public EnumC52161Pdo(String str, int i) {
    }

    public static EnumC52161Pdo valueOf(String str) {
        return (EnumC52161Pdo) Enum.valueOf(EnumC52161Pdo.class, str);
    }

    public static EnumC52161Pdo[] values() {
        return (EnumC52161Pdo[]) A01.clone();
    }
}
