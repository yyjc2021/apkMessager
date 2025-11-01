package p000X;

import java.util.EnumMap;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pf2 {
    public static EnumMap A00;
    public static EnumMap A01;
    public static final EnumMap A02;
    public static final /* synthetic */ EnumEntries A03;
    public static final /* synthetic */ Pf2[] A04;
    public static final Pf2 A05;
    public static final Pf2 A06;
    public static final Pf2 A07;
    public static final Pf2 A08;
    public static final Pf2 A09;
    public static final Pf2 A0A;
    public static final Pf2 A0B;
    public static final Pf2 A0C;
    public static final Pf2 A0D;
    public static final Pf2 A0E;
    public static final Pf2 A0F;
    public static final Pf2 A0G;
    public static final Pf2 A0H;
    public static final Pf2 A0I;
    public static final Pf2 A0J;
    public static final Pf2 A0K;
    public static final Pf2 A0L;
    public static final Pf2 A0M;
    public static final Pf2 A0N;
    public static final Pf2 A0O;
    public static final Pf2 A0P;
    public static final Pf2 A0Q;
    public static final Pf2 A0R;
    public static final Pf2 A0S;
    public static final Pf2 A0T;
    public static final Pf2 A0U;

    static {
        Pf2 pf2 = new Pf2("DID_ENTER_PREFETCH_QUEUE", 0);
        A0B = pf2;
        Pf2 pf22 = new Pf2("DID_FINISH_ENTER_PREFETCH_QUEUE", 1);
        A0H = pf22;
        Pf2 pf23 = new Pf2("DID_ENTER_PREFETCH_QUEUE_AUDIO", 2);
        A0C = pf23;
        Pf2 pf24 = new Pf2("DID_ENTER_PREFETCH_QUEUE_VIDEO", 3);
        A0D = pf24;
        Pf2 pf25 = new Pf2("DID_FINISH_ENTER_PREFETCH_QUEUE_AUDIO", 4);
        A0I = pf25;
        Pf2 pf26 = new Pf2("DID_FINISH_ENTER_PREFETCH_QUEUE_VIDEO", 5);
        A0J = pf26;
        Pf2 pf27 = new Pf2("DID_EXIT_PREFETCH_QUEUE", 6);
        A0E = pf27;
        Pf2 pf28 = new Pf2("DID_EXIT_PREFETCH_QUEUE_AUDIO", 7);
        A0F = pf28;
        Pf2 pf29 = new Pf2("DID_EXIT_PREFETCH_QUEUE_VIDEO", 8);
        A0G = pf29;
        Pf2 pf210 = new Pf2("DATA_FETCH_ISSUED", 9);
        A08 = pf210;
        Pf2 pf211 = new Pf2("DATA_FETCH_ISSUED_AUDIO", 10);
        A09 = pf211;
        Pf2 pf212 = new Pf2("DATA_FETCH_ISSUED_VIDEO", 11);
        A0A = pf212;
        Pf2 pf213 = new Pf2("DID_INITIATE_CACHE_CHECK", 12);
        A0K = pf213;
        Pf2 pf214 = new Pf2("DID_INITIATE_CACHE_CHECK_AUDIO", 13);
        A0L = pf214;
        Pf2 pf215 = new Pf2("DID_INITIATE_CACHE_CHECK_VIDEO", 14);
        A0M = pf215;
        Pf2 pf216 = new Pf2("DATA_FETCH_COMPLETED", 15);
        A05 = pf216;
        Pf2 pf217 = new Pf2("DATA_FETCH_COMPLETED_AUDIO", 16);
        A06 = pf217;
        Pf2 pf218 = new Pf2("DATA_FETCH_COMPLETED_VIDEO", 17);
        A07 = pf218;
        Pf2 pf219 = new Pf2("SUCCESS", 18);
        A0S = pf219;
        Pf2 pf220 = new Pf2("SUCCESS_DASH_AUDIO", 19);
        A0T = pf220;
        Pf2 pf221 = new Pf2("SUCCESS_DASH_VIDEO", 20);
        A0U = pf221;
        Pf2 pf222 = new Pf2("FAIL", 21);
        A0N = pf222;
        Pf2 pf223 = new Pf2("FAIL_DASH_AUDIO", 22);
        A0O = pf223;
        Pf2 pf224 = new Pf2("FAIL_DASH_VIDEO", 23);
        A0P = pf224;
        Pf2 pf225 = new Pf2("HAS_AUDIO", 24);
        A0Q = pf225;
        Pf2 pf226 = new Pf2("HAS_VIDEO", 25);
        A0R = pf226;
        Pf2[] pf2Arr = {pf2, pf22, pf23, pf24, pf25, pf26, pf27, pf28, pf29, pf210, pf211, pf212, pf213, pf214, pf215, pf216, pf217, pf218, pf219, pf220, pf221, pf222, pf223, pf224, pf225, pf226};
        A04 = pf2Arr;
        A03 = AbstractC269016z.A00(pf2Arr);
        EnumMap enumMap = new EnumMap(Pf2.class);
        A02 = enumMap;
        enumMap.put((EnumMap) pf2, pf2);
        enumMap.put((EnumMap) pf22, pf22);
        enumMap.put((EnumMap) pf27, pf27);
        enumMap.put((EnumMap) pf210, pf210);
        enumMap.put((EnumMap) pf216, pf216);
        enumMap.put((EnumMap) pf213, pf213);
        enumMap.put((EnumMap) pf219, pf219);
        enumMap.put((EnumMap) pf222, pf222);
        EnumMap enumMap2 = new EnumMap(enumMap);
        A00 = enumMap2;
        enumMap2.put((EnumMap) pf2, pf23);
        A00.put((EnumMap) pf22, pf25);
        A00.put((EnumMap) pf27, pf28);
        A00.put((EnumMap) pf210, pf211);
        A00.put((EnumMap) pf216, pf217);
        A00.put((EnumMap) pf213, pf214);
        A00.put((EnumMap) pf219, pf220);
        A00.put((EnumMap) pf222, pf223);
        EnumMap enumMap3 = new EnumMap(enumMap);
        A01 = enumMap3;
        enumMap3.put((EnumMap) pf2, pf24);
        A01.put((EnumMap) pf22, pf26);
        A01.put((EnumMap) pf27, pf29);
        A01.put((EnumMap) pf210, pf212);
        A01.put((EnumMap) pf216, pf218);
        A01.put((EnumMap) pf213, pf215);
        A01.put((EnumMap) pf219, pf221);
        A01.put((EnumMap) pf222, pf224);
    }

    public Pf2(String str, int i) {
    }

    public static Pf2 valueOf(String str) {
        return (Pf2) Enum.valueOf(Pf2.class, str);
    }

    public static Pf2[] values() {
        return (Pf2[]) A04.clone();
    }
}
