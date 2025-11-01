package p000X;

import android.net.Uri;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.6gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC139646gE {
    public static final C6OB A00;

    static {
        C6OB c6ob = C6OB.$redex_init_class;
        A00 = new C6OB(Uri.parse("www.facebook.com"), null, 0L, -1L);
    }

    public static C6OB A00(C6OB c6ob, boolean z) {
        if (c6ob != null && (c6ob.A07 instanceof C6OD)) {
            C6OD c6odA00 = C6OD.A00(c6ob);
            if (c6odA00.A0S != z) {
                String str = c6odA00.A0L;
                long j = c6odA00.A09;
                boolean z2 = c6odA00.A0T;
                int i = c6odA00.A07;
                int i2 = c6odA00.A06;
                int i3 = c6odA00.A00;
                int i4 = c6odA00.A08;
                boolean z3 = c6odA00.A0V;
                boolean z4 = c6odA00.A0R;
                int i5 = c6odA00.A04;
                long j2 = c6odA00.A0B;
                C6OE c6oe = c6odA00.A0H;
                boolean z5 = c6odA00.A0U;
                int i6 = c6odA00.A05;
                int i7 = (int) c6odA00.A0C;
                long j3 = c6odA00.A0E;
                long j4 = c6odA00.A0A;
                int i8 = c6odA00.A01;
                Map map = c6odA00.A0P;
                int i9 = c6odA00.A03;
                String str2 = c6odA00.A0J;
                String str3 = c6odA00.A0I;
                C6OF c6of = c6odA00.A0G;
                int i10 = c6odA00.A02;
                boolean z6 = c6odA00.A0Q;
                String str4 = c6odA00.A0N;
                String str5 = c6odA00.A0K;
                String str6 = c6odA00.A0O;
                String str7 = c6odA00.A0M;
                long j5 = c6odA00.A0F;
                long j6 = c6odA00.A0D;
                C53713QYu c53713QYu = new C53713QYu(c6ob);
                c53713QYu.A06 = new C6OD(c6of, c6oe, str, str2, str3, str4, str5, str6, str7, map, i, i2, i3, i4, i5, i6, i8, i9, i10, j, j2, i7, j3, j4, j5, j6, z2, z3, z4, z5, z6, z);
                return c53713QYu.A00();
            }
        }
        return c6ob;
    }

    public static void A01(C6OB c6ob, String str, String str2) {
        if (str == null || str2 == null || !(c6ob.A07 instanceof C6OD)) {
            return;
        }
        C6OD.A00(c6ob).A0P.put(str, str2);
    }

    public static void A02(C6OB c6ob, Map map) {
        if (c6ob.A07 instanceof C6OD) {
            C6OD.A00(c6ob).A0P.clear();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                AbstractC93754aD.A1Q(AnonymousClass001.A13(itA12), C6OD.A00(c6ob).A0P);
            }
        }
    }
}
