package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.6Hd */
/* loaded from: classes4.dex */
public final class EnumC131566Hd extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC131566Hd[] A01;
    public static final EnumC131566Hd A02;
    public static final EnumC131566Hd A03;

    static {
        EnumC131566Hd enumC131566Hd = new EnumC131566Hd("FB", 0);
        A02 = enumC131566Hd;
        EnumC131566Hd enumC131566Hd2 = new EnumC131566Hd("MESSENGER", 1);
        A03 = enumC131566Hd2;
        EnumC131566Hd[] enumC131566HdArr = {enumC131566Hd, enumC131566Hd2};
        A01 = enumC131566HdArr;
        A00 = AbstractC269016z.A00(enumC131566HdArr);
    }

    public EnumC131566Hd(String str, int i) {
        super(str, i);
    }

    public static EnumC131566Hd valueOf(String str) {
        return (EnumC131566Hd) Enum.valueOf(EnumC131566Hd.class, str);
    }

    public static EnumC131566Hd[] values() {
        return (EnumC131566Hd[]) A01.clone();
    }
}
