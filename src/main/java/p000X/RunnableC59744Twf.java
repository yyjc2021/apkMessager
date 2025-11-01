package p000X;

/* renamed from: X.Twf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59744Twf implements Runnable {
    public static final String __redex_internal_original_name = "MessagingInBlueInteractionStore$serializeRunnable$1";
    public final /* synthetic */ TLE A00;

    public RunnableC59744Twf(TLE tle) {
        this.A00 = tle;
    }

    public static C28061Ce A00(C0M4 c0m4, C57223Sj9 c57223Sj9, C28061Ce c28061Ce) {
        return C28061Ce.A01.A03(c28061Ce.A06(AbstractC10760Rg.A0Z((String) c0m4.get(), "/")), (String) c57223Sj9.A01.get());
    }

    public static void A01(C57223Sj9 c57223Sj9, C48c c48c, C28061Ce c28061Ce, String str) {
        c48c.Cph(C28061Ce.A01.A03(c28061Ce.A06(AbstractC10760Rg.A0Z(str, "/")), (String) c57223Sj9.A01.get()));
    }

    public static void A02(C48c c48c, C28051Cd c28051Cd, Number number) {
        c48c.CkB(c28051Cd, number.longValue());
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        TLE tle = this.A00;
        synchronized (tle) {
            if (tle.A01) {
                tle.A01 = false;
                try {
                    C57223Sj9 c57223Sj9 = tle.A00;
                    if (c57223Sj9 != null) {
                        synchronized (c57223Sj9) {
                            C48c c48cA0V = C18P.A0V(c57223Sj9.A02);
                            C0M4 c0m4 = c57223Sj9.A00;
                            if (AbstractC56225RyY.A0x(c0m4).equals(c57223Sj9.A0b)) {
                                z = false;
                            } else {
                                c48cA0V.CkF(C28061Ce.A01.A03(C4FB.A0C, AbstractC56225RyY.A0x(c57223Sj9.A01)), AbstractC56225RyY.A0x(c0m4));
                                z = true;
                            }
                            Long l = c57223Sj9.A0J;
                            if (l != null && l != c57223Sj9.A0T) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0G), c57223Sj9.A0J);
                                z = true;
                            }
                            String strA0x = AbstractC56225RyY.A0x(c0m4);
                            String str = c57223Sj9.A0b;
                            if (!strA0x.equals(str)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0G, str);
                                z = true;
                            }
                            Long l2 = c57223Sj9.A0a;
                            if (l2 != null && l2 != c57223Sj9.A0Z) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0Z), c57223Sj9.A0a);
                                z = true;
                            }
                            String strA0x2 = AbstractC56225RyY.A0x(c0m4);
                            String str2 = c57223Sj9.A0b;
                            if (!strA0x2.equals(str2)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0Z, str2);
                                z = true;
                            }
                            Boolean bool = c57223Sj9.A0E;
                            if (bool != null && bool != c57223Sj9.A0B) {
                                c48cA0V.putBoolean(A00(c0m4, c57223Sj9, C4FB.A0Y), c57223Sj9.A0E.booleanValue());
                                z = true;
                            }
                            String strA0x3 = AbstractC56225RyY.A0x(c0m4);
                            String str3 = c57223Sj9.A0b;
                            if (!strA0x3.equals(str3)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0Y, str3);
                                z = true;
                            }
                            Boolean bool2 = c57223Sj9.A04;
                            if (bool2 != null && bool2 != c57223Sj9.A07) {
                                c48cA0V.putBoolean(A00(c0m4, c57223Sj9, C4FB.A0J), c57223Sj9.A04.booleanValue());
                                z = true;
                            }
                            String strA0x4 = AbstractC56225RyY.A0x(c0m4);
                            String str4 = c57223Sj9.A0b;
                            if (!strA0x4.equals(str4)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0J, str4);
                                z = true;
                            }
                            Boolean bool3 = c57223Sj9.A05;
                            if (bool3 != null && bool3 != c57223Sj9.A08) {
                                c48cA0V.putBoolean(A00(c0m4, c57223Sj9, C4FB.A0L), c57223Sj9.A05.booleanValue());
                                z = true;
                            }
                            String strA0x5 = AbstractC56225RyY.A0x(c0m4);
                            String str5 = c57223Sj9.A0b;
                            if (!strA0x5.equals(str5)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0L, str5);
                                z = true;
                            }
                            Boolean bool4 = c57223Sj9.A03;
                            if (bool4 != null && bool4 != c57223Sj9.A06) {
                                c48cA0V.putBoolean(A00(c0m4, c57223Sj9, C4FB.A08), c57223Sj9.A03.booleanValue());
                                z = true;
                            }
                            String strA0x6 = AbstractC56225RyY.A0x(c0m4);
                            String str6 = c57223Sj9.A0b;
                            if (!strA0x6.equals(str6)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A08, str6);
                                z = true;
                            }
                            Boolean bool5 = c57223Sj9.A0C;
                            if (bool5 != null && bool5 != c57223Sj9.A09) {
                                c48cA0V.putBoolean(A00(c0m4, c57223Sj9, C4FB.A0W), c57223Sj9.A0C.booleanValue());
                                z = true;
                            }
                            String strA0x7 = AbstractC56225RyY.A0x(c0m4);
                            String str7 = c57223Sj9.A0b;
                            if (!strA0x7.equals(str7)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0W, str7);
                                z = true;
                            }
                            Boolean bool6 = c57223Sj9.A0D;
                            if (bool6 != null && bool6 != c57223Sj9.A0A) {
                                c48cA0V.putBoolean(A00(c0m4, c57223Sj9, C4FB.A0X), c57223Sj9.A0D.booleanValue());
                                z = true;
                            }
                            String strA0x8 = AbstractC56225RyY.A0x(c0m4);
                            String str8 = c57223Sj9.A0b;
                            if (!strA0x8.equals(str8)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0X, str8);
                                z = true;
                            }
                            Long l3 = c57223Sj9.A0M;
                            if (l3 != null && l3 != c57223Sj9.A0W) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0K), c57223Sj9.A0M);
                                z = true;
                            }
                            String strA0x9 = AbstractC56225RyY.A0x(c0m4);
                            String str9 = c57223Sj9.A0b;
                            if (!strA0x9.equals(str9)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0K, str9);
                                z = true;
                            }
                            Long l4 = c57223Sj9.A0F;
                            if (l4 != null && l4 != c57223Sj9.A0P) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A03), c57223Sj9.A0F);
                                z = true;
                            }
                            String strA0x10 = AbstractC56225RyY.A0x(c0m4);
                            String str10 = c57223Sj9.A0b;
                            if (!strA0x10.equals(str10)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A03, str10);
                                z = true;
                            }
                            Long l5 = c57223Sj9.A0G;
                            if (l5 != null && l5 != c57223Sj9.A0Q) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0D), c57223Sj9.A0G);
                                z = true;
                            }
                            String strA0x11 = AbstractC56225RyY.A0x(c0m4);
                            String str11 = c57223Sj9.A0b;
                            if (!strA0x11.equals(str11)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0D, str11);
                                z = true;
                            }
                            Long l6 = c57223Sj9.A0N;
                            if (l6 != null && l6 != c57223Sj9.A0X) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0M), c57223Sj9.A0N);
                                z = true;
                            }
                            String strA0x12 = AbstractC56225RyY.A0x(c0m4);
                            String str12 = c57223Sj9.A0b;
                            if (!strA0x12.equals(str12)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0M, str12);
                                z = true;
                            }
                            Long l7 = c57223Sj9.A0H;
                            if (l7 != null && l7 != c57223Sj9.A0R) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0E), c57223Sj9.A0H);
                                z = true;
                            }
                            String strA0x13 = AbstractC56225RyY.A0x(c0m4);
                            String str13 = c57223Sj9.A0b;
                            if (!strA0x13.equals(str13)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0E, str13);
                                z = true;
                            }
                            Long l8 = c57223Sj9.A0I;
                            if (l8 != null && l8 != c57223Sj9.A0S) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0F), c57223Sj9.A0I);
                                z = true;
                            }
                            String strA0x14 = AbstractC56225RyY.A0x(c0m4);
                            String str14 = c57223Sj9.A0b;
                            if (!strA0x14.equals(str14)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0F, str14);
                                z = true;
                            }
                            Long l9 = c57223Sj9.A0K;
                            if (l9 != null && l9 != c57223Sj9.A0U) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0H), c57223Sj9.A0K);
                                z = true;
                            }
                            String strA0x15 = AbstractC56225RyY.A0x(c0m4);
                            String str15 = c57223Sj9.A0b;
                            if (!strA0x15.equals(str15)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0H, str15);
                                z = true;
                            }
                            Long l10 = c57223Sj9.A0L;
                            if (l10 != null && l10 != c57223Sj9.A0V) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0I), c57223Sj9.A0L);
                                z = true;
                            }
                            String strA0x16 = AbstractC56225RyY.A0x(c0m4);
                            String str16 = c57223Sj9.A0b;
                            if (!strA0x16.equals(str16)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0I, str16);
                                z = true;
                            }
                            Long l11 = c57223Sj9.A0O;
                            if (l11 != null && l11 != c57223Sj9.A0Y) {
                                A02(c48cA0V, A00(c0m4, c57223Sj9, C4FB.A0P), c57223Sj9.A0O);
                                z = true;
                            }
                            String strA0x17 = AbstractC56225RyY.A0x(c0m4);
                            String str17 = c57223Sj9.A0b;
                            if (!strA0x17.equals(str17)) {
                                A01(c57223Sj9, c48cA0V, C4FB.A0P, str17);
                            } else if (z) {
                            }
                            c48cA0V.commit();
                        }
                    }
                } catch (Exception e) {
                    C273418w.A06(tle.A04).softReport("MessagingInBlueInteractionStore.java", e);
                }
            }
        }
    }
}
