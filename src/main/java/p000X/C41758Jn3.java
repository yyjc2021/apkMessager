package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Set;

/* renamed from: X.Jn3 */
/* loaded from: classes8.dex */
public final class C41758Jn3 {
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C0M4 A04 = C271818c.A00(49240);
    public final C0M4 A03 = C271918d.A00(115051);
    public final C0M4 A02 = C271918d.A00(115239);
    public final C0M4 A00 = AbstractC93744aC.A0G();

    private void A00() {
        Integer num;
        C0M4 c0m4 = this.A01;
        C48c c48cA0V = C18P.A0V(c0m4);
        C28051Cd c28051Cd = JK7.A0B;
        if (C18N.A1W(C18N.A0Q(c0m4), JK7.A0A)) {
            num = C0RG.A0C;
        } else {
            C40920JXz c40920JXz = (C40920JXz) this.A02.get();
            C0M4 c0m42 = this.A04;
            num = c40920JXz.A01(AbstractC36438HSt.A0L(c0m42), AbstractC36435HSq.A13(c0m42).A0A(), AbstractC36440HSv.A1X(c0m42)) ? C0RG.A01 : C0RG.A00;
        }
        c48cA0V.Ck8(c28051Cd, AbstractC57465Snv.A00(num));
        c48cA0V.commit();
    }

    public int A01() {
        return AbstractC36438HSt.A0L(this.A04);
    }

    public Integer A02() {
        int iA08 = AbstractC36440HSv.A08(this.A04);
        return iA08 != 2 ? iA08 != 3 ? iA08 != 4 ? iA08 != 5 ? C0RG.A00 : C0RG.A0Y : C0RG.A0N : C0RG.A0C : C0RG.A01;
    }

    public void A03(EnumC40074Izo enumC40074Izo, FbUserSession fbUserSession, Integer num, String str) {
        C50e c50eA13;
        String str2;
        C0M4 c0m4 = this.A04;
        boolean zA1X = AbstractC36440HSv.A1X(c0m4);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            C0M4 c0m42 = this.A01;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m42.get();
            if (zA1X) {
                int iA0L = AbstractC36438HSt.A0L(this.A04);
                String strA0A = AbstractC36435HSq.A13(c0m4).A0A();
                C0M4 c0m43 = this.A00;
                if (AbstractC41983JtE.A03(C18N.A0I(c0m43), fbSharedPreferences, strA0A, iA0L, true)) {
                    return;
                }
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
                int iA0L2 = AbstractC36438HSt.A0L(this.A04);
                C0NH c0nhA0I = C18N.A0I(c0m43);
                C28051Cd c28051Cd = JK7.A02;
                Set setA00 = AbstractC41983JtE.A00(c0nhA0I, fbSharedPreferencesA0Q, c28051Cd);
                setA00.add(Integer.valueOf(iA0L2));
                AbstractC41983JtE.A01(c0nhA0I, fbSharedPreferencesA0Q, c28051Cd, setA00);
                return;
            }
            if (AbstractC41983JtE.A04(fbSharedPreferences)) {
                return;
            }
            C18N.A1I(C18P.A0V(c0m42), JK7.A06, true);
            ((C48648NEk) this.A03.get()).A01(enumC40074Izo, str, "banner_impression", AbstractC36440HSv.A08(c0m4), AbstractC36438HSt.A0L(c0m4), true, false);
            A00();
            c50eA13 = AbstractC36435HSq.A13(c0m4);
            str2 = "banner_seen";
        } else {
            if (iIntValue != 1) {
                C18N.A1I(C18P.A0V(this.A01), JK7.A0A, true);
                AbstractC36435HSq.A13(c0m4).A0C(fbUserSession, "transparency_opt_out_confirmed");
                if (zA1X) {
                    AbstractC36435HSq.A13(c0m4).A0E("opt_out_confirmed");
                    C50e.A05(fbUserSession, AbstractC36435HSq.A13(c0m4), 3);
                }
                ((C48648NEk) this.A03.get()).A01(EnumC40074Izo.A0A, str, null, AbstractC36440HSv.A08(c0m4), AbstractC36438HSt.A0L(this.A04), true, zA1X);
                return;
            }
            if (!zA1X) {
                return;
            }
            C0M4 c0m44 = this.A01;
            FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m44);
            int iA0L3 = AbstractC36438HSt.A0L(this.A04);
            String strA0A2 = AbstractC36435HSq.A13(c0m4).A0A();
            C0M4 c0m45 = this.A00;
            if (!AbstractC41983JtE.A03(C18N.A0I(c0m45), fbSharedPreferencesA0Q2, strA0A2, iA0L3, false)) {
                return;
            }
            C50e.A05(fbUserSession, AbstractC36435HSq.A13(c0m4), 1);
            FbSharedPreferences fbSharedPreferencesA0Q3 = C18N.A0Q(c0m44);
            int iA0L4 = AbstractC36438HSt.A0L(this.A04);
            if (AbstractC41983JtE.A02(C18N.A0I(c0m45), fbSharedPreferencesA0Q3, AbstractC36435HSq.A13(c0m4).A0A(), iA0L4)) {
                return;
            }
            FbSharedPreferences fbSharedPreferencesA0Q4 = C18N.A0Q(c0m44);
            int iA0L5 = AbstractC36438HSt.A0L(this.A04);
            C0NH c0nhA0I2 = C18N.A0I(c0m45);
            C28051Cd c28051Cd2 = JK7.A01;
            Set setA002 = AbstractC41983JtE.A00(c0nhA0I2, fbSharedPreferencesA0Q4, c28051Cd2);
            setA002.add(Integer.valueOf(iA0L5));
            AbstractC41983JtE.A01(c0nhA0I2, fbSharedPreferencesA0Q4, c28051Cd2, setA002);
            ((C48648NEk) this.A03.get()).A01(enumC40074Izo, str, "button_clicked", AbstractC36440HSv.A08(c0m4), AbstractC36438HSt.A0L(c0m4), true, true);
            A00();
            c50eA13 = AbstractC36435HSq.A13(c0m4);
            str2 = "consent_given";
        }
        c50eA13.A0E(str2);
    }
}
