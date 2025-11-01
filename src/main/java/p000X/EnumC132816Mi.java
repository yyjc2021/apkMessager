package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6Mi */
/* loaded from: classes4.dex */
public final class EnumC132816Mi extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC132816Mi[] A01;
    public static final EnumC132816Mi A02;
    public static final EnumC132816Mi A03;
    public static final EnumC132816Mi A04;
    public static final EnumC132816Mi A05;
    public static final EnumC132816Mi A06;

    static {
        EnumC132816Mi enumC132816Mi = new EnumC132816Mi("JUMP_BY_SEEKING_GENERAL_TARGET_BUFFER", 0);
        A05 = enumC132816Mi;
        EnumC132816Mi enumC132816Mi2 = new EnumC132816Mi("JUMP_BY_TRIMMING_BY_BUFFER_METER", 1);
        A06 = enumC132816Mi2;
        EnumC132816Mi enumC132816Mi3 = new EnumC132816Mi("JUMP_BY_DISCONTINUITY_LOADING", 2);
        A03 = enumC132816Mi3;
        EnumC132816Mi enumC132816Mi4 = new EnumC132816Mi("JUMP_BY_PAUSE_LOADING", 3);
        A04 = enumC132816Mi4;
        EnumC132816Mi enumC132816Mi5 = new EnumC132816Mi("INITIAL_BUFFER_TRIM", 4);
        A02 = enumC132816Mi5;
        EnumC132816Mi[] enumC132816MiArr = {enumC132816Mi, enumC132816Mi2, enumC132816Mi3, enumC132816Mi4, enumC132816Mi5};
        A01 = enumC132816MiArr;
        A00 = AbstractC269016z.A00(enumC132816MiArr);
    }

    public EnumC132816Mi(String str, int i) {
        super(str, i);
    }

    public static EnumC132816Mi valueOf(String str) {
        return (EnumC132816Mi) Enum.valueOf(EnumC132816Mi.class, str);
    }

    public static EnumC132816Mi[] values() {
        return (EnumC132816Mi[]) A01.clone();
    }
}
