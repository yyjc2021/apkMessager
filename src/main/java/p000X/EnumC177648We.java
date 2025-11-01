package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.8We */
/* loaded from: classes5.dex */
public final class EnumC177648We extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC177648We[] A01;
    public static final EnumC177648We A02;
    public static final EnumC177648We A03;
    public static final EnumC177648We A04;

    static {
        EnumC177648We enumC177648We = new EnumC177648We("DEFAULT", 0);
        A02 = enumC177648We;
        EnumC177648We enumC177648We2 = new EnumC177648We("TITLE_BAR_CLICKED_ON", 1);
        A04 = enumC177648We2;
        EnumC177648We enumC177648We3 = new EnumC177648We("THREAD_SCROLL_DETECTED", 2);
        A03 = enumC177648We3;
        EnumC177648We[] enumC177648WeArr = {enumC177648We, enumC177648We2, enumC177648We3};
        A01 = enumC177648WeArr;
        A00 = AbstractC269016z.A00(enumC177648WeArr);
    }

    public EnumC177648We(String str, int i) {
        super(str, i);
    }

    public static EnumC177648We valueOf(String str) {
        return (EnumC177648We) Enum.valueOf(EnumC177648We.class, str);
    }

    public static EnumC177648We[] values() {
        return (EnumC177648We[]) A01.clone();
    }
}
