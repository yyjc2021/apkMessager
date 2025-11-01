package com.facebook.messaging.internalprefs;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceGroup;
import android.preference.PreferenceScreen;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbPreferenceActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerBulkReceiveActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerBulkSendActivity;
import com.facebook.messaging.internalprefs.burner.MessengerInternalBurnerHistoryFlowActivity;
import com.facebook.messaging.internalprefs.omnistore.preference.MessengerInternalOmnistoreCollectionInfoActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AbstractC066207a;
import p000X.AbstractC07540Bh;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC41561rs;
import p000X.AbstractC41631rz;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C066307b;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18170lm;
import p000X.C18M;
import p000X.C21742AZd;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C34541GbE;
import p000X.C42385K5n;
import p000X.C48764NaZ;
import p000X.C48773Nai;
import p000X.DialogInterfaceOnClickListenerC48740NQd;
import p000X.ECE;
import p000X.InterfaceC83863v3;
import p000X.K09;
import p000X.LIL;
import p000X.LIN;
import p000X.M2m;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public abstract class MessengerInternalBasePreferenceActivity extends FbPreferenceActivity implements InterfaceC83863v3 {
    public final C0K4 A00;
    public final C0K4 A01;
    public final List A02 = AnonymousClass001.A0t();
    public final List A03 = AnonymousClass001.A0t();

    public MessengerInternalBasePreferenceActivity() {
        Integer num = C0RG.A0C;
        this.A01 = C21742AZd.A00(num, this, 21);
        this.A00 = C21742AZd.A00(num, this, 20);
    }

    public static final String A05(Preference preference) {
        String key = preference.getKey();
        if (key != null) {
            return key;
        }
        CharSequence title = preference.getTitle();
        if (title != null) {
            return title.toString();
        }
        return null;
    }

    public static final void A06(PreferenceScreen preferenceScreen, MessengerInternalBasePreferenceActivity messengerInternalBasePreferenceActivity, String str) {
        String string;
        String string2;
        boolean zA1O = AnonymousClass001.A1O(str.length());
        preferenceScreen.removeAll();
        Iterator it = messengerInternalBasePreferenceActivity.A03.iterator();
        if (zA1O) {
            while (it.hasNext()) {
                preferenceScreen.addPreference((Preference) it.next());
            }
            return;
        }
        while (it.hasNext()) {
            Preference preference = (Preference) it.next();
            CharSequence title = preference.getTitle();
            if (title != null && (string2 = title.toString()) != null && AbstractC18130li.A0V(string2, str, true)) {
                preferenceScreen.addPreference(preference);
            } else if (preference instanceof PreferenceCategory) {
                PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
                int preferenceCount = preferenceGroup.getPreferenceCount();
                for (int i = 0; i < preferenceCount; i++) {
                    Preference preference2 = preferenceGroup.getPreference(i);
                    C24750yX.A0C(preference2);
                    CharSequence title2 = preference2.getTitle();
                    if (title2 != null && (string = title2.toString()) != null && AbstractC18130li.A0V(string, str, true)) {
                        preferenceScreen.addPreference(preference2);
                    }
                }
            }
        }
    }

    public static final void A07(MessengerInternalBasePreferenceActivity messengerInternalBasePreferenceActivity) {
        Set setA0x;
        int i;
        try {
            Set<String> setKeySet = ((SharedPreferences) messengerInternalBasePreferenceActivity.A01.getValue()).getAll().keySet();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (String str : setKeySet) {
                if (str instanceof String) {
                    arrayListA0t.add(str);
                }
            }
            setA0x = AbstractC12100Xa.A0x(arrayListA0t);
        } catch (Exception unused) {
            setA0x = C18170lm.A00;
        }
        List list = messengerInternalBasePreferenceActivity.A03;
        list.clear();
        C0K4 c0k4 = messengerInternalBasePreferenceActivity.A00;
        ((PreferenceGroup) c0k4.getValue()).removeAll();
        List list2 = messengerInternalBasePreferenceActivity.A02;
        Iterator it = list2.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Preference preference = (Preference) it.next();
            if (preference instanceof PreferenceCategory) {
                PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
                int preferenceCount = preferenceGroup.getPreferenceCount();
                while (i < preferenceCount) {
                    Preference preference2 = preferenceGroup.getPreference(i);
                    C24750yX.A0F(preference2);
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) c0k4.getValue();
                    String strA05 = A05(preference2);
                    if (strA05 != null && setA0x.contains(strA05)) {
                        preferenceGroup2.addPreference(preference2);
                    }
                    i++;
                }
            } else {
                PreferenceGroup preferenceGroup3 = (PreferenceGroup) c0k4.getValue();
                String strA052 = A05(preference);
                if (strA052 != null && setA0x.contains(strA052)) {
                    preferenceGroup3.addPreference(preference);
                }
            }
        }
        if (((PreferenceGroup) c0k4.getValue()).getPreferenceCount() == 0 && C24750yX.areEqual(AnonymousClass001.A0X(messengerInternalBasePreferenceActivity), C18M.A00(796))) {
            C0K4 c0k42 = messengerInternalBasePreferenceActivity.A01;
            int i2 = ((SharedPreferences) c0k42.getValue()).getInt("max_onboarding_count_key", 0);
            if (i2 < 5) {
                ((SharedPreferences) c0k42.getValue()).edit().putInt("max_onboarding_count_key", i2 + 1).apply();
                i = 1;
                Preference preference3 = new Preference(messengerInternalBasePreferenceActivity);
                preference3.setSummary("Long press any preference to pin it!");
                ((PreferenceGroup) c0k4.getValue()).addPreference(preference3);
            }
        }
        if (((PreferenceGroup) c0k4.getValue()).getPreferenceCount() > 0 || i != 0) {
            list.add(c0k4.getValue());
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj : list2) {
            if (!C24750yX.areEqual(((Preference) obj).getKey(), AbstractC165597oP.A00(682))) {
                arrayListA0t2.add(obj);
            }
        }
        list.addAll(arrayListA0t2);
        View viewFindViewById = messengerInternalBasePreferenceActivity.findViewById(R.id._name_removed__res_0x7f0b13c4);
        C24750yX.A0C(viewFindViewById);
        PreferenceScreen preferenceScreen = messengerInternalBasePreferenceActivity.getPreferenceScreen();
        C24750yX.A0C(preferenceScreen);
        A06(preferenceScreen, messengerInternalBasePreferenceActivity, AbstractC22356AkH.A0p(((SearchView) viewFindViewById).mSearchSrcTextView));
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity
    public void A0F(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.A0F(bundle);
        setContentView(C01932._name_removed__res_0x7f1e05b1);
        View viewA00 = AbstractC07540Bh.A00(this, R.id._name_removed__res_0x7f0b1731);
        C24750yX.A0K(viewA00, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) viewA00;
        toolbar.A0S(getTitle().toString());
        ViewOnClickListenerC48818NbV.A02(toolbar, this, 80);
        if (AbstractC41561rs.A01(this)) {
            AbstractC41631rz.A00(toolbar, new C42385K5n(toolbar, 0));
        }
        PreferenceScreen preferenceScreenA00 = FbPreferenceActivity.A00(this);
        setPreferenceScreen(preferenceScreenA00);
        C0K4 c0k4 = this.A00;
        preferenceScreenA00.addPreference((Preference) c0k4.getValue());
        A0G(preferenceScreenA00);
        ((Preference) c0k4.getValue()).setOrder(-1);
        List list = this.A02;
        C066307b c066307bA09 = AbstractC066207a.A09(0, preferenceScreenA00.getPreferenceCount());
        ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
        Iterator it = c066307bA09.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(preferenceScreenA00.getPreference(AbstractC22352AkD.A03(it)));
        }
        list.addAll(arrayListA1R);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b13c4);
        C24750yX.A0C(viewFindViewById);
        SearchView searchView = (SearchView) viewFindViewById;
        Field declaredField = Class.forName(AnonymousClass001.A0Y(searchView)).getDeclaredField("mSearchSrcTextView");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(searchView);
        C24750yX.A0K(obj, ECE.A00(185));
        TextView textView = (TextView) obj;
        textView.setTextColor(-16777216);
        SpannableString spannableString = new SpannableString(AbstractC76793hO.A00(53));
        spannableString.setSpan(new ForegroundColorSpan(-7829368), 0, 6, 18);
        textView.setHint(spannableString);
        searchView.mOnQueryChangeListener = new C34541GbE(preferenceScreenA00, this, 0);
        searchView.setOnClickListener(new K09(searchView, 57));
        A07(this);
        final ListView listView = (ListView) findViewById(android.R.id.list);
        if (listView != null) {
            listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: com.facebook.messaging.internalprefs.MessengerInternalBasePreferenceActivity$setupLongPressOnViews$1
                @Override // android.widget.AdapterView.OnItemLongClickListener
                public final boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
                    Preference preference;
                    ListAdapter adapter = listView.getAdapter();
                    Object item = adapter != null ? adapter.getItem(i) : null;
                    if (!(item instanceof Preference) || (preference = (Preference) item) == null) {
                        return true;
                    }
                    MessengerInternalBasePreferenceActivity messengerInternalBasePreferenceActivity = this;
                    if (MessengerInternalBasePreferenceActivity.A05(preference) == null) {
                        return true;
                    }
                    String strA05 = MessengerInternalBasePreferenceActivity.A05(preference);
                    boolean z = strA05 == null ? false : ((SharedPreferences) messengerInternalBasePreferenceActivity.A01.getValue()).getBoolean(strA05, false);
                    C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(messengerInternalBasePreferenceActivity);
                    c23061AwOA0b.A0P(preference.getTitle());
                    c23061AwOA0b.A0N(new DialogInterfaceOnClickListenerC48740NQd(1, preference, messengerInternalBasePreferenceActivity, z), new String[]{z ? "\u1f4cc Unpin preference" : "\u1f4cc Pin preference", "Cancel"});
                    AbstractC22355AkG.A17(c23061AwOA0b);
                    return true;
                }
            });
        }
    }

    public void A0G(PreferenceScreen preferenceScreen) {
        if (this instanceof MessengerInternalOmnistoreCollectionInfoActivity) {
            C24750yX.A0G(preferenceScreen, 0);
            ((MessengerInternalOmnistoreCollectionInfoActivity) this).A00 = preferenceScreen;
            return;
        }
        MessengerInternalBurnerActivity messengerInternalBurnerActivity = (MessengerInternalBurnerActivity) this;
        C24750yX.A0G(preferenceScreen, 0);
        C273418w c273418wA02 = AbstractC29061Hl.A02(AbstractC22360AkL.A0J(messengerInternalBurnerActivity, messengerInternalBurnerActivity.A07), 16585);
        Preference preference = new Preference(messengerInternalBurnerActivity);
        boolean z = messengerInternalBurnerActivity instanceof MessengerInternalBurnerHistoryFlowActivity;
        preference.setSummary(z ? "Burner history flow will fetch messages for a thread from server" : messengerInternalBurnerActivity instanceof MessengerInternalBurnerBulkSendActivity ? "Bulk send messages using the Burner load testing service" : "Bulk receive messages using the Burner load testing service");
        preferenceScreen.addPreference(preference);
        if (z) {
            LIN lin = new LIN(messengerInternalBurnerActivity);
            lin.setTitle("Thread Id");
            lin.setText(String.valueOf(messengerInternalBurnerActivity.A05));
            FbPreferenceActivity.A02(lin, String.valueOf(messengerInternalBurnerActivity.A05));
            FbPreferenceActivity.A03(lin, preferenceScreen, messengerInternalBurnerActivity, 2);
        }
        LIN lin2 = new LIN(messengerInternalBurnerActivity);
        lin2.setTitle("Messages Count");
        lin2.setText(String.valueOf(messengerInternalBurnerActivity.A01));
        FbPreferenceActivity.A02(lin2, String.valueOf(messengerInternalBurnerActivity.A01));
        FbPreferenceActivity.A03(lin2, preferenceScreen, messengerInternalBurnerActivity, 3);
        boolean z2 = messengerInternalBurnerActivity instanceof MessengerInternalBurnerBulkReceiveActivity;
        if (z2) {
            LIN lin3 = new LIN(messengerInternalBurnerActivity);
            lin3.setTitle("Thread Count");
            lin3.setText(String.valueOf(messengerInternalBurnerActivity.A02));
            FbPreferenceActivity.A02(lin3, String.valueOf(messengerInternalBurnerActivity.A02));
            FbPreferenceActivity.A03(lin3, preferenceScreen, messengerInternalBurnerActivity, 4);
        }
        boolean z3 = messengerInternalBurnerActivity instanceof MessengerInternalBurnerBulkSendActivity;
        if (z3 || z2) {
            M2m m2m = new M2m(messengerInternalBurnerActivity);
            m2m.setTitle("Message type");
            m2m.setDefaultValue(MessengerInternalBurnerActivity.A09(C0RG.A00));
            String[] strArr = messengerInternalBurnerActivity.A08;
            m2m.setEntries(strArr);
            m2m.setEntryValues(strArr);
            C48764NaZ.A00(m2m, preferenceScreen, messengerInternalBurnerActivity, 2);
        }
        if (!z3) {
            if (z2) {
            }
            Preference preference2 = new Preference(messengerInternalBurnerActivity);
            preference2.setTitle("Run");
            preference2.setSummary("Starts Burner job");
            C48773Nai.A01(preference2, messengerInternalBurnerActivity, c273418wA02, 3);
            preferenceScreen.addPreference(preference2);
        }
        LIN lin4 = new LIN(messengerInternalBurnerActivity);
        lin4.setTitle("Attachments per message");
        lin4.setText(String.valueOf(messengerInternalBurnerActivity.A00));
        FbPreferenceActivity.A02(lin4, String.valueOf(messengerInternalBurnerActivity.A00));
        FbPreferenceActivity.A03(lin4, preferenceScreen, messengerInternalBurnerActivity, 5);
        LIL lil = new LIL(messengerInternalBurnerActivity);
        lil.setTitle("E2EE");
        lil.setSummary("End to End Encrypted");
        lil.setDefaultValue(Boolean.valueOf(messengerInternalBurnerActivity.A06));
        C48764NaZ.A00(lil, preferenceScreen, messengerInternalBurnerActivity, 3);
        if (z3) {
            LIN lin5 = new LIN(messengerInternalBurnerActivity);
            lin5.setTitle("Media ID");
            lin5.setText(String.valueOf(messengerInternalBurnerActivity.A04));
            FbPreferenceActivity.A02(lin5, String.valueOf(messengerInternalBurnerActivity.A04));
            FbPreferenceActivity.A03(lin5, preferenceScreen, messengerInternalBurnerActivity, 6);
        }
        Preference preference22 = new Preference(messengerInternalBurnerActivity);
        preference22.setTitle("Run");
        preference22.setSummary("Starts Burner job");
        C48773Nai.A01(preference22, messengerInternalBurnerActivity, c273418wA02, 3);
        preferenceScreen.addPreference(preference22);
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        if (findViewById(android.R.id.list) != null) {
            super.onContentChanged();
        }
    }

    @Override // com.facebook.base.activity.FbPreferenceActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(905451635);
        super.onPause();
        InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(this);
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            AbstractC22359AkK.A1A(currentFocus, inputMethodManagerA07);
        }
        C0DX.A07(-1761536784, iA00);
    }
}
