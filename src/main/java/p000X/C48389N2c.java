package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.N2c, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48389N2c {
    public int A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public Map A0G;
    public Map A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public static C48389N2c A00(String str, String str2) {
        C24750yX.A0G(str, 1);
        C48389N2c c48389N2c = new C48389N2c();
        c48389N2c.A0E = str2;
        c48389N2c.A07 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48389N2c;
    }

    public final MYN A01() {
        String str = this.A0E;
        String str2 = this.A07;
        String str3 = this.A0C;
        String str4 = this.A0B;
        String str5 = this.A03;
        String str6 = this.A04;
        String str7 = this.A05;
        String str8 = this.A08;
        String str9 = this.A06;
        String str10 = this.A0D;
        String str11 = this.A09;
        boolean z = this.A0K;
        long j = this.A01;
        int i = this.A00;
        Map map = this.A0G;
        String str12 = this.A0F;
        boolean z2 = this.A0J;
        boolean z3 = this.A0I;
        String str13 = this.A02;
        Map map2 = this.A0H;
        String str14 = this.A0A;
        MYN myn = new MYN();
        myn.A0E = str;
        myn.A07 = str2;
        myn.A0C = str3;
        myn.A0B = str4;
        myn.A03 = str5;
        myn.A04 = str6;
        myn.A05 = str7;
        myn.A08 = str8;
        myn.A06 = str9;
        myn.A0D = str10;
        myn.A09 = str11;
        myn.A0K = z;
        myn.A01 = j;
        myn.A00 = i;
        myn.A0H = map;
        myn.A0F = str12;
        myn.A0J = z2;
        myn.A0I = z3;
        myn.A02 = str13;
        myn.A0G = map2;
        myn.A0A = str14;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return myn;
    }

    public final void A02(String str, String str2) {
        C24750yX.A0G(str2, 1);
        Map mapA0w = this.A0G;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            this.A0G = mapA0w;
        }
        mapA0w.put(str, str2);
    }
}
