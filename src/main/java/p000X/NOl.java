package p000X;

import android.content.Context;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class NOl {
    public Context A00;
    public PreferenceCategory A01;
    public PreferenceCategory A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public InterfaceC76673fl A08;
    public C48183MvU A09;
    public C28051Cd A0A;
    public C28051Cd A0B;
    public C28051Cd A0C;
    public C46455M2k A0D;
    public C46455M2k A0E;
    public C46455M2k A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public Preference A0L;

    public static void A00(FbUserSession fbUserSession, NOl nOl) {
        PreferenceCategory preferenceCategory = nOl.A02;
        if (preferenceCategory != null && nOl.A0K) {
            preferenceCategory.setTitle(2132018611);
        }
        Context context = nOl.A00;
        C46455M2k c46455M2k = new C46455M2k(context);
        nOl.A0D = c46455M2k;
        C28051Cd c28051Cd = nOl.A0B;
        if (c28051Cd != null) {
            c46455M2k.setKey(c28051Cd.A01());
        }
        nOl.A0D.setTitle(C18O.A0f(context, nOl.A0G, 2132018608));
        nOl.A0D.setSummary(2132018607);
        nOl.A0D.setDefaultValue(Boolean.valueOf(nOl.A0I));
        nOl.A0D.setOnPreferenceChangeListener(new C48763NaY(nOl, fbUserSession, 9));
        PreferenceCategory preferenceCategory2 = nOl.A02;
        if (preferenceCategory2 != null) {
            preferenceCategory2.addPreference(nOl.A0D);
        }
    }

    public static void A01(FbUserSession fbUserSession, NOl nOl, C28051Cd c28051Cd, C46455M2k c46455M2k, boolean z) {
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) nOl.A03.get()).submit(new O8V(nOl));
        C1E6.A0C(nOl.A07, new C49932O4r(3, fbUserSession, c28051Cd, nOl, c46455M2k, z), listenableFutureSubmit);
    }

    public static void A02(FbUserSession fbUserSession, NOl nOl, C46455M2k c46455M2k, boolean z) {
        if (nOl.A0B != null) {
            C18N.A1I(C18P.A0V(nOl.A05), nOl.A0B, z);
        }
        C48183MvU c48183MvU = nOl.A09;
        if (c48183MvU != null) {
            c48183MvU.A06 = z;
        }
        A01(fbUserSession, nOl, nOl.A0B, c46455M2k, z);
    }

    public static void A03(FbUserSession fbUserSession, NOl nOl, boolean z) {
        C46455M2k c46455M2k;
        PreferenceCategory preferenceCategory;
        C46455M2k c46455M2k2 = nOl.A0F;
        if (nOl.A0A != null) {
            C18N.A1I(C18P.A0V(nOl.A05), nOl.A0A, z);
        }
        C48183MvU c48183MvU = nOl.A09;
        if (c48183MvU != null) {
            c48183MvU.A03 = z;
        }
        A01(fbUserSession, nOl, nOl.A0A, c46455M2k2, z);
        A05(nOl, !z);
        PreferenceCategory preferenceCategory2 = nOl.A02;
        if (preferenceCategory2 == null || (c46455M2k = nOl.A0D) == null || !z) {
            A00(fbUserSession, nOl);
        } else {
            preferenceCategory2.removePreference(c46455M2k);
            if (nOl.A0K && (preferenceCategory = nOl.A02) != null) {
                preferenceCategory.setTitle("");
            }
        }
        C46455M2k c46455M2k3 = nOl.A0F;
        if (c46455M2k3 != null) {
            c46455M2k3.setChecked(z);
        }
    }

    public static void A04(NOl nOl) {
        Preference preference = new Preference(nOl.A00);
        nOl.A0L = preference;
        preference.setSelectable(false);
        nOl.A0L.setLayoutResource(C01932._name_removed__res_0x7f1e065a);
        nOl.A0L.setShouldDisableView(true);
        nOl.A0L.setSummary(2132018612);
        nOl.A0L.setOrder(3);
        A05(nOl, !nOl.A0H);
    }

    public static void A05(NOl nOl, boolean z) {
        Preference preference;
        if (nOl.A0L == null) {
            A04(nOl);
        }
        PreferenceCategory preferenceCategory = nOl.A01;
        if (preferenceCategory == null || (preference = nOl.A0L) == null) {
            return;
        }
        if (z) {
            preferenceCategory.addPreference(preference);
        } else {
            preferenceCategory.removePreference(preference);
        }
    }
}
