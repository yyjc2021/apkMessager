package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MH5 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MH5[] A01;
    public static final MH5 A02;
    public static final MH5 A03;
    public final String value;

    static {
        MH5 mh5 = new MH5("BillingAutoUpdate", 0, "billing_autoupdate");
        A02 = mh5;
        MH5 mh52 = new MH5("BillingOverwrite", 1, "billing_overwrite");
        A03 = mh52;
        MH5[] mh5Arr = {mh5, mh52};
        A01 = mh5Arr;
        A00 = AbstractC269016z.A00(mh5Arr);
    }

    public MH5(String str, int i, String str2) {
        this.value = str2;
    }

    public static MH5 valueOf(String str) {
        return (MH5) Enum.valueOf(MH5.class, str);
    }

    public static MH5[] values() {
        return (MH5[]) A01.clone();
    }
}
