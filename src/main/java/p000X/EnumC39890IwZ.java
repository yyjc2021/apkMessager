package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.IwZ */
/* loaded from: classes8.dex */
public final class EnumC39890IwZ extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC39890IwZ[] A02;
    public static final EnumC39890IwZ A03;
    public static final EnumC39890IwZ A04;
    public static final EnumC39890IwZ A05;
    public final String appName;

    static {
        EnumC39890IwZ enumC39890IwZ = new EnumC39890IwZ("FACEBOOK", 0, "FACEBOOK");
        A03 = enumC39890IwZ;
        EnumC39890IwZ enumC39890IwZ2 = new EnumC39890IwZ("INSTAGRAM", 1, "INSTAGRAM");
        A04 = enumC39890IwZ2;
        EnumC39890IwZ enumC39890IwZ3 = new EnumC39890IwZ("THREADS", 2, "THREADS");
        A05 = enumC39890IwZ3;
        EnumC39890IwZ[] enumC39890IwZArr = {enumC39890IwZ, enumC39890IwZ2, enumC39890IwZ3, new EnumC39890IwZ("FRL", 3, "FRL")};
        A02 = enumC39890IwZArr;
        A01 = AbstractC269016z.A00(enumC39890IwZArr);
        A00 = AnonymousClass016.A01(C43741KkP.A00);
    }

    public EnumC39890IwZ(String str, int i, String str2) {
        super(str, i);
        this.appName = str2;
    }

    public static EnumC39890IwZ valueOf(String str) {
        return (EnumC39890IwZ) Enum.valueOf(EnumC39890IwZ.class, str);
    }

    public static EnumC39890IwZ[] values() {
        return (EnumC39890IwZ[]) A02.clone();
    }
}
