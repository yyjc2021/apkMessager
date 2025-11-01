package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHU[] A01;
    public static final MHU A02;
    public static final MHU A03;
    public static final MHU A04;
    public final String nameValue;

    static {
        MHU mhu = new MHU("CONTROLLER_INITIALIZATION", 0, "controller_initialization");
        A03 = mhu;
        MHU mhu2 = new MHU("APP_FOREGROUND", 1, "app_foreground");
        A02 = mhu2;
        MHU mhu3 = new MHU("LOGOUT", 2, "logout");
        A04 = mhu3;
        MHU[] mhuArr = {mhu, mhu2, mhu3, new MHU("DECRYPTION_EXCEPTION", 3, "decryption_exception")};
        A01 = mhuArr;
        A00 = AbstractC269016z.A00(mhuArr);
    }

    public MHU(String str, int i, String str2) {
        this.nameValue = str2;
    }

    public static MHU valueOf(String str) {
        return (MHU) Enum.valueOf(MHU.class, str);
    }

    public static MHU[] values() {
        return (MHU[]) A01.clone();
    }
}
