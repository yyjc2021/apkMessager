package p000X;

import com.facebook.browser.lite.extensions.autofill.model.AutofillSettings;

/* loaded from: classes9.dex */
public abstract class LA4 {
    public void A00() {
    }

    public void A01(int i) throws Exception {
        AnonymousClass473 anonymousClass473;
        String str;
        if (!(this instanceof C45158LUa)) {
            if (this instanceof C45159LUb) {
                C45159LUb c45159LUb = (C45159LUb) this;
                Boolean bool = c45159LUb.A01;
                if (bool != null) {
                    C99454kk c99454kk = c45159LUb.A00.A00;
                    AbstractC99654l4.A03(c99454kk.A00, c99454kk.A02, bool.booleanValue());
                }
                Boolean bool2 = c45159LUb.A02;
                if (bool2 != null) {
                    C99414kg c99414kg = c45159LUb.A00;
                    boolean zBooleanValue = bool2.booleanValue();
                    C99454kk c99454kk2 = c99414kg.A00;
                    AbstractC99654l4.A03(c99454kk2.A00, c99454kk2.A0C, zBooleanValue);
                }
                C99454kk c99454kk3 = c45159LUb.A00.A00;
                anonymousClass473 = c99454kk3.A00;
                str = c99454kk3.A0B;
            } else if (this instanceof LUZ) {
                LUZ luz = (LUZ) this;
                Boolean bool3 = luz.A01;
                if (bool3 != null) {
                    C99454kk c99454kk4 = luz.A00.A00;
                    AbstractC99654l4.A03(c99454kk4.A00, c99454kk4.A02, bool3.booleanValue());
                }
                C99454kk c99454kk5 = luz.A00.A00;
                anonymousClass473 = c99454kk5.A00;
                str = c99454kk5.A05;
            }
            AbstractC99654l4.A01(anonymousClass473, str, i);
            return;
        }
        C45158LUa c45158LUa = (C45158LUa) this;
        if (c45158LUa.f2730$t == 0) {
            C99414kg c99414kg2 = (C99414kg) c45158LUa.A00;
            C99454kk c99454kk6 = c99414kg2.A00;
            AbstractC99654l4.A01(c99454kk6.A00, c99454kk6.A01, i);
            c99414kg2.A00(null);
            return;
        }
        throw C0RU.createAndThrow();
    }

    public void A02(AutofillSettings autofillSettings) {
        MHL mhl;
        if (this instanceof C45158LUa) {
            C45158LUa c45158LUa = (C45158LUa) this;
            if (1 - c45158LUa.f2730$t == 0) {
                C46082Lpj c46082Lpj = ((NG9) c45158LUa.A00).A07.A05;
                c46082Lpj.A06 = autofillSettings.A04;
                if (autofillSettings.A09) {
                    mhl = MHL.A03;
                } else {
                    int i = autofillSettings.A02;
                    c46082Lpj.A01 = i;
                    mhl = i >= 3 ? MHL.A04 : MHL.A02;
                }
                c46082Lpj.A03 = autofillSettings.A06 ? MHL.A03 : MHL.A04;
                c46082Lpj.A04 = mhl;
                c46082Lpj.A00 = autofillSettings.A00;
                c46082Lpj.A08 = autofillSettings.A07;
                c46082Lpj.A07 = autofillSettings.A08;
                c46082Lpj.A09 = !autofillSettings.A05;
                return;
            }
        }
        throw C0RU.createAndThrow();
    }
}
