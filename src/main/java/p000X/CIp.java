package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIp[] A01;
    public static final CIp A02;
    public static final CIp A03;

    static {
        CIp cIp = new CIp("IntroScreen", 0);
        A02 = cIp;
        CIp cIp2 = new CIp("PinHardBlock", 1);
        A03 = cIp2;
        CIp[] cIpArr = {cIp, cIp2};
        A01 = cIpArr;
        A00 = AbstractC269016z.A00(cIpArr);
    }

    public CIp(String str, int i) {
    }

    public static CIp valueOf(String str) {
        return (CIp) Enum.valueOf(CIp.class, str);
    }

    public static CIp[] values() {
        return (CIp[]) A01.clone();
    }
}
