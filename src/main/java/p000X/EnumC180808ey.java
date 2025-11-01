package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC180808ey {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC180808ey[] A01;
    public static final EnumC180808ey A02;
    public static final EnumC180808ey A03;
    public static final EnumC180808ey A04;
    public static final EnumC180808ey A05;
    public static final EnumC180808ey A06;
    public static final EnumC180808ey A07;

    static {
        EnumC180808ey enumC180808ey = new EnumC180808ey(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A07 = enumC180808ey;
        EnumC180808ey enumC180808ey2 = new EnumC180808ey("HAS_MORE_LOCAL", 1);
        A03 = enumC180808ey2;
        EnumC180808ey enumC180808ey3 = new EnumC180808ey("HAS_MORE_REMOTE", 2);
        A04 = enumC180808ey3;
        EnumC180808ey enumC180808ey4 = new EnumC180808ey("IS_LOADING_MORE_LOCAL", 3);
        A05 = enumC180808ey4;
        EnumC180808ey enumC180808ey5 = new EnumC180808ey("IS_LOADING_MORE_REMOTE", 4);
        A06 = enumC180808ey5;
        EnumC180808ey enumC180808ey6 = new EnumC180808ey("FULLY_LOADED", 5);
        A02 = enumC180808ey6;
        EnumC180808ey[] enumC180808eyArr = {enumC180808ey, enumC180808ey2, enumC180808ey3, enumC180808ey4, enumC180808ey5, enumC180808ey6};
        A01 = enumC180808eyArr;
        A00 = AbstractC269016z.A00(enumC180808eyArr);
    }

    public EnumC180808ey(String str, int i) {
    }

    public static EnumC180808ey valueOf(String str) {
        return (EnumC180808ey) Enum.valueOf(EnumC180808ey.class, str);
    }

    public static EnumC180808ey[] values() {
        return (EnumC180808ey[]) A01.clone();
    }
}
