package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.AqY */
/* loaded from: classes6.dex */
public final class EnumC22728AqY extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC22728AqY[] A01;
    public static final EnumC22728AqY A02;
    public static final EnumC22728AqY A03;
    public static final EnumC22728AqY A04;
    public static final EnumC22728AqY A05;
    public static final EnumC22728AqY A06;
    public static final EnumC22728AqY A07;
    public static final EnumC22728AqY A08;
    public static final EnumC22728AqY A09;

    static {
        EnumC22728AqY enumC22728AqY = new EnumC22728AqY("PRIVATE_CHAT", 0);
        A07 = enumC22728AqY;
        EnumC22728AqY enumC22728AqY2 = new EnumC22728AqY("BROADCAST_CHAT", 1);
        A05 = enumC22728AqY2;
        EnumC22728AqY enumC22728AqY3 = new EnumC22728AqY("COMMUNITY_GROUP_INVITED_UNJOINED", 2);
        A06 = enumC22728AqY3;
        EnumC22728AqY enumC22728AqY4 = new EnumC22728AqY("ADMOD_CHAT", 3);
        A03 = enumC22728AqY4;
        EnumC22728AqY enumC22728AqY5 = new EnumC22728AqY("PUBLIC_CHAT", 4);
        A08 = enumC22728AqY5;
        EnumC22728AqY enumC22728AqY6 = new EnumC22728AqY("ADMIN_CHAT", 5);
        A02 = enumC22728AqY6;
        EnumC22728AqY enumC22728AqY7 = new EnumC22728AqY("SUPPORTERS_ONLY_CHAT", 6);
        A09 = enumC22728AqY7;
        EnumC22728AqY enumC22728AqY8 = new EnumC22728AqY("ANNOUNCEMENT_CHAT", 7);
        A04 = enumC22728AqY8;
        EnumC22728AqY[] enumC22728AqYArr = {enumC22728AqY, enumC22728AqY2, enumC22728AqY3, enumC22728AqY4, enumC22728AqY5, enumC22728AqY6, enumC22728AqY7, enumC22728AqY8};
        A01 = enumC22728AqYArr;
        A00 = AbstractC269016z.A00(enumC22728AqYArr);
    }

    public EnumC22728AqY(String str, int i) {
        super(str, i);
    }

    public static EnumC22728AqY valueOf(String str) {
        return (EnumC22728AqY) Enum.valueOf(EnumC22728AqY.class, str);
    }

    public static EnumC22728AqY[] values() {
        return (EnumC22728AqY[]) A01.clone();
    }
}
