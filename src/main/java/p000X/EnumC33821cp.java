package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.1cp */
/* loaded from: classes2.dex */
public final class EnumC33821cp extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC33821cp[] A01;
    public static final EnumC33821cp A02;
    public static final EnumC33821cp A03;
    public static final EnumC33821cp A04;
    public final String key;

    static {
        EnumC33821cp enumC33821cp = new EnumC33821cp("RecoveryCode", 0, "rc");
        A04 = enumC33821cp;
        EnumC33821cp enumC33821cp2 = new EnumC33821cp("MessageExpirationOptOutKey", 1, "me_opt_out_flag");
        A02 = enumC33821cp2;
        EnumC33821cp enumC33821cp3 = new EnumC33821cp("MessageExpirationTriggeredKey", 2, "me_triggered_flag");
        A03 = enumC33821cp3;
        EnumC33821cp[] enumC33821cpArr = {enumC33821cp, enumC33821cp2, enumC33821cp3, new EnumC33821cp("TestSharedKey", 3, "testSharedKey")};
        A01 = enumC33821cpArr;
        A00 = AbstractC269016z.A00(enumC33821cpArr);
    }

    public EnumC33821cp(String str, int i, String str2) {
        super(str, i);
        this.key = str2;
    }

    public static EnumC33821cp valueOf(String str) {
        return (EnumC33821cp) Enum.valueOf(EnumC33821cp.class, str);
    }

    public static EnumC33821cp[] values() {
        return (EnumC33821cp[]) A01.clone();
    }
}
