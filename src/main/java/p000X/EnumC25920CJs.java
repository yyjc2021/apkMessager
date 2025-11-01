package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25920CJs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25920CJs[] A01;
    public static final EnumC25920CJs A02;
    public static final EnumC25920CJs A03;
    public static final EnumC25920CJs A04;
    public static final EnumC25920CJs A05;

    static {
        EnumC25920CJs enumC25920CJs = new EnumC25920CJs("SAM_MODEL_DOWNLOAD_CONFIG", 0);
        A02 = enumC25920CJs;
        EnumC25920CJs enumC25920CJs2 = new EnumC25920CJs("U2NET_MODEL_DOWNLOAD_CONFIG", 1);
        A04 = enumC25920CJs2;
        EnumC25920CJs enumC25920CJs3 = new EnumC25920CJs("SAM_MODEL_PROCESS_CONFIG", 2);
        A03 = enumC25920CJs3;
        EnumC25920CJs enumC25920CJs4 = new EnumC25920CJs("U2NET_MODEL_PROCESS_CONFIG", 3);
        A05 = enumC25920CJs4;
        EnumC25920CJs[] enumC25920CJsArr = {enumC25920CJs, enumC25920CJs2, enumC25920CJs3, enumC25920CJs4};
        A01 = enumC25920CJsArr;
        A00 = AbstractC269016z.A00(enumC25920CJsArr);
    }

    public EnumC25920CJs(String str, int i) {
    }

    public static EnumC25920CJs valueOf(String str) {
        return (EnumC25920CJs) Enum.valueOf(EnumC25920CJs.class, str);
    }

    public static EnumC25920CJs[] values() {
        return (EnumC25920CJs[]) A01.clone();
    }
}
