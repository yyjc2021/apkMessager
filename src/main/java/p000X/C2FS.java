package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;

/* renamed from: X.2FS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2FS {
    public final FbSharedPreferences A00;
    public final C28051Cd A01;
    public final C28051Cd A02;
    public final C28051Cd A03;
    public final C28051Cd A04;
    public final C28051Cd A05;
    public final C28051Cd A06;
    public final C28051Cd A07;
    public final C28051Cd A08;
    public final C28051Cd A09;
    public final C28051Cd A0A;
    public final C28051Cd A0B;
    public final C28051Cd A0C;
    public final C28051Cd A0D;
    public final C28051Cd A0E;
    public final C28051Cd A0F;
    public final C28051Cd A0G;
    public final C28051Cd A0H;
    public final FbUserSession A0I;
    public final C28051Cd A0J;

    public C2FS(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0I = fbUserSession;
        this.A00 = (FbSharedPreferences) C272118f.A01(65663);
        C28051Cd c28051Cd = (C28051Cd) C2FH.A00.A06(AbstractC10760Rg.A0Z("", "EFFICIENCY_QPL"));
        this.A0H = c28051Cd;
        this.A0G = (C28051Cd) c28051Cd.A06("KEY_URI");
        this.A0F = (C28051Cd) c28051Cd.A06("times_requested");
        this.A0J = (C28051Cd) c28051Cd.A06("tracking_duration");
        this.A01 = (C28051Cd) c28051Cd.A06(TraceFieldType.Uri);
        this.A08 = (C28051Cd) c28051Cd.A06("fetch_time_ms");
        this.A0E = (C28051Cd) c28051Cd.A06("is_prefetch");
        this.A03 = (C28051Cd) c28051Cd.A06("fetch_calling_class");
        this.A05 = (C28051Cd) c28051Cd.A06("fetch_context_chain");
        this.A02 = (C28051Cd) c28051Cd.A06("fetch_analytics_tag");
        this.A06 = (C28051Cd) c28051Cd.A06("fetch_endpoint");
        this.A07 = (C28051Cd) c28051Cd.A06("fetch_module_analytics_tag");
        this.A04 = (C28051Cd) c28051Cd.A06("fetch_content_id");
        this.A0D = (C28051Cd) c28051Cd.A06("first_ui_time");
        this.A0A = (C28051Cd) c28051Cd.A06("first_ui_calling_class");
        this.A0B = (C28051Cd) c28051Cd.A06("first_ui_context_chain");
        this.A0C = (C28051Cd) c28051Cd.A06("first_ui_endpoint");
        this.A09 = (C28051Cd) c28051Cd.A06("first_ui_callback_source");
    }

    public final synchronized Optional A00() {
        Optional present;
        FbSharedPreferences fbSharedPreferences = this.A00;
        String strBGH = fbSharedPreferences.BGH(this.A0G);
        if (strBGH == null) {
            present = Absent.INSTANCE;
        } else {
            long jAxM = fbSharedPreferences.AxM(this.A0D, -1L);
            Uri uriA04 = C0C4.A04(strBGH);
            C24750yX.A0C(uriA04);
            int iAtr = fbSharedPreferences.Atr(this.A0F, 0);
            int iAtr2 = fbSharedPreferences.Atr(this.A01, 0);
            long jAxM2 = fbSharedPreferences.AxM(this.A08, 0L);
            boolean zAc7 = fbSharedPreferences.Ac7(this.A0E, false);
            String strBGH2 = fbSharedPreferences.BGH(this.A03);
            if (strBGH2 == null) {
                strBGH2 = "";
            }
            String strBGH3 = fbSharedPreferences.BGH(this.A05);
            if (strBGH3 == null) {
                strBGH3 = "";
            }
            String strBGH4 = fbSharedPreferences.BGH(this.A02);
            if (strBGH4 == null) {
                strBGH4 = "";
            }
            String strBGH5 = fbSharedPreferences.BGH(this.A06);
            if (strBGH5 == null) {
                strBGH5 = "";
            }
            String strBGH6 = fbSharedPreferences.BGH(this.A07);
            if (strBGH6 == null) {
                strBGH6 = "";
            }
            String strBGH7 = fbSharedPreferences.BGH(this.A04);
            Optional optionalM407of = jAxM == -1 ? Absent.INSTANCE : Optional.m407of(Long.valueOf(jAxM));
            C24750yX.A0F(optionalM407of);
            String strBGH8 = fbSharedPreferences.BGH(this.A0A);
            if (strBGH8 == null) {
                strBGH8 = "";
            }
            String strBGH9 = fbSharedPreferences.BGH(this.A0B);
            if (strBGH9 == null) {
                strBGH9 = "";
            }
            String strBGH10 = fbSharedPreferences.BGH(this.A0C);
            if (strBGH10 == null) {
                strBGH10 = "";
            }
            String strBGH11 = fbSharedPreferences.BGH(this.A09);
            if (strBGH11 == null) {
                strBGH11 = "";
            }
            present = new Present(new C86223zt(uriA04, optionalM407of, strBGH2, strBGH3, strBGH4, strBGH5, strBGH6, strBGH7, strBGH8, strBGH9, strBGH10, strBGH11, iAtr, iAtr2, jAxM2, zAc7));
        }
        return present;
    }
}
