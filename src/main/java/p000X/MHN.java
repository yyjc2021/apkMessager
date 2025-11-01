package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHN {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHN[] A01;
    public static final MHN A02;
    public static final MHN A03;
    public static final MHN A04;
    public final String value;

    static {
        MHN mhn = new MHN("BLOKS_SHELL_TEST", 0, "bloks_shell_test");
        A02 = mhn;
        MHN mhn2 = new MHN("PAYMENTS_AUTOFILL", 1, "payments_autofill");
        A04 = mhn2;
        MHN mhn3 = new MHN("ENCRYPTED_BACKUPS", 2, "encrypted_backups");
        A03 = mhn3;
        MHN[] mhnArr = {mhn, mhn2, mhn3};
        A01 = mhnArr;
        A00 = AbstractC269016z.A00(mhnArr);
    }

    public MHN(String str, int i, String str2) {
        this.value = str2;
    }

    public static MHN valueOf(String str) {
        return (MHN) Enum.valueOf(MHN.class, str);
    }

    public static MHN[] values() {
        return (MHN[]) A01.clone();
    }
}
