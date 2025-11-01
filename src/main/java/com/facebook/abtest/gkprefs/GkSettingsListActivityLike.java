package com.facebook.abtest.gkprefs;

import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.preference.PreferenceCategory;
import android.preference.PreferenceManager;
import android.preference.PreferenceScreen;
import android.widget.EditText;
import com.facebook.p014gk.store.GatekeeperWriter;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0VB;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1A9;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C3GK;
import p000X.C45H;
import p000X.C48764NaZ;
import p000X.C48771Nag;
import p000X.C48772Nah;
import p000X.C48849Nc3;
import p000X.C48c;
import p000X.C4JC;
import p000X.LIN;
import p000X.LSW;

/* loaded from: classes9.dex */
public final class GkSettingsListActivityLike extends LSW {
    public static final C28051Cd A09 = C18O.A0K(AbstractC28041Cc.A05, "gk_editor_history_v2/");
    public String A00;
    public List A01;
    public final C273418w A04 = C18N.A0L();
    public final C1A9 A07 = (C1A9) AbstractC272018e.A05(69099);
    public final C1A9 A08 = (C1A9) AbstractC272018e.A05(69104);
    public final C45H A05 = (C45H) C272118f.A01(66217);
    public final C45H A06 = (C45H) C272118f.A01(66217);
    public final GatekeeperWriter A02 = (GatekeeperWriter) AbstractC272018e.A05(69098);
    public final GatekeeperWriter A03 = (GatekeeperWriter) AbstractC272018e.A05(69102);

    private final Preference A00(String str, boolean z) {
        C1A9 c1a9;
        GatekeeperWriter gatekeeperWriter;
        Preference preference = new Preference(A03());
        if (z) {
            c1a9 = this.A08;
            gatekeeperWriter = this.A03;
        } else {
            c1a9 = this.A07;
            gatekeeperWriter = this.A02;
        }
        preference.setOnPreferenceClickListener(new C48771Nag(this, c1a9, gatekeeperWriter, str, z));
        preference.setTitle(AbstractC10760Rg.A0Z(str, z ? " (sessionless)" : ""));
        preference.setSummary(c1a9.A04(str).toString());
        return preference;
    }

    public static final void A01(GkSettingsListActivityLike gkSettingsListActivityLike) {
        List listA0t;
        PreferenceManager preferenceManager = ((PreferenceActivity) gkSettingsListActivityLike.A03()).getPreferenceManager();
        C24750yX.A0C(preferenceManager);
        PreferenceScreen preferenceScreenCreatePreferenceScreen = preferenceManager.createPreferenceScreen(gkSettingsListActivityLike.A03());
        LIN lin = new LIN(gkSettingsListActivityLike.A03());
        String str = gkSettingsListActivityLike.A00;
        if (str != null) {
            lin.setText(str);
        }
        lin.setTitle("Search Gatekeepers");
        String str2 = gkSettingsListActivityLike.A00;
        if (str2 == null || str2.length() < 3) {
            str2 = "press to start searching";
        }
        lin.setSummary(str2);
        EditText editText = lin.getEditText();
        editText.setSelectAllOnFocus(true);
        editText.setSingleLine();
        editText.setImeOptions(3);
        editText.setOnEditorActionListener(new C48849Nc3(lin, 0));
        C48764NaZ.A00(lin, preferenceScreenCreatePreferenceScreen, gkSettingsListActivityLike, 0);
        String str3 = gkSettingsListActivityLike.A00;
        if (str3 != null && str3.length() >= 3) {
            PreferenceCategory preferenceCategory = new PreferenceCategory(gkSettingsListActivityLike.A03());
            preferenceCategory.setTitle(gkSettingsListActivityLike.A00);
            preferenceScreenCreatePreferenceScreen.addPreference(preferenceCategory);
            Iterator itA0z = C18N.A0z(gkSettingsListActivityLike.A05.Aq7());
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                C24750yX.A0F(strA0h);
                String str4 = gkSettingsListActivityLike.A00;
                C24750yX.A0F(str4);
                if (AbstractC18130li.A0V(strA0h, str4, false)) {
                    preferenceScreenCreatePreferenceScreen.addPreference(gkSettingsListActivityLike.A00(strA0h, false));
                }
            }
            Iterator itA0z2 = C18N.A0z(gkSettingsListActivityLike.A06.Aq7());
            while (itA0z2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(itA0z2);
                C24750yX.A0F(strA0h2);
                String str5 = gkSettingsListActivityLike.A00;
                C24750yX.A0F(str5);
                if (AbstractC18130li.A0V(strA0h2, str5, false)) {
                    preferenceScreenCreatePreferenceScreen.addPreference(gkSettingsListActivityLike.A00(strA0h2, true));
                }
            }
        }
        PreferenceCategory preferenceCategory2 = new PreferenceCategory(gkSettingsListActivityLike.A03());
        preferenceCategory2.setTitle("Recently Edited: ");
        preferenceScreenCreatePreferenceScreen.addPreference(preferenceCategory2);
        List list = gkSettingsListActivityLike.A01;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List listA0x = AbstractC93744aC.A0x(AnonymousClass001.A0h(it), ":", 0);
                if (listA0x.isEmpty()) {
                    listA0t = C17700kr.A00;
                } else {
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                    while (listIteratorA0z.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z) != 0) {
                            listA0t = C18P.A0t(listA0x, listIteratorA0z);
                            break;
                        }
                    }
                    listA0t = C17700kr.A00;
                }
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                preferenceScreenCreatePreferenceScreen.addPreference(gkSettingsListActivityLike.A00(strArrA1b[0], C24750yX.areEqual(strArrA1b[1], ConstantsKt.CAMERA_ID_BACK)));
            }
        }
        Preference preference = new Preference(gkSettingsListActivityLike.A03());
        preference.setTitle("Clear");
        C48772Nah.A01(preference, gkSettingsListActivityLike, 0);
        preferenceScreenCreatePreferenceScreen.addPreference(preference);
        ((PreferenceActivity) gkSettingsListActivityLike.A03()).setPreferenceScreen(preferenceScreenCreatePreferenceScreen);
    }

    public static final void A02(GkSettingsListActivityLike gkSettingsListActivityLike, String str, boolean z) {
        C3GK c3gk;
        C1A9 c1a9 = z ? gkSettingsListActivityLike.A08 : gkSettingsListActivityLike.A07;
        synchronized (c1a9) {
            c3gk = c1a9.A01;
            if (c3gk == null) {
                c3gk = new C3GK(c1a9.A06);
                c1a9.A01 = c3gk;
            }
        }
        if (c3gk.A00.get(str) == null) {
            return;
        }
        String strA0Z = AbstractC10760Rg.A0Z(str, z ? ":1" : ":0");
        List list = gkSettingsListActivityLike.A01;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (C24750yX.areEqual(it.next(), strA0Z)) {
                return;
            }
        }
        List list2 = gkSettingsListActivityLike.A01;
        C24750yX.A0F(list2);
        list2.add(0, strA0Z);
        while (true) {
            List list3 = gkSettingsListActivityLike.A01;
            C24750yX.A0F(list3);
            if (list3.size() <= 10) {
                return;
            }
            List list4 = gkSettingsListActivityLike.A01;
            C24750yX.A0F(list4);
            List list5 = gkSettingsListActivityLike.A01;
            C24750yX.A0F(list5);
            list4.remove(AnonymousClass001.A05(list5));
        }
    }

    @Override // p000X.AbstractC46993MZo
    public void A0C() {
        List list = this.A01;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C48c c48cA0A = C273418w.A0A(this.A04);
                C28051Cd c28051CdA0K = C18O.A0K(A09, String.valueOf(i));
                List list2 = this.A01;
                C24750yX.A0F(list2);
                c48cA0A.CkF(c28051CdA0K, C18N.A0w(list2, i));
                c48cA0A.commit();
            }
        }
        super.A0C();
    }

    @Override // p000X.AbstractC46993MZo
    public void A0D(Bundle bundle) {
        List listA0t;
        super.A0D(bundle);
        this.A00 = "";
        this.A01 = AnonymousClass001.A0t();
        C0M4 c0m4 = this.A04.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = A09;
        Set setAvC = fbSharedPreferencesA0R.AvC(c28051Cd);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = setAvC.iterator();
        while (it.hasNext()) {
            String strA02 = ((C4JC) it.next()).A02(c28051Cd);
            C24750yX.A0C(strA02);
            arrayListA0t.add(strA02);
        }
        C0VB.A01(arrayListA0t);
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            String strBGH = C18N.A0R(c0m4).BGH(C18O.A0K(c28051Cd, strA0h));
            if (strBGH == null) {
                strBGH = "";
            }
            List listA04 = AbstractC22352AkD.A0y(":").A04(strBGH, 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA04, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
            }
            String[] strArrA1b = C18N.A1b(listA0t, 0);
            A02(this, strArrA1b[0], C24750yX.areEqual(strArrA1b[1], ConstantsKt.CAMERA_ID_BACK));
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.Co4(C18O.A0K(c28051Cd, strA0h));
            c48cA0U.commit();
        }
        A01(this);
    }
}
