package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CJU extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJU[] A01;
    public static final CJU A02;
    public static final CJU A03;
    public static final CJU A04;

    static {
        CJU cju = new CJU("PUSH_NOTIFICATION", 0);
        A04 = cju;
        CJU cju2 = new CJU("EB_SETTINGS", 1);
        A02 = cju2;
        CJU cju3 = new CJU("OMNISTORE", 2);
        A03 = cju3;
        CJU[] cjuArr = {cju, cju2, cju3};
        A01 = cjuArr;
        A00 = AbstractC269016z.A00(cjuArr);
    }

    public CJU(String str, int i) {
        super(str, i);
    }

    public static CJU valueOf(String str) {
        return (CJU) Enum.valueOf(CJU.class, str);
    }

    public static CJU[] values() {
        return (CJU[]) A01.clone();
    }
}
