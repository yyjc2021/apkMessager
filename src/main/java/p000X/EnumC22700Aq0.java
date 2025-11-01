package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.Aq0 */
/* loaded from: classes6.dex */
public final class EnumC22700Aq0 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC22700Aq0[] A01;
    public static final EnumC22700Aq0 A02;
    public static final EnumC22700Aq0 A03;
    public static final EnumC22700Aq0 A04;
    public static final EnumC22700Aq0 A05;

    static {
        EnumC22700Aq0 enumC22700Aq0 = new EnumC22700Aq0("SOFT_NUDGE", 0);
        A05 = enumC22700Aq0;
        EnumC22700Aq0 enumC22700Aq02 = new EnumC22700Aq0("SOFT_BLOCK", 1);
        A04 = enumC22700Aq02;
        EnumC22700Aq0 enumC22700Aq03 = new EnumC22700Aq0("HARD_BLOCK", 2);
        A02 = enumC22700Aq03;
        EnumC22700Aq0 enumC22700Aq04 = new EnumC22700Aq0("NONE", 3);
        A03 = enumC22700Aq04;
        EnumC22700Aq0[] enumC22700Aq0Arr = {enumC22700Aq0, enumC22700Aq02, enumC22700Aq03, enumC22700Aq04};
        A01 = enumC22700Aq0Arr;
        A00 = AbstractC269016z.A00(enumC22700Aq0Arr);
    }

    public EnumC22700Aq0(String str, int i) {
        super(str, i);
    }

    public static EnumC22700Aq0 valueOf(String str) {
        return (EnumC22700Aq0) Enum.valueOf(EnumC22700Aq0.class, str);
    }

    public static EnumC22700Aq0[] values() {
        return (EnumC22700Aq0[]) A01.clone();
    }
}
