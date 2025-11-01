package p000X;

import android.app.Activity;
import android.content.Context;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GRj */
/* loaded from: classes7.dex */
public final class C34430GRj {
    public Preference A00;
    public Preference A01;
    public Preference A02;
    public Preference A03;
    public Preference A04;
    public Preference A05;
    public Preference A06;
    public Preference A07;
    public final Context A08;
    public final FbUserSession A09;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C51q A0H;
    public final Activity A0I;
    public final boolean A0J;
    public final C273418w A0C = C273518x.A00(66220);
    public final C273418w A0A = C273518x.A00(131187);
    public final C273418w A0B = C18N.A0L();

    public C34430GRj(Activity activity, FbUserSession fbUserSession) {
        this.A0I = activity;
        this.A09 = fbUserSession;
        this.A0E = C273318u.A01(activity, 114908);
        C273418w c273418wA00 = C273318u.A00(135);
        this.A0G = c273418wA00;
        this.A0D = C273318u.A00(82803);
        this.A0F = ECG.A0J();
        this.A0H = ((C186188pa) C273418w.A0D(c273418wA00)).A0C(activity);
        this.A08 = activity;
        this.A0J = A08();
    }

    public static final Preference A00(C34430GRj c34430GRj, C28051Cd c28051Cd) {
        Preference preference;
        C28051Cd c28051Cd2 = C57782iL.A01;
        if (c28051Cd.equals(c28051Cd2)) {
            preference = c34430GRj.A00;
            if (preference == null) {
                Preference preference2 = new Preference(c34430GRj.A08);
                preference2.setTitle(2132030674);
                A01(preference2, c34430GRj, c28051Cd2);
                c34430GRj.A00 = preference2;
                return preference2;
            }
        } else {
            C28051Cd c28051Cd3 = C57782iL.A0h;
            if (c28051Cd.equals(c28051Cd3)) {
                preference = c34430GRj.A03;
                if (preference == null) {
                    Preference preference3 = new Preference(c34430GRj.A08);
                    preference3.setTitle(2132030677);
                    A01(preference3, c34430GRj, c28051Cd3);
                    c34430GRj.A03 = preference3;
                    return preference3;
                }
            } else {
                C28051Cd c28051Cd4 = C57782iL.A07;
                if (c28051Cd.equals(c28051Cd4)) {
                    preference = c34430GRj.A01;
                    if (preference == null) {
                        Preference preference4 = new Preference(c34430GRj.A08);
                        preference4.setTitle(2132030675);
                        A01(preference4, c34430GRj, c28051Cd4);
                        c34430GRj.A01 = preference4;
                        return preference4;
                    }
                } else {
                    preference = c34430GRj.A02;
                    if (preference == null) {
                        Preference preference5 = new Preference(c34430GRj.A08);
                        preference5.setTitle(2132030676);
                        A01(preference5, c34430GRj, C57782iL.A0f);
                        c34430GRj.A02 = preference5;
                        return preference5;
                    }
                }
            }
        }
        return preference;
    }

    public static void A01(Preference preference, C34430GRj c34430GRj, C28051Cd c28051Cd) {
        preference.setKey(c28051Cd.toString());
        preference.setSummary(c34430GRj.A05(c28051Cd));
    }

    public static final void A02(C34430GRj c34430GRj, Object obj, String str) {
        C24750yX.A0I(str, obj);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Click on preference: ");
        sbA0k.append(str);
        ((C40371pX) C273418w.A0D(c34430GRj.A0A)).A00(AnonymousClass001.A0Z(obj, "new value: ", sbA0k), C0RG.A0j);
    }

    public final Preference A03() {
        Preference preference = this.A06;
        if (preference != null) {
            return preference;
        }
        C46455M2k c46455M2k = new C46455M2k(this.A08);
        c46455M2k.A01(C1DM.A1Y);
        c46455M2k.setTitle(2132030729);
        c46455M2k.setSummary(2132030728);
        c46455M2k.setDefaultValue(C18N.A0g());
        this.A06 = c46455M2k;
        return c46455M2k;
    }

    public final Preference A04() {
        Preference preference = this.A07;
        if (preference != null) {
            return preference;
        }
        C46455M2k c46455M2k = new C46455M2k(this.A08);
        c46455M2k.A01(C57782iL.A02);
        c46455M2k.setTitle(2132030871);
        c46455M2k.setSummary(2132025348);
        c46455M2k.setDefaultValue(C18N.A0g());
        this.A07 = c46455M2k;
        return c46455M2k;
    }

    public final String A05(C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 0);
        String strBGH = C273418w.A0B(this.A0B).BGH(c28051Cd);
        return strBGH == null ? AbstractC93744aC.A0k(this.A08.getResources(), 2132018834) : strBGH;
    }

    public final void A06(boolean z) {
        C18N.A1I(C273418w.A0A(this.A0B), C57782iL.A02, z);
        Preference preferenceA04 = A04();
        A02(this, Boolean.valueOf(z), preferenceA04.getTitle().toString());
        ((GC7) AbstractC29061Hl.A06(this.A09, 101048)).A00(preferenceA04, z);
    }

    public final boolean A07() {
        return C273418w.A0B(this.A0B).Ac7(C57782iL.A02, false) && this.A0H.BRi(AbstractC105624xc.A00(this.A08, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}));
    }

    public final boolean A08() {
        boolean zA06 = ((C1A9) C273418w.A0D(this.A0C)).A06(7, true);
        boolean zA1Y = AbstractC93754aD.A1Y(this.A0F);
        C0M4 c0m4 = this.A0D.A00;
        if (C18N.A1X(C1CO.A09(c0m4), 36321348716414436L)) {
            if (C18N.A1X(C1CO.A09(c0m4), 36321348716545510L)) {
                return this.A0J;
            }
            boolean zA1X = C18N.A1X(C1CO.A08(), 36321348716479973L);
            boolean zA1W = C18N.A1W(C273418w.A0B(this.A0B), C1DM.A1X);
            if (!zA1X) {
                if (!zA06 || !zA1W) {
                    return false;
                }
            }
        }
        if (!zA06) {
            return false;
        }
        return !zA1Y;
    }
}
