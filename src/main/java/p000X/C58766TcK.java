package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.TcK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58766TcK implements InterfaceC55897Rrz, C5Jz {
    public static C58766TcK A0F;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public Context A07;
    public InterfaceC111315Jt A08;
    public TER A09;
    public C111295Jr A0A;
    public ImmutableMap A0B;
    public String A0C;
    public boolean A0D;
    public long A0E;
    public static final ImmutableList A0L = ImmutableList.m415of((Object) 4300000L, (Object) 3200000L, (Object) 2400000L, (Object) 1700000L, (Object) 860000L);
    public static final ImmutableList A0G = ImmutableList.m415of((Object) 1500000L, (Object) 980000L, (Object) 750000L, (Object) 520000L, (Object) 290000L);
    public static final ImmutableList A0H = ImmutableList.m415of((Object) 2000000L, (Object) 1300000L, (Object) 1000000L, (Object) 860000L, (Object) 610000L);
    public static final ImmutableList A0I = ImmutableList.m415of((Object) 2500000L, (Object) 1700000L, (Object) 1200000L, (Object) 970000L, (Object) 680000L);
    public static final ImmutableList A0J = ImmutableList.m415of((Object) 4700000L, (Object) 2800000L, (Object) 2100000L, (Object) 1700000L, (Object) 980000L);
    public static final ImmutableList A0K = ImmutableList.m415of((Object) 2700000L, (Object) 2000000L, (Object) 1600000L, (Object) 1300000L, (Object) 1000000L);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:143:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x093e  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0a23  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0a90  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0acc  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0b17  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0b47  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0b65  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A00(C58766TcK c58766TcK, int i) {
        String str;
        int[] iArr;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        long jA08;
        ImmutableMap immutableMap = c58766TcK.A0B;
        Number numberValueOf = (Number) immutableMap.get(Integer.valueOf(i));
        if (numberValueOf != null) {
            if (numberValueOf.longValue() == -9223372036854775807L) {
                String str36 = c58766TcK.A0C;
                if (str36 == null) {
                    str36 = "";
                }
                switch (str36.hashCode()) {
                    case 2083:
                        str = "AD";
                        if (!str36.equals(str)) {
                            iArr = new int[]{1, 2, 0, 0, 2, 2};
                            break;
                        } else {
                            iArr = new int[]{2, 2, 2, 2, 2, 2};
                            break;
                        }
                    case 2084:
                        if (str36.equals("AE")) {
                            iArr = new int[]{1, 4, 2, 3, 4, 1};
                            break;
                        }
                        break;
                    case 2085:
                        str2 = "AF";
                        if (!str36.equals(str2)) {
                            iArr = new int[]{4, 4, 3, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2086:
                        str3 = "AG";
                        if (!str36.equals(str3)) {
                            iArr = new int[]{2, 4, 3, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2088:
                        str = "AI";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2091:
                        if (str36.equals("AL")) {
                            iArr = new int[]{1, 1, 1, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2092:
                        str4 = "AM";
                        if (!str36.equals(str4)) {
                            iArr = new int[]{2, 3, 2, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2094:
                        if (str36.equals("AO")) {
                            iArr = new int[]{3, 4, 4, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2096:
                        str5 = "AQ";
                        if (str36.equals(str5)) {
                            iArr = new int[]{4, 2, 2, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2097:
                        if (str36.equals("AR")) {
                            iArr = new int[]{2, 2, 2, 2, 1, 2};
                            break;
                        }
                        break;
                    case 2098:
                        if (str36.equals("AS")) {
                            iArr = new int[]{2, 2, 3, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2099:
                        str6 = "AT";
                        if (str36.equals(str6)) {
                            iArr = new int[]{0, 0, 0, 0, 0, 2};
                            break;
                        }
                        break;
                    case 2100:
                        if (str36.equals("AU")) {
                            iArr = new int[]{0, 3, 1, 1, 3, 0};
                            break;
                        }
                        break;
                    case 2102:
                        if (str36.equals("AW")) {
                            iArr = new int[]{2, 2, 3, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2103:
                        str7 = "AX";
                        if (str36.equals(str7)) {
                            iArr = new int[]{0, 2, 2, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2105:
                        str8 = "AZ";
                        if (!str36.equals(str8)) {
                            iArr = new int[]{4, 2, 3, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2111:
                        str9 = "BA";
                        if (str36.equals(str9)) {
                            iArr = new int[]{1, 1, 1, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2112:
                        str = "BB";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2114:
                        if (str36.equals("BD")) {
                            iArr = new int[]{2, 1, 3, 2, 4, 2};
                            break;
                        }
                        break;
                    case 2115:
                        if (str36.equals("BE")) {
                            iArr = new int[]{0, 0, 1, 0, 1, 2};
                            break;
                        }
                        break;
                    case 2116:
                        str10 = "BF";
                        if (!str36.equals(str10)) {
                            iArr = new int[]{4, 3, 4, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2117:
                        str11 = "BG";
                        if (str36.equals(str11)) {
                            iArr = new int[]{0, 0, 0, 0, 1, 2};
                            break;
                        }
                        break;
                    case 2118:
                        if (str36.equals("BH")) {
                            iArr = new int[]{1, 3, 1, 3, 4, 2};
                            break;
                        }
                        break;
                    case 2119:
                        str12 = "BI";
                        if (!str36.equals(str12)) {
                            iArr = new int[]{4, 4, 4, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2120:
                        if (str36.equals("BJ")) {
                            iArr = new int[]{4, 4, 2, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2122:
                        str13 = "BL";
                        if (str36.equals(str13)) {
                            iArr = new int[]{1, 2, 2, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2123:
                        if (str36.equals("BM")) {
                            iArr = new int[]{0, 2, 0, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2124:
                        if (str36.equals("BN")) {
                            iArr = new int[]{3, 2, 0, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2125:
                        if (str36.equals("BO")) {
                            iArr = new int[]{1, 2, 4, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2127:
                        str = "BQ";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2128:
                        if (str36.equals("BR")) {
                            iArr = new int[]{1, 1, 1, 1, 2, 4};
                            break;
                        }
                        break;
                    case 2129:
                        if (str36.equals("BS")) {
                            iArr = new int[]{3, 2, 1, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2130:
                        if (str36.equals("BT")) {
                            iArr = new int[]{3, 1, 2, 2, 3, 2};
                            break;
                        }
                        break;
                    case 2133:
                        if (str36.equals("BW")) {
                            iArr = new int[]{3, 2, 1, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2135:
                        if (str36.equals("BY")) {
                            iArr = new int[]{1, 2, 3, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2136:
                        str14 = "BZ";
                        if (!str36.equals(str14)) {
                            iArr = new int[]{2, 2, 2, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2142:
                        str15 = "CA";
                        if (!str36.equals(str15)) {
                            iArr = new int[]{0, 2, 1, 2, 3, 3};
                            break;
                        }
                        break;
                    case 2145:
                        str16 = "CD";
                        if (!str36.equals(str16)) {
                            iArr = new int[]{3, 3, 2, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2147:
                        if (str36.equals("CF")) {
                            iArr = new int[]{4, 2, 4, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2148:
                        str17 = "CG";
                        if (str36.equals(str17)) {
                            iArr = new int[]{3, 4, 3, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2149:
                        if (str36.equals("CH")) {
                            iArr = new int[]{0, 1, 0, 0, 0, 2};
                            break;
                        }
                        break;
                    case 2150:
                        str3 = "CI";
                        if (!str36.equals(str3)) {
                        }
                        break;
                    case 2152:
                        str14 = "CK";
                        if (!str36.equals(str14)) {
                        }
                        break;
                    case 2153:
                        str18 = "CL";
                        if (!str36.equals(str18)) {
                            iArr = new int[]{0, 1, 2, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2154:
                        str19 = "CM";
                        if (!str36.equals(str19)) {
                            iArr = new int[]{4, 3, 3, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2155:
                        if (str36.equals("CN")) {
                            iArr = new int[]{2, 0, 1, 1, 3, 1};
                            break;
                        }
                        break;
                    case 2156:
                        if (str36.equals("CO")) {
                            iArr = new int[]{2, 3, 3, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2159:
                        str20 = "CR";
                        if (!str36.equals(str20)) {
                            iArr = new int[]{2, 4, 4, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2162:
                        str21 = "CU";
                        if (!str36.equals(str21)) {
                            iArr = new int[]{4, 2, 4, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2163:
                        if (str36.equals("CV")) {
                            iArr = new int[]{2, 3, 0, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2164:
                        str = "CW";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2165:
                        str7 = "CX";
                        if (str36.equals(str7)) {
                        }
                        break;
                    case 2166:
                        if (str36.equals("CY")) {
                            iArr = new int[]{1, 0, 1, 0, 0, 2};
                            break;
                        }
                        break;
                    case 2167:
                        if (str36.equals("CZ")) {
                            iArr = new int[]{0, 0, 2, 0, 1, 2};
                            break;
                        }
                        break;
                    case 2177:
                        if (str36.equals("DE")) {
                            iArr = new int[]{0, 1, 4, 2, 2, 1};
                            break;
                        }
                        break;
                    case 2182:
                        str8 = "DJ";
                        if (!str36.equals(str8)) {
                        }
                        break;
                    case 2183:
                        if (str36.equals("DK")) {
                            iArr = new int[]{0, 0, 2, 0, 0, 2};
                            break;
                        }
                        break;
                    case 2185:
                        str = "DM";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2187:
                        str22 = "DO";
                        if (!str36.equals(str22)) {
                            iArr = new int[]{3, 4, 4, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2198:
                        str23 = "DZ";
                        if (!str36.equals(str23)) {
                            iArr = new int[]{3, 3, 4, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2206:
                        if (str36.equals("EC")) {
                            iArr = new int[]{1, 3, 2, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2208:
                        str6 = "EE";
                        if (str36.equals(str6)) {
                        }
                        break;
                    case 2210:
                        str17 = "EG";
                        if (str36.equals(str17)) {
                        }
                        break;
                    case 2221:
                        str5 = "ER";
                        if (str36.equals(str5)) {
                        }
                        break;
                    case 2222:
                        if (str36.equals("ES")) {
                            iArr = new int[]{0, 0, 0, 0, 1, 0};
                            break;
                        }
                        break;
                    case 2223:
                        if (str36.equals("ET")) {
                            iArr = new int[]{4, 3, 4, 4, 4, 2};
                            break;
                        }
                        break;
                    case 2243:
                        if (str36.equals("FI")) {
                            iArr = new int[]{0, 0, 0, 1, 0, 2};
                            break;
                        }
                        break;
                    case 2244:
                        if (str36.equals("FJ")) {
                            iArr = new int[]{3, 2, 2, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2245:
                        str24 = "FK";
                        if (str36.equals(str24)) {
                            iArr = new int[]{3, 2, 2, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2247:
                        if (str36.equals("FM")) {
                            iArr = new int[]{4, 2, 4, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2249:
                        if (str36.equals("FO")) {
                            iArr = new int[]{0, 2, 2, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2252:
                        if (str36.equals("FR")) {
                            iArr = new int[]{1, 1, 1, 1, 0, 2};
                            break;
                        }
                        break;
                    case 2266:
                        if (str36.equals("GA")) {
                            iArr = new int[]{3, 4, 0, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2267:
                        if (str36.equals("GB")) {
                            iArr = new int[]{1, 1, 3, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2269:
                        if (str36.equals("GD")) {
                            iArr = new int[]{2, 2, 0, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2270:
                        if (str36.equals("GE")) {
                            iArr = new int[]{1, 1, 0, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2271:
                        if (str36.equals("GF")) {
                            iArr = new int[]{3, 2, 3, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2272:
                        if (str36.equals("GG")) {
                            iArr = new int[]{0, 2, 1, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2273:
                        if (str36.equals("GH")) {
                            iArr = new int[]{3, 3, 3, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2274:
                        str25 = "GI";
                        if (str36.equals(str25)) {
                            iArr = new int[]{0, 2, 0, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2277:
                        str26 = "GL";
                        if (!str36.equals(str26)) {
                            iArr = new int[]{1, 2, 2, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2278:
                        str27 = "GM";
                        if (!str36.equals(str27)) {
                            iArr = new int[]{4, 3, 2, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2279:
                        if (str36.equals("GN")) {
                            iArr = new int[]{3, 4, 4, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2281:
                        if (str36.equals("GP")) {
                            iArr = new int[]{2, 1, 1, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2282:
                        str12 = "GQ";
                        if (!str36.equals(str12)) {
                        }
                        break;
                    case 2283:
                        if (str36.equals("GR")) {
                            iArr = new int[]{1, 0, 0, 0, 1, 2};
                            break;
                        }
                        break;
                    case 2285:
                        if (str36.equals("GT")) {
                            iArr = new int[]{2, 1, 2, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2286:
                        if (str36.equals("GU")) {
                            iArr = new int[]{2, 2, 4, 3, 3, 2};
                            break;
                        }
                        break;
                    case 2288:
                        if (str36.equals("GW")) {
                            iArr = new int[]{4, 4, 1, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2290:
                        if (str36.equals("GY")) {
                            iArr = new int[]{3, 1, 1, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2307:
                        if (str36.equals("HK")) {
                            iArr = new int[]{0, 1, 0, 1, 1, 0};
                            break;
                        }
                        break;
                    case 2314:
                        str28 = "HR";
                        if (!str36.equals(str28)) {
                            iArr = new int[]{1, 0, 0, 0, 0, 2};
                            break;
                        }
                        break;
                    case 2316:
                        str12 = "HT";
                        if (!str36.equals(str12)) {
                        }
                        break;
                    case 2317:
                        str6 = "HU";
                        if (str36.equals(str6)) {
                        }
                        break;
                    case 2331:
                        if (str36.equals("ID")) {
                            iArr = new int[]{3, 1, 3, 3, 2, 4};
                            break;
                        }
                        break;
                    case 2332:
                        if (str36.equals("IE")) {
                            iArr = new int[]{1, 1, 1, 1, 1, 2};
                            break;
                        }
                        break;
                    case 2339:
                        if (str36.equals("IL")) {
                            iArr = new int[]{1, 2, 2, 3, 4, 2};
                            break;
                        }
                        break;
                    case 2340:
                        str25 = "IM";
                        if (str36.equals(str25)) {
                        }
                        break;
                    case 2341:
                        if (str36.equals("IN")) {
                            iArr = new int[]{1, 1, 3, 2, 2, 3};
                            break;
                        }
                        break;
                    case 2342:
                        if (str36.equals("IO")) {
                            iArr = new int[]{3, 2, 2, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2344:
                        if (str36.equals("IQ")) {
                            iArr = new int[]{3, 2, 3, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2345:
                        if (str36.equals("IR")) {
                            iArr = new int[]{4, 2, 3, 3, 4, 3};
                            break;
                        }
                        break;
                    case 2346:
                        str6 = "IS";
                        if (str36.equals(str6)) {
                        }
                        break;
                    case 2347:
                        if (str36.equals("IT")) {
                            iArr = new int[]{0, 1, 1, 2, 1, 2};
                            break;
                        }
                        break;
                    case 2363:
                        str25 = "JE";
                        if (str36.equals(str25)) {
                        }
                        break;
                    case 2371:
                        if (str36.equals("JM")) {
                            iArr = new int[]{2, 4, 3, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2373:
                        str9 = "JO";
                        if (str36.equals(str9)) {
                        }
                        break;
                    case 2374:
                        if (str36.equals("JP")) {
                            iArr = new int[]{0, 3, 2, 3, 4, 2};
                            break;
                        }
                        break;
                    case 2394:
                        if (str36.equals("KE")) {
                            iArr = new int[]{3, 2, 1, 1, 1, 2};
                            break;
                        }
                        break;
                    case 2396:
                        if (str36.equals("KG")) {
                            iArr = new int[]{2, 1, 1, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2397:
                        if (str36.equals("KH")) {
                            iArr = new int[]{1, 0, 4, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2398:
                        str21 = "KI";
                        if (!str36.equals(str21)) {
                        }
                        break;
                    case 2402:
                        str29 = "KM";
                        if (!str36.equals(str29)) {
                            iArr = new int[]{4, 3, 3, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2403:
                        str = "KN";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2407:
                        if (str36.equals("KR")) {
                            iArr = new int[]{0, 2, 2, 4, 4, 4};
                            break;
                        }
                        break;
                    case 2412:
                        str28 = "KW";
                        if (!str36.equals(str28)) {
                        }
                        break;
                    case 2414:
                        str = "KY";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2415:
                        if (str36.equals("KZ")) {
                            iArr = new int[]{2, 1, 2, 2, 3, 2};
                            break;
                        }
                        break;
                    case 2421:
                        if (str36.equals("LA")) {
                            iArr = new int[]{1, 2, 1, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2422:
                        if (str36.equals("LB")) {
                            iArr = new int[]{3, 1, 1, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2423:
                        if (str36.equals("LC")) {
                            iArr = new int[]{2, 2, 1, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2429:
                        str7 = "LI";
                        if (str36.equals(str7)) {
                        }
                        break;
                    case 2431:
                        str30 = "LK";
                        if (!str36.equals(str30)) {
                            iArr = new int[]{3, 2, 3, 3, 4, 2};
                            break;
                        }
                        break;
                    case 2438:
                        str22 = "LR";
                        if (!str36.equals(str22)) {
                        }
                        break;
                    case 2439:
                        str31 = "LS";
                        if (!str36.equals(str31)) {
                            iArr = new int[]{4, 3, 3, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2440:
                        if (str36.equals("LT")) {
                            iArr = new int[]{0, 1, 0, 1, 0, 2};
                            break;
                        }
                        break;
                    case 2441:
                        if (str36.equals("LU")) {
                            iArr = new int[]{4, 0, 3, 2, 1, 3};
                            break;
                        }
                        break;
                    case 2442:
                        str6 = "LV";
                        if (str36.equals(str6)) {
                        }
                        break;
                    case 2445:
                        str8 = "LY";
                        if (!str36.equals(str8)) {
                        }
                        break;
                    case 2452:
                        if (str36.equals("MA")) {
                            iArr = new int[]{3, 3, 1, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2454:
                        str26 = "MC";
                        if (!str36.equals(str26)) {
                        }
                        break;
                    case 2455:
                        if (str36.equals("MD")) {
                            iArr = new int[]{1, 0, 0, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2456:
                        if (str36.equals("ME")) {
                            iArr = new int[]{2, 0, 0, 1, 3, 2};
                            break;
                        }
                        break;
                    case 2457:
                        if (str36.equals("MF")) {
                            iArr = new int[]{1, 2, 2, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2458:
                        str17 = "MG";
                        if (str36.equals(str17)) {
                        }
                        break;
                    case 2459:
                        str32 = "MH";
                        if (!str36.equals(str32)) {
                            iArr = new int[]{4, 2, 2, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2462:
                        if (str36.equals("MK")) {
                            iArr = new int[]{1, 0, 0, 1, 3, 2};
                            break;
                        }
                        break;
                    case 2463:
                        str16 = "ML";
                        if (!str36.equals(str16)) {
                        }
                        break;
                    case 2464:
                        str30 = "MM";
                        if (!str36.equals(str30)) {
                        }
                        break;
                    case 2465:
                        if (str36.equals("MN")) {
                            iArr = new int[]{2, 0, 2, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2466:
                        if (str36.equals("MO")) {
                            iArr = new int[]{0, 2, 4, 4, 3, 1};
                            break;
                        }
                        break;
                    case 2467:
                        str13 = "MP";
                        if (str36.equals(str13)) {
                        }
                        break;
                    case 2468:
                        if (str36.equals("MQ")) {
                            iArr = new int[]{2, 1, 2, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2469:
                        str19 = "MR";
                        if (!str36.equals(str19)) {
                        }
                        break;
                    case 2470:
                        str7 = "MS";
                        if (str36.equals(str7)) {
                        }
                        break;
                    case 2471:
                        str6 = "MT";
                        if (str36.equals(str6)) {
                        }
                        break;
                    case 2472:
                        if (str36.equals("MU")) {
                            iArr = new int[]{3, 1, 0, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2473:
                        if (str36.equals("MV")) {
                            iArr = new int[]{3, 2, 1, 3, 4, 2};
                            break;
                        }
                        break;
                    case 2474:
                        if (str36.equals("MW")) {
                            iArr = new int[]{3, 2, 2, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2475:
                        if (str36.equals("MX")) {
                            iArr = new int[]{2, 4, 4, 4, 3, 2};
                            break;
                        }
                        break;
                    case 2476:
                        if (str36.equals("MY")) {
                            iArr = new int[]{1, 0, 4, 1, 1, 0};
                            break;
                        }
                        break;
                    case 2477:
                        str33 = "MZ";
                        if (!str36.equals(str33)) {
                            iArr = new int[]{3, 1, 2, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2483:
                        if (str36.equals("NA")) {
                            iArr = new int[]{3, 4, 3, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2485:
                        str34 = "NC";
                        if (!str36.equals(str34)) {
                            iArr = new int[]{2, 3, 3, 4, 2, 2};
                            break;
                        }
                        break;
                    case 2487:
                        str12 = "NE";
                        if (!str36.equals(str12)) {
                        }
                        break;
                    case 2488:
                        str24 = "NF";
                        if (str36.equals(str24)) {
                        }
                        break;
                    case 2489:
                        if (str36.equals("NG")) {
                            iArr = new int[]{3, 4, 2, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2491:
                        str20 = "NI";
                        if (!str36.equals(str20)) {
                        }
                        break;
                    case 2494:
                        if (str36.equals("NL")) {
                            iArr = new int[]{2, 1, 4, 3, 0, 4};
                            break;
                        }
                        break;
                    case 2497:
                        if (str36.equals("NO")) {
                            iArr = new int[]{0, 0, 3, 0, 0, 2};
                            break;
                        }
                        break;
                    case 2498:
                        if (str36.equals("NP")) {
                            iArr = new int[]{2, 2, 4, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2500:
                        str21 = "NR";
                        if (!str36.equals(str21)) {
                        }
                        break;
                    case 2503:
                        str5 = "NU";
                        if (str36.equals(str5)) {
                        }
                        break;
                    case 2508:
                        if (str36.equals("NZ")) {
                            iArr = new int[]{0, 0, 1, 2, 4, 2};
                            break;
                        }
                        break;
                    case 2526:
                        if (str36.equals("OM")) {
                            iArr = new int[]{2, 3, 1, 2, 4, 2};
                            break;
                        }
                        break;
                    case 2545:
                        str4 = "PA";
                        if (!str36.equals(str4)) {
                        }
                        break;
                    case 2549:
                        if (str36.equals("PE")) {
                            iArr = new int[]{1, 2, 4, 4, 3, 2};
                            break;
                        }
                        break;
                    case 2550:
                        if (str36.equals("PF")) {
                            iArr = new int[]{2, 2, 3, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2551:
                        str31 = "PG";
                        if (!str36.equals(str31)) {
                        }
                        break;
                    case 2552:
                        if (str36.equals("PH")) {
                            iArr = new int[]{2, 1, 2, 3, 2, 1};
                            break;
                        }
                        break;
                    case 2555:
                        if (str36.equals("PK")) {
                            iArr = new int[]{3, 3, 3, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2556:
                        if (str36.equals("PL")) {
                            iArr = new int[]{1, 0, 2, 2, 4, 4};
                            break;
                        }
                        break;
                    case 2557:
                        str7 = "PM";
                        if (str36.equals(str7)) {
                        }
                        break;
                    case 2562:
                        if (str36.equals("PR")) {
                            iArr = new int[]{2, 0, 2, 1, 2, 0};
                            break;
                        }
                        break;
                    case 2563:
                        if (str36.equals("PS")) {
                            iArr = new int[]{3, 4, 1, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2564:
                        str11 = "PT";
                        if (str36.equals(str11)) {
                        }
                        break;
                    case 2567:
                        if (str36.equals("PW")) {
                            iArr = new int[]{2, 2, 4, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2569:
                        str13 = "PY";
                        if (str36.equals(str13)) {
                        }
                        break;
                    case 2576:
                        if (str36.equals("QA")) {
                            iArr = new int[]{1, 4, 4, 4, 4, 2};
                            break;
                        }
                        break;
                    case 2611:
                        if (str36.equals("RE")) {
                            iArr = new int[]{0, 3, 2, 3, 1, 2};
                            break;
                        }
                        break;
                    case 2621:
                        if (str36.equals("RO")) {
                            iArr = new int[]{0, 0, 1, 1, 3, 2};
                            break;
                        }
                        break;
                    case 2625:
                        if (str36.equals("RS")) {
                            iArr = new int[]{1, 0, 0, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2627:
                        if (str36.equals("RU")) {
                            iArr = new int[]{1, 0, 0, 1, 3, 3};
                            break;
                        }
                        break;
                    case 2629:
                        if (str36.equals("RW")) {
                            iArr = new int[]{3, 3, 2, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2638:
                        if (str36.equals("SA")) {
                            iArr = new int[]{3, 1, 1, 2, 2, 0};
                            break;
                        }
                        break;
                    case 2639:
                        str35 = "SB";
                        if (!str36.equals(str35)) {
                            iArr = new int[]{4, 2, 4, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2640:
                        str5 = "SC";
                        if (str36.equals(str5)) {
                        }
                        break;
                    case 2641:
                        str10 = "SD";
                        if (!str36.equals(str10)) {
                        }
                        break;
                    case 2642:
                        str6 = "SE";
                        if (str36.equals(str6)) {
                        }
                        break;
                    case 2644:
                        if (str36.equals("SG")) {
                            iArr = new int[]{2, 3, 3, 3, 1, 1};
                            break;
                        }
                        break;
                    case 2645:
                        str5 = "SH";
                        if (str36.equals(str5)) {
                        }
                        break;
                    case 2646:
                        str11 = "SI";
                        if (str36.equals(str11)) {
                        }
                        break;
                    case 2647:
                        str24 = "SJ";
                        if (str36.equals(str24)) {
                        }
                        break;
                    case 2648:
                        if (str36.equals("SK")) {
                            iArr = new int[]{0, 1, 1, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2649:
                        str8 = "SL";
                        if (!str36.equals(str8)) {
                        }
                        break;
                    case 2650:
                        str7 = "SM";
                        if (str36.equals(str7)) {
                        }
                        break;
                    case 2651:
                        if (str36.equals("SN")) {
                            iArr = new int[]{4, 4, 3, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2652:
                        if (str36.equals("SO")) {
                            iArr = new int[]{2, 2, 3, 4, 4, 2};
                            break;
                        }
                        break;
                    case 2655:
                        if (str36.equals("SR")) {
                            iArr = new int[]{2, 4, 4, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2656:
                        str27 = "SS";
                        if (!str36.equals(str27)) {
                        }
                        break;
                    case 2657:
                        if (str36.equals("ST")) {
                            iArr = new int[]{2, 2, 1, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2659:
                        if (str36.equals("SV")) {
                            iArr = new int[]{2, 3, 2, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2661:
                        str = "SX";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2662:
                        str10 = "SY";
                        if (!str36.equals(str10)) {
                        }
                        break;
                    case 2663:
                        str2 = "SZ";
                        if (!str36.equals(str2)) {
                        }
                        break;
                    case 2671:
                        if (str36.equals("TC")) {
                            iArr = new int[]{3, 2, 1, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2672:
                        str10 = "TD";
                        if (!str36.equals(str10)) {
                        }
                        break;
                    case 2675:
                        if (str36.equals("TG")) {
                            iArr = new int[]{3, 4, 1, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2676:
                        str18 = "TH";
                        if (!str36.equals(str18)) {
                        }
                        break;
                    case 2678:
                        str23 = "TJ";
                        if (!str36.equals(str23)) {
                        }
                        break;
                    case 2680:
                        str21 = "TL";
                        if (!str36.equals(str21)) {
                        }
                        break;
                    case 2681:
                        str32 = "TM";
                        if (!str36.equals(str32)) {
                        }
                        break;
                    case 2682:
                        if (str36.equals("TN")) {
                            iArr = new int[]{3, 1, 1, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2683:
                        if (str36.equals("TO")) {
                            iArr = new int[]{3, 2, 4, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2686:
                        str9 = "TR";
                        if (str36.equals(str9)) {
                        }
                        break;
                    case 2688:
                        if (str36.equals("TT")) {
                            iArr = new int[]{2, 4, 1, 0, 2, 2};
                            break;
                        }
                        break;
                    case 2690:
                        str32 = "TV";
                        if (!str36.equals(str32)) {
                        }
                        break;
                    case 2691:
                        if (str36.equals("TW")) {
                            iArr = new int[]{0, 0, 0, 0, 0, 0};
                            break;
                        }
                        break;
                    case 2694:
                        if (str36.equals("TZ")) {
                            iArr = new int[]{3, 4, 2, 1, 3, 2};
                            break;
                        }
                        break;
                    case 2700:
                        str15 = "UA";
                        if (!str36.equals(str15)) {
                        }
                        break;
                    case 2706:
                        if (str36.equals("UG")) {
                            iArr = new int[]{3, 3, 2, 3, 4, 2};
                            break;
                        }
                        break;
                    case 2718:
                        if (str36.equals("US")) {
                            iArr = new int[]{2, 2, 4, 1, 3, 1};
                            break;
                        }
                        break;
                    case 2724:
                        if (str36.equals("UY")) {
                            iArr = new int[]{2, 1, 1, 2, 1, 2};
                            break;
                        }
                        break;
                    case 2725:
                        if (str36.equals("UZ")) {
                            iArr = new int[]{1, 2, 3, 4, 3, 2};
                            break;
                        }
                        break;
                    case 2731:
                        str7 = "VA";
                        if (str36.equals(str7)) {
                        }
                        break;
                    case 2733:
                        str = "VC";
                        if (!str36.equals(str)) {
                        }
                        break;
                    case 2735:
                        str12 = "VE";
                        if (!str36.equals(str12)) {
                        }
                        break;
                    case 2737:
                        if (str36.equals("VG")) {
                            iArr = new int[]{2, 2, 1, 1, 2, 4};
                            break;
                        }
                        break;
                    case 2739:
                        if (str36.equals("VI")) {
                            iArr = new int[]{0, 2, 1, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2744:
                        if (str36.equals("VN")) {
                            iArr = new int[]{0, 0, 1, 2, 2, 2};
                            break;
                        }
                        break;
                    case 2751:
                        str29 = "VU";
                        if (!str36.equals(str29)) {
                        }
                        break;
                    case 2767:
                        str32 = "WF";
                        if (!str36.equals(str32)) {
                        }
                        break;
                    case 2780:
                        str33 = "WS";
                        if (!str36.equals(str33)) {
                        }
                        break;
                    case 2803:
                        if (str36.equals("XK")) {
                            iArr = new int[]{1, 2, 1, 1, 2, 2};
                            break;
                        }
                        break;
                    case 2828:
                        str12 = "YE";
                        if (!str36.equals(str12)) {
                        }
                        break;
                    case 2843:
                        str34 = "YT";
                        if (!str36.equals(str34)) {
                        }
                        break;
                    case 2855:
                        if (str36.equals("ZA")) {
                            iArr = new int[]{2, 4, 2, 1, 1, 2};
                            break;
                        }
                        break;
                    case 2867:
                        if (str36.equals("ZM")) {
                            iArr = new int[]{4, 4, 4, 3, 2, 2};
                            break;
                        }
                        break;
                    case 2877:
                        str35 = "ZW";
                        if (!str36.equals(str35)) {
                        }
                        break;
                }
                if (i == 2) {
                    jA08 = ECI.A08(A0L, iArr[0]);
                    numberValueOf = Long.valueOf(jA08);
                } else {
                    if (i == 3) {
                        jA08 = ECI.A08(A0G, iArr[1]);
                    } else if (i == 4) {
                        jA08 = ECI.A08(A0H, iArr[2]);
                    } else if (i == 5) {
                        jA08 = ECI.A08(A0I, iArr[3]);
                    } else if (i != 7) {
                        jA08 = i != 9 ? i != 10 ? 1000000L : ECI.A08(A0J, iArr[4]) : ECI.A08(A0K, iArr[5]);
                    }
                    numberValueOf = Long.valueOf(jA08);
                }
            }
            return numberValueOf.longValue();
        }
        numberValueOf = (Number) immutableMap.get(AbstractC93734aB.A10());
        if (numberValueOf == null) {
            numberValueOf = 1000000L;
        }
        return numberValueOf.longValue();
    }

    public static void A01(C58766TcK c58766TcK, final int i, final long j, final long j2) {
        if (i == 0 && j == 0 && j2 == c58766TcK.A0E) {
            return;
        }
        c58766TcK.A0E = j2;
        Iterator it = c58766TcK.A09.A00.iterator();
        while (it.hasNext()) {
            final Sg5 sg5 = (Sg5) it.next();
            if (!sg5.A02) {
                sg5.A00.post(new Runnable() { // from class: X.Tw8
                    public static final String __redex_internal_original_name = "BandwidthMeter$EventListener$EventDispatcher$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Sg5 sg52 = sg5;
                        int i2 = i;
                        sg52.A01.Br3(j, i2);
                    }
                });
            }
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public synchronized void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
        if (z) {
            if ((c6ob.A00 & 8) != 8) {
                this.A03 += i;
            }
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public synchronized void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        if (z) {
            if ((c6ob.A00 & 8) != 8) {
                AbstractC116205dI.A06(C18O.A1T(this.A01));
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int i = (int) (jElapsedRealtime - this.A04);
                this.A06 += i;
                long j = this.A05;
                long j2 = this.A03;
                this.A05 = j + j2;
                if (i > 0) {
                    C111295Jr c111295Jr = this.A0A;
                    c111295Jr.A01((int) Math.sqrt(j2), (j2 * 8000.0f) / i);
                    if (this.A06 >= 2000 || this.A05 >= 524288) {
                        this.A02 = (long) c111295Jr.A00();
                    }
                    A01(this, i, this.A03, this.A02);
                    this.A04 = jElapsedRealtime;
                    this.A03 = 0L;
                }
                this.A01--;
            }
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC55897Rrz
    public synchronized void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        if (z) {
            if ((c6ob.A00 & 8) != 8) {
                int i = this.A01;
                if (i == 0) {
                    this.A04 = SystemClock.elapsedRealtime();
                }
                this.A01 = i + 1;
            }
        }
    }

    @Override // p000X.C5Jz
    public void addEventListener(Handler handler, InterfaceC161807hi interfaceC161807hi) {
        AbstractC116205dI.A01(handler);
        AbstractC116205dI.A01(interfaceC161807hi);
        TER ter = this.A09;
        AbstractC116205dI.A01(handler);
        AbstractC116205dI.A01(interfaceC161807hi);
        ter.A00(interfaceC161807hi);
        CopyOnWriteArrayList copyOnWriteArrayList = ter.A00;
        Sg5 sg5 = new Sg5();
        sg5.A00 = handler;
        sg5.A01 = interfaceC161807hi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        copyOnWriteArrayList.add(sg5);
    }

    @Override // p000X.C5Jz
    public synchronized long getBitrateEstimate() {
        return this.A02;
    }

    @Override // p000X.C5Jz
    public InterfaceC55897Rrz getTransferListener() {
        return this;
    }

    @Override // p000X.C5Jz
    public void removeEventListener(InterfaceC161807hi interfaceC161807hi) {
        this.A09.A00(interfaceC161807hi);
    }
}
