package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IuL */
/* loaded from: classes8.dex */
public final class EnumC39752IuL extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39752IuL[] A01;
    public static final EnumC39752IuL A02;
    public static final EnumC39752IuL A03;

    static {
        EnumC39752IuL enumC39752IuL = new EnumC39752IuL("ONLY_YOU", 0);
        A03 = enumC39752IuL;
        EnumC39752IuL enumC39752IuL2 = new EnumC39752IuL("ALL_CHAT_MEMBERS", 1);
        A02 = enumC39752IuL2;
        EnumC39752IuL[] enumC39752IuLArr = {enumC39752IuL, enumC39752IuL2};
        A01 = enumC39752IuLArr;
        A00 = AbstractC269016z.A00(enumC39752IuLArr);
    }

    public EnumC39752IuL(String str, int i) {
        super(str, i);
    }

    public static EnumC39752IuL valueOf(String str) {
        return (EnumC39752IuL) Enum.valueOf(EnumC39752IuL.class, str);
    }

    public static EnumC39752IuL[] values() {
        return (EnumC39752IuL[]) A01.clone();
    }
}
