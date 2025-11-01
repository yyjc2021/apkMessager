package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.53u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1076753u implements InterfaceC161407h4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1076753u[] A01;
    public static final EnumC1076753u A02;
    public static final EnumC1076753u A03;
    public static final EnumC1076753u A04;
    public static final EnumC1076753u A05;
    public static final EnumC1076753u A06;
    public static final EnumC1076753u A07;
    public static final EnumC1076753u A08;
    public static final EnumC1076753u A09;

    static {
        EnumC1076753u enumC1076753u = new EnumC1076753u("DEFAULT", 0);
        A04 = enumC1076753u;
        EnumC1076753u enumC1076753u2 = new EnumC1076753u("APP_DISABLED", 1);
        A02 = enumC1076753u2;
        EnumC1076753u enumC1076753u3 = new EnumC1076753u("PRODUCT_DISABLED", 2);
        A08 = enumC1076753u3;
        EnumC1076753u enumC1076753u4 = new EnumC1076753u("APP_STARTING", 3);
        A03 = enumC1076753u4;
        EnumC1076753u enumC1076753u5 = new EnumC1076753u("MAIN_THREAD", 4);
        A07 = enumC1076753u5;
        EnumC1076753u enumC1076753u6 = new EnumC1076753u("DISK_CACHE_TIMEOUT", 5);
        A06 = enumC1076753u6;
        EnumC1076753u enumC1076753u7 = new EnumC1076753u("DISK_CACHE_HIT", 6);
        A05 = enumC1076753u7;
        EnumC1076753u enumC1076753u8 = new EnumC1076753u("URI_INELIGIBLE", 7);
        A09 = enumC1076753u8;
        EnumC1076753u[] enumC1076753uArr = {enumC1076753u, enumC1076753u2, enumC1076753u3, enumC1076753u4, enumC1076753u5, enumC1076753u6, enumC1076753u7, enumC1076753u8};
        A01 = enumC1076753uArr;
        A00 = AbstractC269016z.A00(enumC1076753uArr);
    }

    public EnumC1076753u(String str, int i) {
    }

    public static EnumC1076753u valueOf(String str) {
        return (EnumC1076753u) Enum.valueOf(EnumC1076753u.class, str);
    }

    public static EnumC1076753u[] values() {
        return (EnumC1076753u[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return AbstractC10760Rg.A0Z("ClassicFetchStrategy: ", name());
    }
}
