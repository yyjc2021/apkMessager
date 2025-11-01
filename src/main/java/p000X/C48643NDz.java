package p000X;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.NDz */
/* loaded from: classes9.dex */
public final class C48643NDz {
    public int A00;
    public long A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public Map A0A;

    public static C48643NDz A00(C46981MZb c46981MZb, Integer num, String str, String str2, String str3, long j) {
        HashMap mapA0w = AnonymousClass001.A0w();
        for (MZK mzk : c46981MZb.A06) {
            String str4 = mzk.A01;
            C06D.A02(str4);
            int i = mzk.A00;
            MN1 mn1 = new MN1();
            TimeUnit.SECONDS.toMillis(i);
            mapA0w.put(str4, mn1);
        }
        String str5 = c46981MZb.A05;
        C06D.A02(str5);
        String str6 = c46981MZb.A02;
        C06D.A02(str6);
        String str7 = c46981MZb.A03;
        C06D.A02(str7);
        String str8 = c46981MZb.A04;
        C06D.A02(str8);
        int i2 = c46981MZb.A00;
        C48643NDz c48643NDz = new C48643NDz();
        c48643NDz.A07 = str5;
        c48643NDz.A04 = str6;
        c48643NDz.A05 = str7;
        c48643NDz.A06 = str8;
        c48643NDz.A00 = i2;
        c48643NDz.A0A = mapA0w;
        c48643NDz.A03 = str;
        c48643NDz.A08 = str2;
        c48643NDz.A09 = str3;
        c48643NDz.A01 = (j + TimeUnit.SECONDS.toMillis(i2)) - 10000;
        c48643NDz.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48643NDz;
    }

    public static C48643NDz A01(Integer num, String str, String str2, String str3, String str4, String str5, List list) {
        HashMap mapA0w = AnonymousClass001.A0w();
        for (Object obj : list) {
            System.currentTimeMillis();
            MN1 mn1 = new MN1();
            TimeUnit.SECONDS.toMillis(2147483647L);
            mapA0w.put(obj, mn1);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C48643NDz c48643NDz = new C48643NDz();
        c48643NDz.A07 = "";
        c48643NDz.A04 = str;
        c48643NDz.A05 = "LOCAL";
        c48643NDz.A06 = str2;
        c48643NDz.A00 = Integer.MAX_VALUE;
        c48643NDz.A0A = mapA0w;
        c48643NDz.A03 = str5;
        c48643NDz.A08 = str3;
        c48643NDz.A09 = str4;
        c48643NDz.A01 = (jCurrentTimeMillis + TimeUnit.SECONDS.toMillis(2147483647L)) - 10000;
        c48643NDz.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48643NDz;
    }
}
