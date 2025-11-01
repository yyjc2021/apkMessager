package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5WE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C5WE[] A01;
    public static final C5WE A02;
    public static final C5WE A03;
    public static final C5WE A04;
    public static final C5WE A05;
    public static final C5WE A06;
    public static final C5WE A07;
    public static final C5WE A08;
    public static final C5WE A09;
    public static final C5WE A0A;
    public static final C5WE A0B;
    public static final C5WE A0C;
    public static final C5WE A0D;
    public static final C5WE A0E;
    public static final C5WE A0F;

    static {
        C5WE c5we = new C5WE("ALLOW", 0);
        A02 = c5we;
        C5WE c5we2 = new C5WE("DEFAULT_PURPOSES_OPERATIONAL", 1);
        A03 = c5we2;
        C5WE c5we3 = new C5WE("INFRASTRUCTURE_ANALYTICS", 2);
        A04 = c5we3;
        C5WE c5we4 = new C5WE("MESSAGE_CONTENT_DATA_TYPE", 3);
        A05 = c5we4;
        C5WE c5we5 = new C5WE("MESSAGING_ARMADILLO_METADATA", 4);
        A06 = c5we5;
        C5WE c5we6 = new C5WE("MESSAGING_CONTENT", 5);
        A07 = c5we6;
        C5WE c5we7 = new C5WE("MESSAGING_TRAFFIC_METADATA", 6);
        A08 = c5we7;
        C5WE c5we8 = new C5WE("MOBILE_ACCESS_TOKEN", 7);
        A09 = c5we8;
        C5WE c5we9 = new C5WE("MOBILE_FAMILY_ACCOUNTING", 8);
        A0A = c5we9;
        C5WE c5we10 = new C5WE("MOBILE_LOCATION", 9);
        A0B = c5we10;
        C5WE c5we11 = new C5WE("MOBILE_MESSAGING_CONTENT_DEBUGGING", 10);
        A0C = c5we11;
        C5WE c5we12 = new C5WE("MOBILE_MESSAGING_CONTENT_E2EE", 11);
        A0D = c5we12;
        C5WE c5we13 = new C5WE("MOBILE_MESSAGING_CONTENT_OPEN", 12);
        A0E = c5we13;
        C5WE c5we14 = new C5WE("SENSITIVE_DATA_NO_ADS", 13);
        A0F = c5we14;
        C5WE[] c5weArr = {c5we, c5we2, c5we3, c5we4, c5we5, c5we6, c5we7, c5we8, c5we9, c5we10, c5we11, c5we12, c5we13, c5we14};
        A01 = c5weArr;
        A00 = AbstractC269016z.A00(c5weArr);
    }

    public C5WE(String str, int i) {
    }

    public static C5WE valueOf(String str) {
        return (C5WE) Enum.valueOf(C5WE.class, str);
    }

    public static C5WE[] values() {
        return (C5WE[]) A01.clone();
    }
}
