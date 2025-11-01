package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.Twe, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59743Twe implements Runnable {
    public static final String __redex_internal_original_name = "MessagingInBlueInteractionStore$hasInitiated$1";
    public final /* synthetic */ TLE A00;

    public RunnableC59743Twe(TLE tle) {
        this.A00 = tle;
    }

    public static long A00(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        return fbSharedPreferences.AxM(c28051Cd, Long.parseLong("-1"));
    }

    public static C28061Ce A01(C0M4 c0m4, C0M4 c0m42, C28081Cg c28081Cg, C28061Ce c28061Ce) {
        return c28081Cg.A03(c28061Ce.A06(AbstractC10760Rg.A0Z((String) c0m4.get(), "/")), (String) c0m42.get());
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLE tle = this.A00;
        synchronized (tle) {
            C02M.A05("MessagingInBlueInteractionStore.initializeStore", 352419616);
            try {
                C57223Sj9 c57223Sj9 = tle.A00;
                if (c57223Sj9 != null) {
                    synchronized (c57223Sj9) {
                        C0M4 c0m4 = c57223Sj9.A02;
                        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                        C28061Ce c28061Ce = C4FB.A0C;
                        C0M4 c0m42 = c57223Sj9.A01;
                        String strA0x = AbstractC56225RyY.A0x(c0m42);
                        C28081Cg c28081Cg = C28061Ce.A01;
                        c57223Sj9.A0b = fbSharedPreferencesA0Q.BGI(c28081Cg.A03(c28061Ce, strA0x), ConstantsKt.CAMERA_ID_FRONT);
                        FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m4);
                        C28061Ce c28061Ce2 = C4FB.A0G;
                        C0M4 c0m43 = c57223Sj9.A00;
                        long jA00 = A00(fbSharedPreferencesA0Q2, c28081Cg.A03(c28061Ce2.A06(AbstractC10760Rg.A0Z(AbstractC56225RyY.A0x(c0m43), "/")), AbstractC56225RyY.A0x(c0m42)));
                        Long lValueOf = Long.valueOf(jA00);
                        if (jA00 == Long.parseLong("-1")) {
                            lValueOf = null;
                        }
                        c57223Sj9.A0J = lValueOf;
                        c57223Sj9.A0T = lValueOf;
                        long jA002 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0Z));
                        Long lValueOf2 = Long.valueOf(jA002);
                        if (jA002 == Long.parseLong("-1")) {
                            lValueOf2 = null;
                        }
                        c57223Sj9.A0a = lValueOf2;
                        c57223Sj9.A0Z = lValueOf2;
                        Boolean boolValueOf = Boolean.valueOf(C18N.A0Q(c0m4).Ac7(A01(c0m43, c0m42, c28081Cg, C4FB.A0Y), false));
                        c57223Sj9.A0E = boolValueOf;
                        c57223Sj9.A0B = boolValueOf;
                        Boolean boolAsBooleanObject = C18N.A0Q(c0m4).AcA(A01(c0m43, c0m42, c28081Cg, C4FB.A0J)).asBooleanObject();
                        c57223Sj9.A04 = boolAsBooleanObject;
                        c57223Sj9.A07 = boolAsBooleanObject;
                        Boolean boolAsBooleanObject2 = C18N.A0Q(c0m4).AcA(A01(c0m43, c0m42, c28081Cg, C4FB.A0L)).asBooleanObject();
                        c57223Sj9.A05 = boolAsBooleanObject2;
                        c57223Sj9.A08 = boolAsBooleanObject2;
                        Boolean boolAsBooleanObject3 = C18N.A0Q(c0m4).AcA(A01(c0m43, c0m42, c28081Cg, C4FB.A08)).asBooleanObject();
                        c57223Sj9.A03 = boolAsBooleanObject3;
                        c57223Sj9.A06 = boolAsBooleanObject3;
                        Boolean boolAsBooleanObject4 = C18N.A0Q(c0m4).AcA(A01(c0m43, c0m42, c28081Cg, C4FB.A0W)).asBooleanObject();
                        c57223Sj9.A0C = boolAsBooleanObject4;
                        c57223Sj9.A09 = boolAsBooleanObject4;
                        Boolean boolAsBooleanObject5 = C18N.A0Q(c0m4).AcA(A01(c0m43, c0m42, c28081Cg, C4FB.A0X)).asBooleanObject();
                        c57223Sj9.A0D = boolAsBooleanObject5;
                        c57223Sj9.A0A = boolAsBooleanObject5;
                        long jA003 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0K));
                        Long lValueOf3 = Long.valueOf(jA003);
                        if (jA003 == Long.parseLong("-1")) {
                            lValueOf3 = null;
                        }
                        c57223Sj9.A0M = lValueOf3;
                        c57223Sj9.A0W = lValueOf3;
                        long jA004 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A03));
                        Long lValueOf4 = Long.valueOf(jA004);
                        if (jA004 == Long.parseLong("-1")) {
                            lValueOf4 = null;
                        }
                        c57223Sj9.A0F = lValueOf4;
                        c57223Sj9.A0P = lValueOf4;
                        long jA005 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0D));
                        Long lValueOf5 = Long.valueOf(jA005);
                        if (jA005 == Long.parseLong("-1")) {
                            lValueOf5 = null;
                        }
                        c57223Sj9.A0G = lValueOf5;
                        c57223Sj9.A0Q = lValueOf5;
                        long jA006 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0M));
                        Long lValueOf6 = Long.valueOf(jA006);
                        if (jA006 == Long.parseLong("-1")) {
                            lValueOf6 = null;
                        }
                        c57223Sj9.A0N = lValueOf6;
                        c57223Sj9.A0X = lValueOf6;
                        long jA007 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0E));
                        Long lValueOf7 = Long.valueOf(jA007);
                        if (jA007 == Long.parseLong("-1")) {
                            lValueOf7 = null;
                        }
                        c57223Sj9.A0H = lValueOf7;
                        c57223Sj9.A0R = lValueOf7;
                        long jA008 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0F));
                        Long lValueOf8 = Long.valueOf(jA008);
                        if (jA008 == Long.parseLong("-1")) {
                            lValueOf8 = null;
                        }
                        c57223Sj9.A0I = lValueOf8;
                        c57223Sj9.A0S = lValueOf8;
                        long jA009 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0H));
                        Long lValueOf9 = Long.valueOf(jA009);
                        if (jA009 == Long.parseLong("-1")) {
                            lValueOf9 = null;
                        }
                        c57223Sj9.A0K = lValueOf9;
                        c57223Sj9.A0U = lValueOf9;
                        long jA0010 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0I));
                        Long lValueOf10 = Long.valueOf(jA0010);
                        if (jA0010 == Long.parseLong("-1")) {
                            lValueOf10 = null;
                        }
                        c57223Sj9.A0L = lValueOf10;
                        c57223Sj9.A0V = lValueOf10;
                        long jA0011 = A00(C18N.A0Q(c0m4), A01(c0m43, c0m42, c28081Cg, C4FB.A0P));
                        Long lValueOf11 = jA0011 != Long.parseLong("-1") ? Long.valueOf(jA0011) : null;
                        c57223Sj9.A0O = lValueOf11;
                        c57223Sj9.A0Y = lValueOf11;
                    }
                }
                C02M.A00(-501262829);
            } catch (Throwable th) {
                C02M.A00(-1697389669);
                throw th;
            }
        }
    }
}
