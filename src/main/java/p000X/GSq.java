package p000X;

import com.facebook.msys.mci.CQLResultSet;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GSq {
    public static C31763EsD A00() {
        C31763EsD c31763EsD = new C31763EsD();
        c31763EsD.A0p = null;
        c31763EsD.A0H = null;
        c31763EsD.A0o = null;
        c31763EsD.A0q = null;
        c31763EsD.A0n = null;
        c31763EsD.A0i = null;
        c31763EsD.A0f = null;
        c31763EsD.A0e = null;
        c31763EsD.A0O = null;
        c31763EsD.A0h = null;
        c31763EsD.A0Q = null;
        c31763EsD.A0J = null;
        c31763EsD.A0K = null;
        c31763EsD.A0S = null;
        c31763EsD.A0T = null;
        c31763EsD.A0F = null;
        c31763EsD.A02 = 0;
        c31763EsD.A0m = null;
        c31763EsD.A05 = null;
        c31763EsD.A0g = null;
        c31763EsD.A03 = -1;
        c31763EsD.A0D = null;
        c31763EsD.A0s = false;
        c31763EsD.A0k = null;
        c31763EsD.A0d = null;
        c31763EsD.A0N = null;
        c31763EsD.A0A = null;
        c31763EsD.A0C = null;
        c31763EsD.A0B = null;
        c31763EsD.A0c = null;
        c31763EsD.A0M = null;
        c31763EsD.A07 = null;
        c31763EsD.A0l = null;
        c31763EsD.A0j = null;
        c31763EsD.A00 = 0;
        c31763EsD.A0P = null;
        c31763EsD.A01 = 0;
        c31763EsD.A0U = null;
        c31763EsD.A0Z = null;
        c31763EsD.A0b = null;
        c31763EsD.A0a = null;
        c31763EsD.A0W = null;
        c31763EsD.A0X = null;
        c31763EsD.A0Y = null;
        c31763EsD.A0I = null;
        c31763EsD.A0R = null;
        c31763EsD.A04 = null;
        c31763EsD.A09 = null;
        c31763EsD.A0r = null;
        c31763EsD.A08 = null;
        c31763EsD.A0V = null;
        c31763EsD.A0E = null;
        c31763EsD.A06 = null;
        c31763EsD.A0G = null;
        c31763EsD.A0L = null;
        return c31763EsD;
    }

    public static final ImmutableList A01(Object obj) {
        C31763EsD c31763EsDA00;
        boolean z = obj instanceof F9D;
        int iA04 = (z || (obj instanceof F9C) || (obj instanceof F9B)) ? C18N.A04((ECS) obj) : 0;
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i = 0; i < iA04; i++) {
            if (z) {
                c31763EsDA00 = A00();
                ECS ecs = (ECS) obj;
                A07(c31763EsDA00, ecs, i);
                A02(c31763EsDA00, ecs.mResultSet, ecs, i);
                A05(c31763EsDA00, ecs, i);
                c31763EsDA00.A0c = ecs.mResultSet.getString(i, 31);
                c31763EsDA00.A0M = ecs.mResultSet.getNullableLong(i, 33);
                A04(c31763EsDA00, ecs, i);
                c31763EsDA00.A0Z = ecs.mResultSet.getString(i, 43);
                c31763EsDA00.A0a = ecs.mResultSet.getString(i, 45);
                c31763EsDA00.A0b = ecs.mResultSet.getString(i, 44);
                c31763EsDA00.A0W = ecs.mResultSet.getString(i, 50);
                c31763EsDA00.A0X = ecs.mResultSet.getString(i, 62);
                c31763EsDA00.A0Y = ecs.mResultSet.getString(i, 63);
                A06(c31763EsDA00, ecs, i);
                c31763EsDA00.A0r = ecs.mResultSet.getString(i, 53);
                A03(c31763EsDA00, ecs, i);
                c31763EsDA00.A06 = ecs.mResultSet.getNullableInteger(i, 59);
                c31763EsDA00.A0G = ecs.mResultSet.getNullableLong(i, 61);
                c31763EsDA00.A0L = ecs.mResultSet.getNullableLong(i, 34);
            } else if (obj instanceof F9C) {
                c31763EsDA00 = A00();
                ECS ecs2 = (ECS) obj;
                A07(c31763EsDA00, ecs2, i);
                A02(c31763EsDA00, ecs2.mResultSet, ecs2, i);
                A05(c31763EsDA00, ecs2, i);
                A04(c31763EsDA00, ecs2, i);
                c31763EsDA00.A0Z = ecs2.mResultSet.getString(i, 43);
                c31763EsDA00.A0W = ecs2.mResultSet.getString(i, 50);
                c31763EsDA00.A0X = ecs2.mResultSet.getString(i, 63);
                A06(c31763EsDA00, ecs2, i);
                c31763EsDA00.A0r = ecs2.mResultSet.getString(i, 53);
                A03(c31763EsDA00, ecs2, i);
                c31763EsDA00.A0E = ecs2.mResultSet.getNullableInteger(i, 57);
                c31763EsDA00.A0G = ecs2.mResultSet.getNullableLong(i, 61);
            } else if (obj instanceof F9B) {
                c31763EsDA00 = A00();
                ECS ecs3 = (ECS) obj;
                A07(c31763EsDA00, ecs3, i);
                A02(c31763EsDA00, ecs3.mResultSet, ecs3, i);
                A05(c31763EsDA00, ecs3, i);
                A04(c31763EsDA00, ecs3, i);
                c31763EsDA00.A0W = ecs3.mResultSet.getString(i, 50);
                c31763EsDA00.A0X = ecs3.mResultSet.getString(i, 63);
                c31763EsDA00.A0Y = ecs3.mResultSet.getString(i, 62);
                A06(c31763EsDA00, ecs3, i);
                A03(c31763EsDA00, ecs3, i);
                c31763EsDA00.A0E = ecs3.mResultSet.getNullableInteger(i, 57);
            }
            String str = c31763EsDA00.A0p;
            Long l = c31763EsDA00.A0H;
            String str2 = c31763EsDA00.A0q;
            String str3 = c31763EsDA00.A0n;
            String str4 = c31763EsDA00.A0i;
            String str5 = c31763EsDA00.A0f;
            String str6 = c31763EsDA00.A0e;
            Long l2 = c31763EsDA00.A0O;
            String str7 = c31763EsDA00.A0h;
            Long l3 = c31763EsDA00.A0J;
            Long l4 = c31763EsDA00.A0K;
            Long l5 = c31763EsDA00.A0S;
            Integer num = c31763EsDA00.A0F;
            int i2 = c31763EsDA00.A02;
            String str8 = c31763EsDA00.A0m;
            Double d = c31763EsDA00.A05;
            String str9 = c31763EsDA00.A0g;
            int i3 = c31763EsDA00.A03;
            boolean z2 = c31763EsDA00.A0s;
            String str10 = c31763EsDA00.A0k;
            String str11 = c31763EsDA00.A0d;
            Long l6 = c31763EsDA00.A0N;
            String str12 = c31763EsDA00.A0c;
            Long l7 = c31763EsDA00.A0M;
            String str13 = c31763EsDA00.A0j;
            String str14 = c31763EsDA00.A0U;
            String str15 = c31763EsDA00.A0Z;
            String str16 = c31763EsDA00.A0b;
            String str17 = c31763EsDA00.A0a;
            String str18 = c31763EsDA00.A0W;
            String str19 = c31763EsDA00.A0X;
            String str20 = c31763EsDA00.A0Y;
            Long l8 = c31763EsDA00.A0I;
            Long l9 = c31763EsDA00.A0R;
            Boolean bool = c31763EsDA00.A04;
            Integer num2 = c31763EsDA00.A09;
            String str21 = c31763EsDA00.A0r;
            Integer num3 = c31763EsDA00.A08;
            String str22 = c31763EsDA00.A0V;
            Integer num4 = c31763EsDA00.A0E;
            Integer num5 = c31763EsDA00.A06;
            Long l10 = c31763EsDA00.A0G;
            Long l11 = c31763EsDA00.A0L;
            C32836Fd3 c32836Fd3 = new C32836Fd3();
            c32836Fd3.A0d = str;
            c32836Fd3.A0A = l;
            c32836Fd3.A0e = str2;
            c32836Fd3.A0c = str3;
            c32836Fd3.A0Y = str4;
            c32836Fd3.A0V = str5;
            c32836Fd3.A0U = str6;
            c32836Fd3.A0H = l2;
            c32836Fd3.A0X = str7;
            c32836Fd3.A0C = l3;
            c32836Fd3.A0D = l4;
            c32836Fd3.A0J = l5;
            c32836Fd3.A08 = num;
            c32836Fd3.A00 = i2;
            c32836Fd3.A0b = str8;
            c32836Fd3.A03 = d;
            c32836Fd3.A0W = str9;
            c32836Fd3.A01 = i3;
            c32836Fd3.A0g = z2;
            c32836Fd3.A0a = str10;
            c32836Fd3.A0T = str11;
            c32836Fd3.A0G = l6;
            c32836Fd3.A0S = str12;
            c32836Fd3.A0F = l7;
            c32836Fd3.A0Z = str13;
            c32836Fd3.A0K = str14;
            c32836Fd3.A0P = str15;
            c32836Fd3.A0R = str16;
            c32836Fd3.A0Q = str17;
            c32836Fd3.A0M = str18;
            c32836Fd3.A0N = str19;
            c32836Fd3.A0O = str20;
            c32836Fd3.A0B = l8;
            c32836Fd3.A0I = l9;
            c32836Fd3.A02 = bool;
            c32836Fd3.A06 = num2;
            c32836Fd3.A0f = str21;
            c32836Fd3.A05 = num3;
            c32836Fd3.A0L = str22;
            c32836Fd3.A07 = num4;
            c32836Fd3.A04 = num5;
            c32836Fd3.A09 = l10;
            c32836Fd3.A0E = l11;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c32836Fd3);
        }
        return C1C4.A01(builder);
    }

    public static void A02(C31763EsD c31763EsD, CQLResultSet cQLResultSet, ECS ecs, int i) {
        c31763EsD.A0Q = Long.valueOf(cQLResultSet.getLong(i, 11));
        c31763EsD.A0J = ecs.mResultSet.getNullableLong(i, 12);
        c31763EsD.A0K = ecs.mResultSet.getNullableLong(i, 13);
        c31763EsD.A0S = ecs.mResultSet.getNullableLong(i, 14);
        c31763EsD.A0T = ecs.mResultSet.getNullableLong(i, 15);
        c31763EsD.A0F = ecs.mResultSet.getNullableInteger(i, 16);
        c31763EsD.A02 = ecs.mResultSet.getInteger(i, 17);
        c31763EsD.A0m = ecs.mResultSet.getString(i, 18);
        c31763EsD.A05 = ecs.mResultSet.getNullableDouble(i, 19);
        c31763EsD.A0g = ecs.mResultSet.getString(i, 20);
        c31763EsD.A03 = ecs.mResultSet.getInteger(i, 21);
        c31763EsD.A0D = ecs.mResultSet.getNullableInteger(i, 22);
        c31763EsD.A0s = ecs.mResultSet.getBoolean(i, 23);
    }

    public static void A03(C31763EsD c31763EsD, ECS ecs, int i) {
        c31763EsD.A08 = ecs.mResultSet.getNullableInteger(i, 55);
        c31763EsD.A0V = ecs.mResultSet.getString(i, 56);
    }

    public static void A04(C31763EsD c31763EsD, ECS ecs, int i) {
        c31763EsD.A07 = ecs.mResultSet.getNullableInteger(i, 35);
        c31763EsD.A0l = ecs.mResultSet.getString(i, 36);
        c31763EsD.A0j = ecs.mResultSet.getString(i, 37);
        c31763EsD.A00 = ecs.mResultSet.getInteger(i, 38);
        c31763EsD.A0P = ecs.mResultSet.getNullableLong(i, 39);
        c31763EsD.A01 = ecs.mResultSet.getInteger(i, 40);
        c31763EsD.A0U = ecs.mResultSet.getString(i, 41);
    }

    public static void A05(C31763EsD c31763EsD, ECS ecs, int i) {
        c31763EsD.A0k = ecs.mResultSet.getString(i, 25);
        c31763EsD.A0d = ecs.mResultSet.getString(i, 26);
        c31763EsD.A0N = ecs.mResultSet.getNullableLong(i, 27);
        c31763EsD.A0A = ecs.mResultSet.getNullableInteger(i, 28);
        c31763EsD.A0C = ecs.mResultSet.getNullableInteger(i, 29);
        c31763EsD.A0B = ecs.mResultSet.getNullableInteger(i, 30);
    }

    public static void A06(C31763EsD c31763EsD, ECS ecs, int i) {
        c31763EsD.A0I = ecs.mResultSet.getNullableLong(i, 42);
        c31763EsD.A0R = ecs.mResultSet.getNullableLong(i, 2);
        c31763EsD.A04 = ecs.mResultSet.getNullableBoolean(i, 51);
        c31763EsD.A09 = ecs.mResultSet.getNullableInteger(i, 52);
    }

    public static void A07(C31763EsD c31763EsD, ECS ecs, int i) {
        c31763EsD.A0p = ecs.mResultSet.getString(i, 0);
        c31763EsD.A0H = ecs.mResultSet.getNullableLong(i, 1);
        c31763EsD.A0o = ecs.mResultSet.getString(i, 3);
        c31763EsD.A0q = ecs.mResultSet.getString(i, 4);
        c31763EsD.A0n = ecs.mResultSet.getString(i, 5);
        c31763EsD.A0i = ecs.mResultSet.getString(i, 6);
        c31763EsD.A0f = ecs.mResultSet.getString(i, 7);
        c31763EsD.A0e = ecs.mResultSet.getString(i, 8);
        c31763EsD.A0O = ecs.mResultSet.getNullableLong(i, 9);
        c31763EsD.A0h = ecs.mResultSet.getString(i, 10);
    }
}
