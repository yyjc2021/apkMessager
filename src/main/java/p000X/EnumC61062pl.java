package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.2pl */
/* loaded from: classes2.dex */
public final class EnumC61062pl extends Enum implements InterfaceC161527hG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC61062pl[] A01;
    public static final EnumC61062pl A02;
    public final String locationName = "Interstitials";

    static {
        EnumC61062pl enumC61062pl = new EnumC61062pl();
        A02 = enumC61062pl;
        EnumC61062pl[] enumC61062plArr = {enumC61062pl};
        A01 = enumC61062plArr;
        A00 = AbstractC269016z.A00(enumC61062plArr);
    }

    public EnumC61062pl() {
        super("INTERSTITIALS", 0);
        this.locationName = "Interstitials";
    }

    public static EnumC61062pl valueOf(String str) {
        return (EnumC61062pl) Enum.valueOf(EnumC61062pl.class, str);
    }

    public static EnumC61062pl[] values() {
        return (EnumC61062pl[]) A01.clone();
    }
}
