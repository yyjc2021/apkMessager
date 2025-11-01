package p000X;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.preference.EditTextPreference;
import android.preference.Preference;
import android.preference.TwoStatePreference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.debug.perfoverlay.PerfOverlaySettingsActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerHistoryFlowActivity;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.NaY */
/* loaded from: classes9.dex */
public final class C48763NaY implements Preference.OnPreferenceChangeListener {

    /* renamed from: $t */
    public final int f2816$t;
    public final Object A00;
    public final Object A01;

    public C48763NaY(Object obj, Object obj2, int i) {
        this.f2816$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        boolean z;
        EditTextPreference editTextPreference;
        int i;
        String str;
        Handler handlerA0I;
        Runnable runnableC114205Xp;
        EditTextPreference editTextPreference2;
        String str2;
        switch (this.f2816$t) {
            case 0:
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                boolean zA1U = AnonymousClass001.A1U(obj);
                str = "perfOverlayController";
                PerfOverlaySettingsActivity perfOverlaySettingsActivity = (PerfOverlaySettingsActivity) this.A01;
                if (zA1U) {
                    Set set = perfOverlaySettingsActivity.A04;
                    if (set != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            for (C23943BRu c23943BRu : ((C3LF) it.next()).A00()) {
                                Preference preferenceFindPreference = ((Preference) this.A00).getPreferenceManager().findPreference(C1KA.A00(c23943BRu).A01());
                                if ((preferenceFindPreference instanceof C46456M2l) && ((TwoStatePreference) preferenceFindPreference).isChecked()) {
                                    C0M4 c0m4 = perfOverlaySettingsActivity.A01;
                                    if (c0m4 != null) {
                                        ((C104954w8) c0m4.get()).A01(c23943BRu);
                                    }
                                }
                            }
                        }
                        return true;
                    }
                    str = "perfOverlayTagSetProviders";
                } else {
                    C0M4 c0m42 = perfOverlaySettingsActivity.A01;
                    if (c0m42 != null) {
                        C104954w8 c104954w8 = (C104954w8) c0m42.get();
                        if (perfOverlaySettingsActivity.A00 != null) {
                            handlerA0I = AbstractC93754aD.A0I(c104954w8.A03);
                            runnableC114205Xp = new RunnableC114205Xp(c104954w8);
                            handlerA0I.post(runnableC114205Xp);
                            return true;
                        }
                        str = "fbUserSession";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                if (!(obj instanceof Boolean)) {
                    return false;
                }
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                str = "perfOverlayController";
                PerfOverlaySettingsActivity perfOverlaySettingsActivity2 = (PerfOverlaySettingsActivity) this.A01;
                if (zA1U2) {
                    C0M4 c0m43 = perfOverlaySettingsActivity2.A01;
                    if (c0m43 != null) {
                        ((C104954w8) c0m43.get()).A01((C23943BRu) this.A00);
                        return true;
                    }
                } else {
                    C0M4 c0m44 = perfOverlaySettingsActivity2.A01;
                    if (c0m44 != null) {
                        C104954w8 c104954w82 = (C104954w8) c0m44.get();
                        if (perfOverlaySettingsActivity2.A00 != null) {
                            C23943BRu c23943BRu2 = (C23943BRu) this.A00;
                            c104954w82.A07.remove(c23943BRu2.A02);
                            handlerA0I = AbstractC93754aD.A0I(c104954w82.A03);
                            runnableC114205Xp = new OB4(c104954w82, c23943BRu2);
                            handlerA0I.post(runnableC114205Xp);
                            return true;
                        }
                        str = "fbUserSession";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                if (!(obj instanceof String)) {
                    return false;
                }
                MessengerInternalBurnerActivity messengerInternalBurnerActivity = (MessengerInternalBurnerActivity) this.A01;
                String strA0v = AbstractC22356AkH.A0v(obj);
                messengerInternalBurnerActivity.A05 = strA0v;
                editTextPreference2 = (EditTextPreference) this.A00;
                editTextPreference2.setText(String.valueOf(strA0v));
                str2 = messengerInternalBurnerActivity.A05;
                editTextPreference2.setSummary(String.valueOf(str2));
                return true;
            case 3:
                if (!(obj instanceof String)) {
                    return false;
                }
                MessengerInternalBurnerActivity messengerInternalBurnerActivity2 = (MessengerInternalBurnerActivity) this.A01;
                Integer numA0e = AbstractC18180ln.A0e((String) obj);
                int iIntValue = numA0e != null ? numA0e.intValue() : 10;
                messengerInternalBurnerActivity2.A01 = iIntValue;
                z = true;
                if (iIntValue > 2000) {
                    if (!(messengerInternalBurnerActivity2 instanceof MessengerInternalBurnerHistoryFlowActivity)) {
                        messengerInternalBurnerActivity2.A01 = 2000;
                        iIntValue = 2000;
                    }
                } else if (iIntValue < 1) {
                    messengerInternalBurnerActivity2.A01 = 1;
                    iIntValue = 1;
                }
                editTextPreference = (EditTextPreference) this.A00;
                editTextPreference.setText(String.valueOf(iIntValue));
                i = messengerInternalBurnerActivity2.A01;
                editTextPreference.setSummary(String.valueOf(i));
                return z;
            case 4:
                if (!(obj instanceof String)) {
                    return false;
                }
                MessengerInternalBurnerActivity messengerInternalBurnerActivity3 = (MessengerInternalBurnerActivity) this.A01;
                Integer numA0e2 = AbstractC18180ln.A0e((String) obj);
                z = true;
                int iIntValue2 = numA0e2 != null ? numA0e2.intValue() : 1;
                messengerInternalBurnerActivity3.A02 = iIntValue2;
                if (iIntValue2 > 10) {
                    messengerInternalBurnerActivity3.A02 = 10;
                    iIntValue2 = 10;
                } else if (iIntValue2 < 1) {
                    messengerInternalBurnerActivity3.A02 = 1;
                    iIntValue2 = 1;
                }
                editTextPreference = (EditTextPreference) this.A00;
                editTextPreference.setText(String.valueOf(iIntValue2));
                i = messengerInternalBurnerActivity3.A02;
                editTextPreference.setSummary(String.valueOf(i));
                return z;
            case 5:
                if (!(obj instanceof String)) {
                    return false;
                }
                MessengerInternalBurnerActivity messengerInternalBurnerActivity4 = (MessengerInternalBurnerActivity) this.A01;
                Integer numA0e3 = AbstractC18180ln.A0e((String) obj);
                z = true;
                int iIntValue3 = numA0e3 != null ? numA0e3.intValue() : 1;
                messengerInternalBurnerActivity4.A00 = iIntValue3;
                if (iIntValue3 > 10) {
                    messengerInternalBurnerActivity4.A00 = 10;
                    iIntValue3 = 10;
                } else if (iIntValue3 < 1) {
                    messengerInternalBurnerActivity4.A00 = 1;
                    iIntValue3 = 1;
                }
                if (messengerInternalBurnerActivity4.A03 != C0RG.A0C) {
                    messengerInternalBurnerActivity4.A00 = 1;
                    iIntValue3 = 1;
                }
                editTextPreference = (EditTextPreference) this.A00;
                editTextPreference.setText(String.valueOf(iIntValue3));
                i = messengerInternalBurnerActivity4.A00;
                editTextPreference.setSummary(String.valueOf(i));
                return z;
            case 6:
                if (!(obj instanceof String)) {
                    return false;
                }
                MessengerInternalBurnerActivity messengerInternalBurnerActivity5 = (MessengerInternalBurnerActivity) this.A01;
                String strA0v2 = AbstractC22356AkH.A0v(obj);
                messengerInternalBurnerActivity5.A04 = strA0v2;
                editTextPreference2 = (EditTextPreference) this.A00;
                editTextPreference2.setText(String.valueOf(strA0v2));
                str2 = messengerInternalBurnerActivity5.A04;
                editTextPreference2.setSummary(String.valueOf(str2));
                return true;
            case 7:
                Preference.OnPreferenceChangeListener onPreferenceChangeListener = (Preference.OnPreferenceChangeListener) this.A00;
                if (onPreferenceChangeListener != null) {
                    onPreferenceChangeListener.onPreferenceChange(preference, obj);
                }
                ((AbstractC25831CFz) this.A01).A1d();
                return true;
            case 8:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                NOl nOl = (NOl) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (zA1U3) {
                    NOl.A03(fbUserSession, nOl, true);
                    return false;
                }
                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(nOl.A00);
                c37893HzjA0T.A03(2132018917);
                c37893HzjA0T.A02(2132018915);
                c37893HzjA0T.A05(new NQZ(fbUserSession, nOl, 4), 2132018916);
                c37893HzjA0T.A04(DialogInterfaceOnClickListenerC48749NQv.A01(nOl, 36), R.string.cancel);
                c37893HzjA0T.A0C(false);
                AbstractC44810L6p.A1E(c37893HzjA0T);
                return false;
            case 9:
                boolean zA1U4 = AnonymousClass001.A1U(obj);
                NOl nOl2 = (NOl) this.A00;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                if (zA1U4) {
                    NOl.A02(fbUserSession2, nOl2, nOl2.A0D, true);
                    C46455M2k c46455M2k = nOl2.A0D;
                    if (c46455M2k == null) {
                        return false;
                    }
                    c46455M2k.setChecked(true);
                    return false;
                }
                C48183MvU c48183MvU = nOl2.A09;
                if (c48183MvU != null && c48183MvU.A03) {
                    NOl.A02(fbUserSession2, nOl2, nOl2.A0D, false);
                    return true;
                }
                Context context = nOl2.A00;
                C37893Hzj c37893HzjA0T2 = AbstractC44810L6p.A0T(context);
                c37893HzjA0T2.A03(2132034972);
                c37893HzjA0T2.A0A(C18O.A0f(context, nOl2.A0G, 2132034971));
                c37893HzjA0T2.A05(new NQZ(fbUserSession2, nOl2, 5), 2132018916);
                c37893HzjA0T2.A04(DialogInterfaceOnClickListenerC48749NQv.A01(nOl2, 37), R.string.cancel);
                c37893HzjA0T2.A0C(false);
                AbstractC44810L6p.A1E(c37893HzjA0T2);
                return false;
            default:
                boolean zA1U5 = AnonymousClass001.A1U(obj);
                NOl nOl3 = (NOl) this.A00;
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                C46455M2k c46455M2k2 = nOl3.A0E;
                if (nOl3.A0C != null) {
                    C18N.A1I(C18P.A0V(nOl3.A05), nOl3.A0C, zA1U5);
                }
                C48183MvU c48183MvU2 = nOl3.A09;
                if (c48183MvU2 != null) {
                    c48183MvU2.A07 = zA1U5;
                }
                NOl.A01(fbUserSession3, nOl3, nOl3.A0C, c46455M2k2, zA1U5);
                return true;
        }
    }
}
