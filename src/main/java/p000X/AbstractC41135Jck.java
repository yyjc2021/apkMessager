package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jck, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41135Jck {
    public static final C39457IpL A00(C40355JAy c40355JAy, EnumC56818SXa enumC56818SXa, Integer num, String str, String str2, boolean z) {
        C24750yX.A0G(str2, 2);
        String str3 = c40355JAy.A07;
        String str4 = c40355JAy.A09;
        int i = c40355JAy.A00;
        boolean z2 = c40355JAy.A0I;
        String str5 = c40355JAy.A0A;
        String str6 = c40355JAy.A0E;
        String str7 = c40355JAy.A02.A00;
        boolean z3 = c40355JAy.A0G;
        String str8 = c40355JAy.A0C;
        boolean z4 = c40355JAy.A0K;
        boolean z5 = c40355JAy.A0J;
        String str9 = c40355JAy.A0D;
        C18P.A1J(str3, str4);
        C24750yX.A0G(str7, 12);
        C39457IpL c39457IpL = new C39457IpL(str3, str, false);
        c39457IpL.A05 = str3;
        c39457IpL.A06 = str2;
        c39457IpL.A04 = str4;
        c39457IpL.A00 = i;
        c39457IpL.A0E = z2;
        c39457IpL.A07 = str5;
        c39457IpL.A0B = str6;
        c39457IpL.A0D = z;
        c39457IpL.A08 = str;
        c39457IpL.A01 = enumC56818SXa;
        c39457IpL.A02 = num;
        c39457IpL.A03 = str7;
        c39457IpL.A0C = z3;
        c39457IpL.A09 = str8;
        c39457IpL.A0G = z4;
        c39457IpL.A0F = z5;
        c39457IpL.A0A = str9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39457IpL;
    }

    public static final String A01(Context context, C41974Jss c41974Jss) {
        C24750yX.A0G(context, 1);
        return C24750yX.areEqual(c41974Jss.A04, "RECENTS_SECTION_ID") ? AbstractC22353AkE.A0v(context, 2132018470) : String.valueOf(c41974Jss.A03);
    }
}
