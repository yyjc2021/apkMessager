package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39769Iuc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39769Iuc[] A01;
    public static final EnumC39769Iuc A02;
    public static final EnumC39769Iuc A03;
    public static final EnumC39769Iuc A04;

    static {
        EnumC39769Iuc enumC39769Iuc = new EnumC39769Iuc("QR_CODE_SCANNER", 0);
        A04 = enumC39769Iuc;
        EnumC39769Iuc enumC39769Iuc2 = new EnumC39769Iuc("EB_NETWORK_VERIFICATION", 1);
        A02 = enumC39769Iuc2;
        EnumC39769Iuc enumC39769Iuc3 = new EnumC39769Iuc("P2M_THREAD_TOP", 2);
        A03 = enumC39769Iuc3;
        EnumC39769Iuc[] enumC39769IucArr = {enumC39769Iuc, enumC39769Iuc2, enumC39769Iuc3};
        A01 = enumC39769IucArr;
        A00 = AbstractC269016z.A00(enumC39769IucArr);
    }

    public EnumC39769Iuc(String str, int i) {
    }

    public static EnumC39769Iuc valueOf(String str) {
        return (EnumC39769Iuc) Enum.valueOf(EnumC39769Iuc.class, str);
    }

    public static EnumC39769Iuc[] values() {
        return (EnumC39769Iuc[]) A01.clone();
    }
}
