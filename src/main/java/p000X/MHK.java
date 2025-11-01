package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MHK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MHK[] A01;
    public static final MHK A02;
    public static final MHK A03;
    public static final MHK A04;
    public final String value;

    static {
        MHK mhk = new MHK("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A04 = mhk;
        MHK mhk2 = new MHK("HIGH_FRICTION_UPSELL", 1, "HIGH_FRICTION_UPSELL");
        A02 = mhk2;
        MHK mhk3 = new MHK("NOTICE_1", 2, "NOTICE_1");
        A03 = mhk3;
        MHK[] mhkArr = {mhk, mhk2, mhk3, new MHK("NOTICE_2", 3, "NOTICE_2")};
        A01 = mhkArr;
        A00 = AbstractC269016z.A00(mhkArr);
    }

    public MHK(String str, int i, String str2) {
        this.value = str2;
    }

    public static MHK valueOf(String str) {
        return (MHK) Enum.valueOf(MHK.class, str);
    }

    @NeverInline
    public static MHK[] values() {
        return (MHK[]) A01.clone();
    }
}
