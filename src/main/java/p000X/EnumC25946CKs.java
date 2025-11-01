package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25946CKs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25946CKs[] A01;
    public static final EnumC25946CKs A02;
    public static final EnumC25946CKs A03;
    public final String strVal;

    static {
        EnumC25946CKs enumC25946CKs = new EnumC25946CKs("PUBLIC_COMMUNITY_BASED_GROUP_CHAT", 0, "PUBLIC_COMMUNITY_BASED_GROUP_CHAT");
        A03 = enumC25946CKs;
        EnumC25946CKs enumC25946CKs2 = new EnumC25946CKs("PRIVATE_GROUP_CHAT", 1, "PRIVATE_GROUP_CHAT");
        A02 = enumC25946CKs2;
        EnumC25946CKs[] enumC25946CKsArr = {enumC25946CKs, enumC25946CKs2};
        A01 = enumC25946CKsArr;
        A00 = AbstractC269016z.A00(enumC25946CKsArr);
    }

    public EnumC25946CKs(String str, int i, String str2) {
        this.strVal = str2;
    }

    public static EnumC25946CKs valueOf(String str) {
        return (EnumC25946CKs) Enum.valueOf(EnumC25946CKs.class, str);
    }

    public static EnumC25946CKs[] values() {
        return (EnumC25946CKs[]) A01.clone();
    }
}
