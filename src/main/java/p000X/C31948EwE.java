package p000X;

import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EwE */
/* loaded from: classes7.dex */
public final class C31948EwE extends C1H4 {
    public FbUserSession A00;
    public C33863FxC A01;
    public C34430GRj A02;
    public MigColorScheme A03;
    public Boolean A04;
    public Boolean A05;
    public Boolean A06;
    public Boolean A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        DBB dbbA00 = AbstractC22361AkM.A0T(c479229a, 0).A00(c479229a.A06, this.A03);
        Boolean bool = this.A07;
        if (bool != null) {
            Preference preferenceA04 = this.A02.A04();
            CharSequence charSequenceA19 = ECF.A19(preferenceA04);
            CharSequence summary = preferenceA04.getSummary();
            C24750yX.A0C(summary);
            dbbA00.A0I(Gv5.A03(this, 80), charSequenceA19, summary, bool.booleanValue());
        }
        Boolean bool2 = this.A05;
        if (bool2 != null) {
            C34430GRj c34430GRj = this.A02;
            Preference preference = c34430GRj.A05;
            Preference preference2 = preference;
            if (preference == null) {
                C46455M2k c46455M2k = new C46455M2k(c34430GRj.A08);
                c46455M2k.A01(C1DM.A1X);
                c46455M2k.setTitle(2132030726);
                c46455M2k.setDefaultValue(false);
                c34430GRj.A05 = c46455M2k;
                preference2 = c46455M2k;
            }
            dbbA00.A0J(Gv5.A03(this, 81), ECF.A19(preference2), bool2.booleanValue());
        }
        Boolean bool3 = this.A06;
        if (bool3 != null) {
            Preference preferenceA03 = this.A02.A03();
            CharSequence charSequenceA192 = ECF.A19(preferenceA03);
            CharSequence summary2 = preferenceA03.getSummary();
            C24750yX.A0C(summary2);
            dbbA00.A0I(Gv5.A03(this, 82), charSequenceA192, summary2, bool3.booleanValue());
        }
        if (this.A0C) {
            C34430GRj c34430GRj2 = this.A02;
            if (c34430GRj2.A04 == null) {
                Preference preference3 = new Preference(c34430GRj2.A08);
                c34430GRj2.A04 = preference3;
                preference3.setTitle(2132030717);
            }
            Preference preference4 = c34430GRj2.A04;
            if (preference4 == null) {
                C24750yX.A0O("_emojiSkinTonePreference");
                throw C0RU.createAndThrow();
            }
            Gv5.A04(dbbA00, ECF.A19(preference4), this, 83);
        }
        Boolean bool4 = this.A04;
        if (bool4 != null && bool4.equals(AnonymousClass001.A0K())) {
            C34430GRj c34430GRj3 = this.A02;
            Preference preference5 = c34430GRj3.A02;
            if (preference5 == null) {
                preference5 = new Preference(c34430GRj3.A08);
                preference5.setTitle(2132030676);
                C34430GRj.A01(preference5, c34430GRj3, C57782iL.A0f);
                c34430GRj3.A02 = preference5;
            }
            Preference preference6 = c34430GRj3.A03;
            if (preference6 == null) {
                preference6 = new Preference(c34430GRj3.A08);
                preference6.setTitle(2132030677);
                C34430GRj.A01(preference6, c34430GRj3, C57782iL.A0h);
                c34430GRj3.A03 = preference6;
            }
            Preference preference7 = c34430GRj3.A00;
            if (preference7 == null) {
                preference7 = new Preference(c34430GRj3.A08);
                preference7.setTitle(2132030674);
                C34430GRj.A01(preference7, c34430GRj3, C57782iL.A01);
                c34430GRj3.A00 = preference7;
            }
            Preference preference8 = c34430GRj3.A01;
            if (preference8 == null) {
                preference8 = new Preference(c34430GRj3.A08);
                preference8.setTitle(2132030675);
                C34430GRj.A01(preference8, c34430GRj3, C57782iL.A07);
                c34430GRj3.A01 = preference8;
            }
            dbbA00.A0M(AbstractC480029j.A08(c479229a, 2132018831));
            CharSequence charSequenceA193 = ECF.A19(preference5);
            String str = this.A0A;
            if (str == null) {
                str = "";
            }
            dbbA00.A0H(Gv5.A03(this, 84), charSequenceA193, str);
            CharSequence charSequenceA194 = ECF.A19(preference6);
            String str2 = this.A0B;
            if (str2 == null) {
                str2 = "";
            }
            dbbA00.A0H(Gv5.A03(this, 85), charSequenceA194, str2);
            CharSequence charSequenceA195 = ECF.A19(preference7);
            String str3 = this.A08;
            if (str3 == null) {
                str3 = "";
            }
            dbbA00.A0H(Gv5.A03(this, 86), charSequenceA195, str3);
            CharSequence charSequenceA196 = ECF.A19(preference8);
            String str4 = this.A09;
            if (str4 == null) {
                str4 = "";
            }
            dbbA00.A0H(Gv5.A03(this, 87), charSequenceA196, str4);
        }
        return dbbA00.A0A();
    }
}
