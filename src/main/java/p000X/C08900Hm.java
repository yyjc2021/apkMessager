package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.0Hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08900Hm {
    @NeverInline
    public static final C08890Hl A00(EnumC83853uz enumC83853uz, List list) {
        C17700kr c17700kr = C17700kr.A00;
        return new C08890Hl(enumC83853uz, c17700kr, c17700kr, list, null, false);
    }

    public static final C08890Hl A01(EnumC83853uz enumC83853uz, List list, List list2) {
        C24750yX.A0G(list2, 2);
        return new C08890Hl(enumC83853uz, list, list2, C17700kr.A00, null, false);
    }

    @NeverInline
    public static final C08890Hl A02(EnumC83853uz enumC83853uz, List list, List list2, boolean z) {
        return new C08890Hl(enumC83853uz, list, list2, C17700kr.A00, null, z);
    }

    @NeverInline
    public final C08890Hl A03(EnumC83853uz enumC83853uz) {
        return A04(enumC83853uz, C17700kr.A00);
    }

    public final C08890Hl A04(EnumC83853uz enumC83853uz, List list) {
        return A01(enumC83853uz, list, C17700kr.A00);
    }

    @NeverInline
    public final C08890Hl A05(List list) {
        return A04(EnumC83853uz.A05, list);
    }
}
