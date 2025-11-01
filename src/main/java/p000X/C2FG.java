package p000X;

import android.net.Uri;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;

/* renamed from: X.2FG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2FG {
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

    public C2FG() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C24750yX.A0G(fbSharedPreferences, 1);
        this.A00 = fbSharedPreferences;
        C4JC c4jcA06 = C2FH.A00.A06(AbstractC10760Rg.A0Z("", "EFFICIENCY"));
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        this.A0A = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("KEY_URI");
        C24750yX.A0C(c4jcA062);
        this.A09 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("KEY_CONTENT_LENGTH");
        C24750yX.A0C(c4jcA063);
        this.A01 = (C28051Cd) c4jcA063;
        C4JC c4jcA064 = c28051Cd.A06("KEY_FETCH_TIME_MS");
        C24750yX.A0C(c4jcA064);
        this.A05 = (C28051Cd) c4jcA064;
        C4JC c4jcA065 = c28051Cd.A06("KEY_FIRST_UI_TIME_MS");
        C24750yX.A0C(c4jcA065);
        this.A06 = (C28051Cd) c4jcA065;
        C4JC c4jcA066 = c28051Cd.A06("KEY_IS_PREFETCH");
        C24750yX.A0C(c4jcA066);
        this.A08 = (C28051Cd) c4jcA066;
        C4JC c4jcA067 = c28051Cd.A06("KEY_IS_CANCELLATION_REQUESTED");
        C24750yX.A0C(c4jcA067);
        this.A07 = (C28051Cd) c4jcA067;
        C4JC c4jcA068 = c28051Cd.A06("KEY_FETCHER_CALLING_CLASS");
        C24750yX.A0C(c4jcA068);
        this.A03 = (C28051Cd) c4jcA068;
        C4JC c4jcA069 = c28051Cd.A06("KEY_FETCHER_ANALYTICS_TAG");
        C24750yX.A0C(c4jcA069);
        this.A02 = (C28051Cd) c4jcA069;
        C4JC c4jcA0610 = c28051Cd.A06("KEY_FETCHER_FEATURE_TAG");
        C24750yX.A0C(c4jcA0610);
        this.A04 = (C28051Cd) c4jcA0610;
    }

    public final synchronized Optional A00() {
        Optional present;
        FbSharedPreferences fbSharedPreferences = this.A00;
        String strBGH = fbSharedPreferences.BGH(this.A09);
        if (strBGH == null) {
            present = Absent.INSTANCE;
        } else {
            long jAxM = fbSharedPreferences.AxM(this.A06, -1L);
            Uri uriA04 = C0C4.A04(strBGH);
            C24750yX.A0C(uriA04);
            int iAtr = fbSharedPreferences.Atr(this.A01, 0);
            long jAxM2 = fbSharedPreferences.AxM(this.A05, 0L);
            Optional optionalM407of = jAxM == -1 ? Absent.INSTANCE : Optional.m407of(Long.valueOf(jAxM));
            C24750yX.A0F(optionalM407of);
            boolean zAc7 = fbSharedPreferences.Ac7(this.A08, false);
            boolean zAc72 = fbSharedPreferences.Ac7(this.A07, false);
            String strBGH2 = fbSharedPreferences.BGH(this.A03);
            String strBGH3 = fbSharedPreferences.BGH(this.A02);
            if (strBGH3 == null) {
                throw AnonymousClass001.A0P("KEY_FETCHER_ANALYTICS_TAG is null");
            }
            String strBGH4 = fbSharedPreferences.BGH(this.A04);
            if (strBGH4 == null) {
                throw AnonymousClass001.A0P("KEY_FETCHER_FEATURE_TAG is null");
            }
            present = new Present(new C57852iT(uriA04, optionalM407of, strBGH2, strBGH3, strBGH4, iAtr, jAxM2, zAc7, zAc72));
        }
        return present;
    }
}
