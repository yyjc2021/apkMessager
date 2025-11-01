package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC52592Vt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52592Vt[] A01;
    public static final EnumC52592Vt A02;
    public static final EnumC52592Vt A03;
    public static final EnumC52592Vt A04;

    static {
        EnumC52592Vt enumC52592Vt = new EnumC52592Vt("ADVANCED_CRYPTO_TRANSPORT", 0);
        A02 = enumC52592Vt;
        EnumC52592Vt enumC52592Vt2 = new EnumC52592Vt("OPEN_THREAD", 1);
        A04 = enumC52592Vt2;
        EnumC52592Vt enumC52592Vt3 = new EnumC52592Vt("COMMUNITY_THREAD", 2);
        A03 = enumC52592Vt3;
        EnumC52592Vt[] enumC52592VtArr = {enumC52592Vt, enumC52592Vt2, enumC52592Vt3};
        A01 = enumC52592VtArr;
        A00 = AbstractC269016z.A00(enumC52592VtArr);
    }

    public EnumC52592Vt(String str, int i) {
    }

    public static EnumC52592Vt valueOf(String str) {
        return (EnumC52592Vt) Enum.valueOf(EnumC52592Vt.class, str);
    }

    public static EnumC52592Vt[] values() {
        return (EnumC52592Vt[]) A01.clone();
    }
}
