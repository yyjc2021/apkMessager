package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5gj */
/* loaded from: classes4.dex */
public final class C117975gj implements C4ZS {
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public static final C28051Cd A0B;
    public static final C28051Cd A0C;
    public static final C28051Cd A0D;
    public static final C28051Cd A0E;
    public static final C28051Cd A0F;
    public static final C28051Cd A0G;
    public static final C28051Cd A0H;
    public static final C28051Cd A0I;
    public static final C28051Cd A0J;
    public static final C28051Cd A0K;
    public static final C28051Cd A0L;
    public static final C28051Cd A0M;
    public static final C28051Cd A0N;
    public static final C28051Cd A0O;
    public static final C28051Cd A0P;
    public final C0M4 A00 = new C271818c(65663);

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A03.A06("memory_pref/");
        A0H = c28051Cd;
        A0I = (C28051Cd) c28051Cd.A06(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
        A09 = (C28051Cd) c28051Cd.A06("dump_id");
        A08 = (C28051Cd) c28051Cd.A06("dump_cause");
        A04 = (C28051Cd) c28051Cd.A06("is_backgrounded");
        A0F = (C28051Cd) c28051Cd.A06("was_ever_foregrounded");
        A0J = (C28051Cd) c28051Cd.A06("navigation_module");
        A0E = (C28051Cd) c28051Cd.A06("file_name");
        A0P = (C28051Cd) c28051Cd.A06("uid");
        A0G = (C28051Cd) c28051Cd.A06("maximum_heap_size");
        A07 = (C28051Cd) c28051Cd.A06("dump_cause_details");
        A0D = (C28051Cd) c28051Cd.A06("endpoint");
        A0C = (C28051Cd) c28051Cd.A06("endpoint_history");
        A02 = (C28051Cd) c28051Cd.A06("asl_session_id");
        A0O = (C28051Cd) c28051Cd.A06("trace_id");
        A03 = (C28051Cd) c28051Cd.A06("attempts_to_upload");
        A05 = (C28051Cd) c28051Cd.A06("build_id");
        A01 = (C28051Cd) c28051Cd.A06("app_version_name");
        A0K = (C28051Cd) c28051Cd.A06("number_of_chunks");
        A06 = (C28051Cd) c28051Cd.A06("current_chunk_index");
        A0N = (C28051Cd) c28051Cd.A06("report_source_ref");
        A0A = (C28051Cd) c28051Cd.A06("dump_time_millis");
        A0B = (C28051Cd) c28051Cd.A06("dump_uptime_millis");
        A0L = (C28051Cd) c28051Cd.A06("oom_time_millis");
        A0M = (C28051Cd) c28051Cd.A06("report_source");
    }

    @NeverInline
    public C117975gj() {
    }

    @Override // p000X.C4ZS
    public void ANb() {
        C48c c48cA0V = C18P.A0V(this.A00);
        c48cA0V.Cph(A0H);
        c48cA0V.commit();
    }

    @Override // p000X.C4ZS
    public boolean BRc() {
        return !C18N.A0Q(this.A00).BGI(A09, "").isEmpty();
    }

    @Override // p000X.C4ZS
    public C80563oY Cky() throws NumberFormatException {
        boolean zAc7;
        boolean zAc72;
        long jAxM;
        String strBGI;
        String strBGI2;
        String strBGI3;
        String strBGI4;
        String strBGI5;
        String strBGI6;
        String strBGI7;
        int iAtr;
        int iAtr2;
        String strBGI8;
        C0M4 c0m4 = this.A00;
        String strBGI9 = ((FbSharedPreferences) c0m4.get()).BGI(A09, "");
        if (strBGI9.isEmpty()) {
            return null;
        }
        int iAtr3 = C18N.A0Q(c0m4).Atr(A0I, 0);
        int iAtr4 = 0;
        long jAxM2 = 0;
        long jAxM3 = 0;
        int iAtr5 = 0;
        long jAxM4 = 0;
        String strBGI10 = null;
        String strBGI11 = null;
        String strBGI12 = C18N.A0Q(c0m4).BGI(A08, "");
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = A04;
        if (iAtr3 == 1) {
            zAc7 = fbSharedPreferences.Ac7(c28051Cd, false);
            zAc72 = C18N.A0Q(c0m4).Ac7(A0F, false);
            jAxM = C18N.A0Q(c0m4).AxM(A0G, 0L);
            strBGI = C18N.A0Q(c0m4).BGI(A0E, "");
            strBGI2 = C18N.A0Q(c0m4).BGI(A0P, "");
            strBGI3 = C18N.A0Q(c0m4).BGI(A07, "");
            strBGI4 = C18N.A0Q(c0m4).BGI(A0D, "");
            strBGI5 = C18N.A0Q(c0m4).BGI(A0C, "");
            strBGI6 = C18N.A0Q(c0m4).BGI(A02, "");
            strBGI7 = C18N.A0Q(c0m4).BGI(A0O, "");
            iAtr = C18N.A0Q(c0m4).Atr(A03, 0);
            iAtr2 = C18N.A0Q(c0m4).Atr(A05, 0);
            strBGI8 = C18N.A0Q(c0m4).BGI(A01, "");
            iAtr5 = C18N.A0Q(c0m4).Atr(A0K, 1);
            iAtr4 = C18N.A0Q(c0m4).Atr(A06, 0);
            strBGI11 = C18N.A0Q(c0m4).BGI(A0N, "");
            jAxM2 = C18N.A0Q(c0m4).AxM(A0A, 0L);
            jAxM3 = C18N.A0Q(c0m4).AxM(A0B, 0L);
            jAxM4 = C18N.A0Q(c0m4).AxM(A0L, 0L);
            strBGI10 = C18N.A0Q(c0m4).BGI(A0M, "");
        } else {
            zAc7 = Boolean.parseBoolean(fbSharedPreferences.BGI(c28051Cd, "false"));
            zAc72 = Boolean.parseBoolean(C18N.A0Q(c0m4).BGI(A0F, "false"));
            jAxM = Long.parseLong(C18N.A0Q(c0m4).BGI(A0G, ConstantsKt.CAMERA_ID_FRONT));
            strBGI = C18N.A0Q(c0m4).BGI(A0E, "");
            strBGI2 = C18N.A0Q(c0m4).BGI(A0P, "");
            strBGI3 = C18N.A0Q(c0m4).BGI(A07, "");
            strBGI4 = C18N.A0Q(c0m4).BGI(A0D, "");
            strBGI5 = C18N.A0Q(c0m4).BGI(A0C, "");
            strBGI6 = C18N.A0Q(c0m4).BGI(A02, "");
            strBGI7 = C18N.A0Q(c0m4).BGI(A0O, "");
            iAtr = C18N.A0Q(c0m4).Atr(A03, 0);
            iAtr2 = C18N.A0Q(c0m4).Atr(A05, 0);
            strBGI8 = C18N.A0Q(c0m4).BGI(A01, "");
        }
        return new C80563oY(strBGI9, strBGI5, strBGI, strBGI8, strBGI6, strBGI3, strBGI12, strBGI4, strBGI10, strBGI11, strBGI7, strBGI2, iAtr, iAtr2, iAtr4, iAtr5, jAxM2, jAxM3, jAxM, jAxM4, zAc7, zAc72);
    }

    @Override // p000X.C4ZS
    public void DDY(C80563oY c80563oY) {
        C0OO.A00(c80563oY.A09);
        C0OO.A00(c80563oY.A07);
        C48c c48cA0V = C18P.A0V(this.A00);
        c48cA0V.Ck8(A0I, 1);
        c48cA0V.CkF(A0P, c80563oY.A0G);
        c48cA0V.CkF(A0E, c80563oY.A09.toString());
        c48cA0V.CkB(A0G, c80563oY.A05);
        c48cA0V.CkF(A0J, c80563oY.A0E);
        C48c c48cPutBoolean = c48cA0V.putBoolean(A0F, c80563oY.A0I).putBoolean(A04, c80563oY.A0H);
        c48cPutBoolean.CkF(A08, c80563oY.A0C);
        c48cPutBoolean.CkF(A09, c80563oY.A07.toString());
        C28051Cd c28051Cd = A07;
        String str = c80563oY.A0B;
        if (str == null) {
            str = "";
        }
        c48cPutBoolean.CkF(c28051Cd, str);
        c48cPutBoolean.CkF(A0D, c80563oY.A0D);
        C28051Cd c28051Cd2 = A0C;
        CharSequence charSequence = c80563oY.A08;
        c48cPutBoolean.CkF(c28051Cd2, charSequence != null ? charSequence.toString() : "");
        c48cPutBoolean.CkF(A02, c80563oY.A0A);
        C28051Cd c28051Cd3 = A0O;
        String str2 = c80563oY.A0F;
        if (str2 == null) {
            str2 = "";
        }
        c48cPutBoolean.CkF(c28051Cd3, str2);
        c48cPutBoolean.Ck8(A03, c80563oY.A00);
        c48cPutBoolean.Ck8(A05, c80563oY.A0J);
        c48cPutBoolean.CkF(A01, c80563oY.A0K);
        c48cPutBoolean.Ck8(A0K, c80563oY.A02);
        c48cPutBoolean.Ck8(A06, c80563oY.A01);
        C28051Cd c28051Cd4 = A0N;
        String str3 = c80563oY.A0M;
        if (str3 == null) {
            str3 = "";
        }
        c48cPutBoolean.CkF(c28051Cd4, str3);
        c48cPutBoolean.CkB(A0A, c80563oY.A03);
        c48cPutBoolean.CkB(A0B, c80563oY.A04);
        c48cPutBoolean.CkB(A0L, c80563oY.A06);
        C28051Cd c28051Cd5 = A0M;
        String str4 = c80563oY.A0L;
        c48cPutBoolean.CkF(c28051Cd5, str4 != null ? str4 : "");
        c48cPutBoolean.commit();
    }
}
