package p000X;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CLS extends Enum {
    public static final Set A00;
    public static final Set A01;
    public static final /* synthetic */ EnumEntries A02;
    public static final /* synthetic */ CLS[] A03;
    public static final CLS A04;
    public static final CLS A05;
    public static final CLS A06;
    public static final CLS A07;
    public static final CLS A08;
    public static final CLS A09;
    public static final CLS A0A;
    public static final CLS A0B;
    public static final CLS A0C;
    public static final CLS A0D;
    public static final CLS A0E;
    public static final CLS A0F;

    @Deprecated(message = "SECURITY_QUESTION_HSM was introduced in code but never released to prod users. Keep the value for backward compatibility.")
    public static final CLS A0G;
    public static final CLS A0H;
    public final Number type;

    static {
        CLS cls = new CLS(1, "OFFLINE", 0);
        A0E = cls;
        CLS cls2 = new CLS(2, "HSM", 1);
        A08 = cls2;
        CLS cls3 = new CLS(3, "BLOCK_STORE", 2);
        A04 = cls3;
        CLS cls4 = new CLS(5, "KEYCHAIN", 3);
        A0C = cls4;
        CLS cls5 = new CLS(6, "ICLOUD_KVS", 4);
        A0B = cls5;
        CLS cls6 = new CLS(7, "GOOGLE_DRIVE", 5);
        A06 = cls6;
        CLS cls7 = new CLS(8, "CLOUDKIT", 6);
        A05 = cls7;
        CLS cls8 = new CLS(9, "ICLOUD_DRIVE", 7);
        A09 = cls8;
        CLS cls9 = new CLS(10, "PASSKEY", 8);
        A0F = cls9;
        CLS cls10 = new CLS(11, "ICLOUD_KEYCHAIN", 9);
        A0A = cls10;
        CLS cls11 = new CLS(12, "GOOGLE_ONE_AUTO_BACKUP", 10);
        A07 = cls11;
        CLS cls12 = new CLS(13, "SECURITY_QUESTION_HSM", 11);
        A0G = cls12;
        CLS cls13 = new CLS(14, "TRUSTED_CONTACT", 12);
        A0H = cls13;
        CLS cls14 = new CLS(15, "META_OWNED", 13);
        A0D = cls14;
        CLS[] clsArr = {cls, cls2, cls3, cls4, cls5, cls6, cls7, cls8, cls9, cls10, cls11, cls12, cls13, cls14};
        A03 = clsArr;
        A02 = AbstractC269016z.A00(clsArr);
        A01 = AbstractC23750vr.A07(cls3, cls, cls2, cls6, cls9, cls11, cls13, cls14);
        A00 = AbstractC23750vr.A07(cls, cls2, cls6, cls9, cls13, cls14);
    }

    public CLS(Number number, String str, int i) {
        super(str, i);
        this.type = number;
    }

    public static CLS valueOf(String str) {
        return (CLS) Enum.valueOf(CLS.class, str);
    }

    public static CLS[] values() {
        return (CLS[]) A03.clone();
    }
}
