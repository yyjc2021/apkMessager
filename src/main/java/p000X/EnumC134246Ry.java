package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6Ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC134246Ry {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC134246Ry[] A01;
    public static final EnumC134246Ry A02;
    public final boolean allowOneToOneThread;
    public final boolean allowSlashTrigger;
    public final boolean alwaysUseSlash;
    public final List searchStrings;
    public final Integer threadCapability;
    public static final EnumC134246Ry A06 = new EnumC134246Ry(null, "NONE", C24750yX.A07(2132022101), 0, false, false, false);
    public static final EnumC134246Ry A07 = new EnumC134246Ry(null, "PROFILE", C24750yX.A07(2132022101), 1, false, false, false);
    public static final EnumC134246Ry A09 = new EnumC134246Ry(115, "THREAD", C24750yX.A07(2132026020), 2, false, false, false);
    public static final EnumC134246Ry A0A = new EnumC134246Ry(null, "THREAD_ACTIVE", C24750yX.A07(2132022101), 3, false, false, false);
    public static final EnumC134246Ry A08 = new EnumC134246Ry(null, "SILENT", C24750yX.A07(2132026030), 4, true, true, true);
    public static final EnumC134246Ry A03 = new EnumC134246Ry(null, "AI", AbstractC16250gj.A1H(2132026015, 2132026016, 2132026017), 5, true, true, false);
    public static final EnumC134246Ry A04 = new EnumC134246Ry(null, "AI_IMAGE", C24750yX.A07(2132026022), 6, true, true, true);
    public static final EnumC134246Ry A05 = new EnumC134246Ry(null, "AI_IMAGE_ME", C24750yX.A07(2132026021), 7, true, true, true);

    static {
        EnumC134246Ry enumC134246Ry = new EnumC134246Ry(279, "ADMINS", C24750yX.A07(2132026014), 8, false, false, false);
        A02 = enumC134246Ry;
        EnumC134246Ry[] enumC134246RyArr = {A06, A07, A09, A0A, A08, A03, A04, A05, enumC134246Ry};
        A01 = enumC134246RyArr;
        A00 = AbstractC269016z.A00(enumC134246RyArr);
    }

    public EnumC134246Ry(Integer num, String str, List list, int i, boolean z, boolean z2, boolean z3) {
        this.searchStrings = list;
        this.allowSlashTrigger = z;
        this.allowOneToOneThread = z2;
        this.alwaysUseSlash = z3;
        this.threadCapability = num;
    }

    public static EnumC134246Ry valueOf(String str) {
        return (EnumC134246Ry) Enum.valueOf(EnumC134246Ry.class, str);
    }

    @NeverInline
    public static EnumC134246Ry[] values() {
        return (EnumC134246Ry[]) A01.clone();
    }

    @NeverInline
    public final boolean A00() {
        return this == A03 || this == A04 || this == A05;
    }
}
