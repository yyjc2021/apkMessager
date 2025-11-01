package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DeuteranopiaColorScheme;
import com.facebook.mig.scheme.schemes.ProtanopiaColorScheme;
import com.facebook.mig.scheme.schemes.TritanopiaColorScheme;

/* renamed from: X.1bN */
/* loaded from: classes2.dex */
public final class C33141bN {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C33141bN(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68393);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68395);
    }

    public final MigColorScheme A00() {
        C0M4 c0m4;
        MigColorScheme migColorSchemeA00;
        C0M4 c0m42 = this.A01.A00;
        boolean zA00 = ((C33151bO) c0m42.get()).A00();
        C33251bY c33251bY = ((C33241bX) C1Y5.A00("com_facebook_mig_scheme_plugins_interfaces_themepreferencesmodesetter_ThemePreferencesModeSetterInterfaceSpec", "Registry", new Object[]{((C33151bO) c0m42.get()).A00})).A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c33251bY.A00;
        c1ye.A05("mig.scheme.themepreferencesmodesetter.ThemePreferencesModeSetterInterfaceSpec", "setDarkThemeEnabled");
        c1ye.A00();
        C33261bZ c33261bZ = (C33261bZ) AbstractC272018e.A05(65981);
        if (zA00) {
            migColorSchemeA00 = c33261bZ.A00();
        } else {
            Boolean bool = c33261bZ.A00;
            if (bool != null) {
                if (bool.booleanValue()) {
                    c0m4 = c33261bZ.A02;
                }
                migColorSchemeA00 = (MigColorScheme) c0m4.get();
            } else {
                c33261bZ.A00 = false;
            }
            c0m4 = c33261bZ.A01;
            migColorSchemeA00 = (MigColorScheme) c0m4.get();
        }
        if (migColorSchemeA00 != null) {
            return A01(migColorSchemeA00);
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public final MigColorScheme A01(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        int iIntValue = ((C33271bb) this.A00.A00.get()).A00().intValue();
        if (iIntValue == 0) {
            return new TritanopiaColorScheme(migColorScheme);
        }
        if (iIntValue == 2) {
            return new ProtanopiaColorScheme(migColorScheme);
        }
        if (iIntValue == 1) {
            return new DeuteranopiaColorScheme(migColorScheme);
        }
        if (iIntValue == 3) {
            return migColorScheme;
        }
        throw C18N.A16();
    }
}
