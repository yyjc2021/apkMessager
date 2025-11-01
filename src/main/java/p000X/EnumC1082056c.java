package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.56c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1082056c {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1082056c[] A01;
    public static final EnumC1082056c A02;
    public static final EnumC1082056c A03;
    public static final EnumC1082056c A04;
    public static final EnumC1082056c A05;
    public final String prefPrefix;

    static {
        EnumC1082056c enumC1082056c = new EnumC1082056c("ACTIVE_ACCOUNT", 0, "active_account/");
        A02 = enumC1082056c;
        EnumC1082056c enumC1082056c2 = new EnumC1082056c("INACTIVE_LOGGED_IN_ACCOUNTS", 1, "inactive_logged_in_accounts/");
        A04 = enumC1082056c2;
        EnumC1082056c enumC1082056c3 = new EnumC1082056c("SAVED_ACCOUNTS", 2, "saved_accounts/");
        A05 = enumC1082056c3;
        EnumC1082056c enumC1082056c4 = new EnumC1082056c("ALL_ACCOUNTS", 3, "all_accounts/");
        A03 = enumC1082056c4;
        EnumC1082056c[] enumC1082056cArr = {enumC1082056c, enumC1082056c2, enumC1082056c3, enumC1082056c4};
        A01 = enumC1082056cArr;
        A00 = AbstractC269016z.A00(enumC1082056cArr);
    }

    public EnumC1082056c(String str, int i, String str2) {
        this.prefPrefix = str2;
    }

    public static EnumC1082056c valueOf(String str) {
        return (EnumC1082056c) Enum.valueOf(EnumC1082056c.class, str);
    }

    public static EnumC1082056c[] values() {
        return (EnumC1082056c[]) A01.clone();
    }
}
