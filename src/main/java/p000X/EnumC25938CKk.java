package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25938CKk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25938CKk[] A01;
    public static final EnumC25938CKk A02;
    public static final EnumC25938CKk A03;
    public final int tabName;

    static {
        EnumC25938CKk enumC25938CKk = new EnumC25938CKk("CHATS", 0, 2132018506);
        A02 = enumC25938CKk;
        EnumC25938CKk enumC25938CKk2 = new EnumC25938CKk("IMAGES", 1, 2132018507);
        A03 = enumC25938CKk2;
        EnumC25938CKk[] enumC25938CKkArr = {enumC25938CKk, enumC25938CKk2, new EnumC25938CKk("VIDEOS", 2, 2132018508)};
        A01 = enumC25938CKkArr;
        A00 = AbstractC269016z.A00(enumC25938CKkArr);
    }

    public EnumC25938CKk(String str, int i, int i2) {
        this.tabName = i2;
    }

    public static EnumC25938CKk valueOf(String str) {
        return (EnumC25938CKk) Enum.valueOf(EnumC25938CKk.class, str);
    }

    public static EnumC25938CKk[] values() {
        return (EnumC25938CKk[]) A01.clone();
    }
}
