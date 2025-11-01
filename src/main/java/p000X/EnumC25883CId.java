package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.CId */
/* loaded from: classes6.dex */
public final class EnumC25883CId extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25883CId[] A01;
    public static final EnumC25883CId A02;
    public static final EnumC25883CId A03;

    static {
        EnumC25883CId enumC25883CId = new EnumC25883CId("LIGHT", 0);
        A03 = enumC25883CId;
        EnumC25883CId enumC25883CId2 = new EnumC25883CId("DARK", 1);
        A02 = enumC25883CId2;
        EnumC25883CId[] enumC25883CIdArr = {enumC25883CId, enumC25883CId2};
        A01 = enumC25883CIdArr;
        A00 = AbstractC269016z.A00(enumC25883CIdArr);
    }

    public EnumC25883CId(String str, int i) {
        super(str, i);
    }

    public static EnumC25883CId valueOf(String str) {
        return (EnumC25883CId) Enum.valueOf(EnumC25883CId.class, str);
    }

    public static EnumC25883CId[] values() {
        return (EnumC25883CId[]) A01.clone();
    }
}
