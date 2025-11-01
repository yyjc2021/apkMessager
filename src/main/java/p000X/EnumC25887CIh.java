package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25887CIh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25887CIh[] A01;
    public static final EnumC25887CIh A02;
    public static final EnumC25887CIh A03;

    static {
        EnumC25887CIh enumC25887CIh = new EnumC25887CIh("ENVIRONMENTS_UPDATED", 0);
        A03 = enumC25887CIh;
        EnumC25887CIh enumC25887CIh2 = new EnumC25887CIh("CONFIG_UPDATED", 1);
        A02 = enumC25887CIh2;
        EnumC25887CIh[] enumC25887CIhArr = {enumC25887CIh, enumC25887CIh2};
        A01 = enumC25887CIhArr;
        A00 = AbstractC269016z.A00(enumC25887CIhArr);
    }

    public EnumC25887CIh(String str, int i) {
    }

    public static EnumC25887CIh valueOf(String str) {
        return (EnumC25887CIh) Enum.valueOf(EnumC25887CIh.class, str);
    }

    public static EnumC25887CIh[] values() {
        return (EnumC25887CIh[]) A01.clone();
    }
}
