package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IwF */
/* loaded from: classes8.dex */
public final class EnumC39870IwF extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39870IwF[] A01;
    public static final EnumC39870IwF A02;
    public static final EnumC39870IwF A03;
    public final InterfaceC90634Ku locale;

    static {
        EnumC39870IwF enumC39870IwF = new EnumC39870IwF(null, "USER_GENERATED", 0);
        A03 = enumC39870IwF;
        EnumC39870IwF enumC39870IwF2 = new EnumC39870IwF(AbstractC43861wL.A03, "UI", 1);
        A02 = enumC39870IwF2;
        EnumC39870IwF[] enumC39870IwFArr = {enumC39870IwF, enumC39870IwF2};
        A01 = enumC39870IwFArr;
        A00 = AbstractC269016z.A00(enumC39870IwFArr);
    }

    public EnumC39870IwF(InterfaceC90634Ku interfaceC90634Ku, String str, int i) {
        super(str, i);
        this.locale = interfaceC90634Ku;
    }

    public static EnumC39870IwF valueOf(String str) {
        return (EnumC39870IwF) Enum.valueOf(EnumC39870IwF.class, str);
    }

    public static EnumC39870IwF[] values() {
        return (EnumC39870IwF[]) A01.clone();
    }
}
