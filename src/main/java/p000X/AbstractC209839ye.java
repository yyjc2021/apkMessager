package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC209839ye {
    public static C201629hV A00(EnumC39767Iua enumC39767Iua, Integer num, String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, List list3, List list4, List list5, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C201629hV c201629hV = new C201629hV();
        c201629hV.A05 = enumC39767Iua;
        c201629hV.A0C = str6;
        c201629hV.A03 = i3;
        c201629hV.A04 = i4;
        c201629hV.A0A = str4;
        c201629hV.A0J = z2;
        c201629hV.A07 = str;
        c201629hV.A0B = str5;
        c201629hV.A09 = str3;
        c201629hV.A0D = list;
        c201629hV.A0G = list4;
        c201629hV.A0F = list3;
        c201629hV.A0H = list5;
        c201629hV.A0I = z;
        c201629hV.A06 = num;
        c201629hV.A0L = z4;
        c201629hV.A0O = true;
        c201629hV.A0N = z6;
        c201629hV.A0K = z3;
        c201629hV.A0M = z5;
        c201629hV.A00 = i;
        c201629hV.A01 = i2;
        c201629hV.A02 = -1;
        c201629hV.A0E = list2;
        c201629hV.A08 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c201629hV;
    }

    public static C201629hV A01(EnumC39767Iua enumC39767Iua, String str, String str2, String str3, String str4, List list, List list2, List list3, List list4, int i, boolean z, boolean z2) {
        return A00(enumC39767Iua, null, str, str2, str3, null, "NORMAL", str4, null, list, list2, list3, list4, 0, 0, 100, i, false, z, z2, false, false, false);
    }
}
