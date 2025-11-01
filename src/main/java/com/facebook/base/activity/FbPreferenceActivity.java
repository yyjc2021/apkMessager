package com.facebook.base.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.preference.EditTextPreference;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.preference.PreferenceCategory;
import android.preference.PreferenceGroup;
import android.preference.PreferenceScreen;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.abtest.gkprefs.GkSettingsListActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.device_id.debug.FamilyDeviceIdPreferencesActivity;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.messaging.internalprefs.MessengerInternalBasePreferenceActivity;
import com.facebook.offlineexperimentbase.fdid.p081fb.internalsettings.FdidOfflineExperimentDetailPreferencesActivity;
import com.facebook.offlineexperimentbase.fdid.p081fb.internalsettings.FdidOfflineExperimentPreferencesActivity;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.secure.intentswitchoff.ActivityIntentSwitchOffDI;
import com.facebook.zero.internal.ZeroInternSettingsActivity;
import com.google.common.base.Preconditions;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36438HSt;
import p000X.AbstractC40881qX;
import p000X.AbstractC41551rr;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC46993MZo;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass071;
import p000X.C07S;
import p000X.C08M;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1Ee;
import p000X.C1Za;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27801Bb;
import p000X.C28231Dh;
import p000X.C28251Dj;
import p000X.C32371Zp;
import p000X.C32660FTz;
import p000X.C32683FVz;
import p000X.C33721cX;
import p000X.C41684Jll;
import p000X.C45151LTf;
import p000X.C48763NaY;
import p000X.C48764NaZ;
import p000X.C48B;
import p000X.C4F2;
import p000X.C4GX;
import p000X.C4IX;
import p000X.C4J4;
import p000X.C6UO;
import p000X.C84163ve;
import p000X.ECF;
import p000X.ECH;
import p000X.FTo;
import p000X.FW0;
import p000X.InterfaceC058803j;
import p000X.LBH;
import p000X.LBI;
import p000X.LBJ;
import p000X.LIO;
import p000X.LIh;
import p000X.LIi;
import p000X.NPP;
import p000X.Nc4;
import p000X.OZ3;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class FbPreferenceActivity extends PreferenceActivity implements C4IX, InterfaceC058803j, C48B, C1Ee {
    public boolean A00;
    public C07S A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public final AnonymousClass071 A0A = new AnonymousClass071();
    public final C273418w A06 = C273518x.A00(115078);
    public final C273418w A08 = C273518x.A00(131140);
    public final C273418w A05 = C273518x.A00(6);
    public final C273418w A09 = C273518x.A00(65574);
    public final C273418w A07 = C273318u.A00(101356);

    public static PreferenceScreen A00(PreferenceActivity preferenceActivity) {
        return preferenceActivity.getPreferenceManager().createPreferenceScreen(preferenceActivity);
    }

    public static void A01() {
        C24750yX.A0O("listenerDispatcher");
        throw C0RU.createAndThrow();
    }

    public static void A02(EditTextPreference editTextPreference, CharSequence charSequence) {
        editTextPreference.setSummary(charSequence);
        editTextPreference.setPositiveButtonText("Set");
        editTextPreference.getEditText().setInputType(2);
    }

    public static void A03(Preference preference, PreferenceGroup preferenceGroup, Object obj, int i) {
        preference.setOnPreferenceChangeListener(new C48763NaY(preference, obj, i));
        preferenceGroup.addPreference(preference);
    }

    public static void A04(PreferenceGroup preferenceGroup, C0M4 c0m4) {
        Preconditions.checkNotNull(c0m4);
        preferenceGroup.addPreference((Preference) c0m4.get());
    }

    public final C0X0 A0E() {
        C07S c07s = this.A01;
        if (c07s == null) {
            C24750yX.A0O("fragments");
            throw C0RU.createAndThrow();
        }
        C0X0 c0x0 = c07s.A00.A03;
        C24750yX.A0C(c0x0);
        return c0x0;
    }

    public void A0F(Bundle bundle) {
        if (AbstractC40881qX.A00(this)) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new Nc4(this));
        }
    }

    @Override // p000X.C4IX
    public void A5G(C4GX c4gx) {
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0a(c4gx);
    }

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A0A.A00(obj);
    }

    @Override // p000X.C48B
    public boolean BQw(Throwable th) {
        C24750yX.A0G(th, 0);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj != null) {
            return ((C1Za) obj).A0h(th);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.C1Ee
    public void CmF(C4J4 c4j4) {
        C24750yX.A0G(c4j4, 0);
        C84163ve c84163ve = (C84163ve) C273418w.A0D(this.A07);
        if (c84163ve == null) {
            throw AnonymousClass001.A0O();
        }
        c84163ve.A01(c4j4);
    }

    @Override // p000X.C4IX
    public void Co8(C4GX c4gx) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        this.A0A.A01(obj, obj2);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        C24750yX.A0G(context, 0);
        super.attachBaseContext(context);
        this.A03 = C273318u.A01(this, 65676);
        this.A04 = AbstractC29061Hl.A02(C18P.A0K(), 67005);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AbstractC93754aD.A1K(str, printWriter);
        if (NPP.A04(printWriter, str, strArr)) {
            return;
        }
        super.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A08();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resourcesA06 = AbstractC93744aC.A06(this.A09);
        if (resourcesA06 != null) {
            return resourcesA06;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // android.preference.PreferenceActivity
    public boolean isValidFragment(String str) {
        return true;
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0T(i, i2, intent);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        C24750yX.A0G(theme, 0);
        super.onApplyThemeResource(theme, i, z);
        C0M4 c0m4 = this.A04;
        if (c0m4 != null) {
            Object obj = c0m4.get();
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C32371Zp c32371Zp = (C32371Zp) obj;
            Resources[] resourcesArr = {super.getResources(), getResources()};
            boolean zA06 = c32371Zp.A06();
            Arrays.copyOf(resourcesArr, 2);
            c32371Zp.A04(theme, zA06);
            C0M4 c0m42 = this.A04;
            if (c0m42 != null) {
                Object obj2 = c0m42.get();
                if (obj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Resources.Theme theme2 = getApplicationContext().getTheme();
                C24750yX.A0C(theme2);
                ((C32371Zp) obj2).A03(theme2);
                C0M4 c0m43 = this.A04;
                if (c0m43 != null) {
                    Object obj3 = c0m43.get();
                    if (obj3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ((C32371Zp) obj3).A06();
                    return;
                }
            }
        }
        C24750yX.A0O("themePreferences");
        throw C0RU.createAndThrow();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        if (((C1Za) obj).A0d()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0B();
    }

    @Override // android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        super.onContentChanged();
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00f9 A[PHI: r9
      0x00f9: PHI (r9v1 java.lang.String) = 
      (r9v0 java.lang.String)
      (r9v0 java.lang.String)
      (r9v2 java.lang.String)
      (r9v0 java.lang.String)
      (r9v0 java.lang.String)
     binds: [B:111:0x001e, B:123:0x00c4, B:132:0x00f7, B:142:0x02b5, B:149:0x02d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x011b  */
    @Override // android.preference.PreferenceActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws IOException {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        C07S c07s;
        AbstractC46993MZo abstractC46993MZo;
        GkSettingsListActivity gkSettingsListActivity;
        int i2;
        int iA00 = C0DX.A00(689103318);
        this.A02 = AbstractC22361AkM.A0B(this);
        Intent intent = getIntent();
        intent.putExtra(":android:show_fragment", (String) null);
        setIntent(intent);
        C0M4 c0m4 = this.A03;
        String str = "listenerDispatcher";
        if (c0m4 != null) {
            Object obj = c0m4.get();
            if (obj != null) {
                ((C1Za) obj).A00 = this;
                C45151LTf c45151LTf = new C45151LTf(new ContextWrapper(this));
                c45151LTf.A00 = this;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C07S c07s2 = new C07S(c45151LTf);
                this.A01 = c07s2;
                c07s2.A01();
                if (this instanceof PaymentsPreferenceActivity) {
                    PaymentsPreferenceActivity paymentsPreferenceActivity = (PaymentsPreferenceActivity) this;
                    paymentsPreferenceActivity.A03 = AbstractC36438HSt.A0Z(paymentsPreferenceActivity);
                    paymentsPreferenceActivity.A0C = (C4F2) C272118f.A01(66247);
                    paymentsPreferenceActivity.A0A = AbstractC44811L6q.A0E();
                    paymentsPreferenceActivity.A06 = AbstractC93744aC.A0H();
                    paymentsPreferenceActivity.A0G = ECH.A17();
                    paymentsPreferenceActivity.A09 = AbstractC44814L6t.A0I();
                    paymentsPreferenceActivity.A08 = C271918d.A00(68409);
                    paymentsPreferenceActivity.A07 = C271818c.A00(66220);
                    paymentsPreferenceActivity.A05 = (C28251Dj) C28231Dh.A01(paymentsPreferenceActivity, 66847);
                    ((C6UO) paymentsPreferenceActivity.A0M.get()).A02(paymentsPreferenceActivity.A03, LBH.A0P, LBI.PAYMENT_SETTING, LBJ.A01);
                    ((FBPayMessengerConfig) paymentsPreferenceActivity.A0L.get()).A01();
                }
                if (isFinishing()) {
                    super.onCreate(bundle);
                    i2 = -1905956429;
                } else {
                    C0M4 c0m42 = this.A03;
                    if (c0m42 != null) {
                        Object obj2 = c0m42.get();
                        if (obj2 != null) {
                            ((C1Za) obj2).A0f(bundle);
                            boolean zIsFinishing = isFinishing();
                            super.onCreate(bundle);
                            if (zIsFinishing) {
                                i2 = 216010201;
                            } else if (bundle != null) {
                                Parcelable parcelable = bundle.getParcelable(AnonymousClass000.A00(201));
                                C07S c07s3 = this.A01;
                                if (c07s3 != null) {
                                    C0X0 c0x0 = c07s3.A00.A03;
                                    if (c0x0.A05 instanceof ViewModelStoreOwner) {
                                        C0X0.A0J(c0x0, AnonymousClass001.A0P("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
                                    } else {
                                        C08M c08m = c0x0.A06;
                                        c08m.A03.clear();
                                        c08m.A02.clear();
                                        c08m.A04.clear();
                                        c0x0.A10(parcelable);
                                        c07s = this.A01;
                                        if (c07s != null) {
                                            c07s.A00.A03.A0l();
                                            if (this instanceof ZeroInternSettingsActivity) {
                                                ZeroInternSettingsActivity zeroInternSettingsActivity = (ZeroInternSettingsActivity) this;
                                                zeroInternSettingsActivity.A00 = AbstractC36438HSt.A0Z(zeroInternSettingsActivity);
                                                zeroInternSettingsActivity.A02 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132310);
                                                zeroInternSettingsActivity.A01 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132311);
                                                zeroInternSettingsActivity.A07 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 131718);
                                                zeroInternSettingsActivity.A08 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132676);
                                                zeroInternSettingsActivity.A0B = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 131717);
                                                zeroInternSettingsActivity.A06 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 131702);
                                                zeroInternSettingsActivity.A0C = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132308);
                                                zeroInternSettingsActivity.A03 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132281);
                                                zeroInternSettingsActivity.A04 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132309);
                                                zeroInternSettingsActivity.A09 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132307);
                                                zeroInternSettingsActivity.A0E = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 163880);
                                                zeroInternSettingsActivity.A0D = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 163881);
                                                zeroInternSettingsActivity.A0F = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 163882);
                                                zeroInternSettingsActivity.A0G = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132754);
                                                zeroInternSettingsActivity.A0H = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 163884);
                                                zeroInternSettingsActivity.A0A = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 163883);
                                                zeroInternSettingsActivity.A0I = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 131701);
                                                zeroInternSettingsActivity.A0J = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132755);
                                                zeroInternSettingsActivity.A0L = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 131913);
                                                zeroInternSettingsActivity.A0K = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 163879);
                                                zeroInternSettingsActivity.A05 = AbstractC22352AkD.A0J(zeroInternSettingsActivity, 132736);
                                                zeroInternSettingsActivity.setTitle("Zero Rating Settings");
                                                PreferenceScreen preferenceScreenA00 = A00(zeroInternSettingsActivity);
                                                zeroInternSettingsActivity.setPreferenceScreen(preferenceScreenA00);
                                                PreferenceCategory preferenceCategory = new PreferenceCategory(zeroInternSettingsActivity);
                                                preferenceCategory.setTitle(2132024305);
                                                preferenceScreenA00.addPreference(preferenceCategory);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0L);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0K);
                                                FbUserSession fbUserSession = zeroInternSettingsActivity.A00;
                                                Preconditions.checkNotNull(fbUserSession);
                                                preferenceCategory.addPreference(new LIh(fbUserSession, zeroInternSettingsActivity));
                                                FbUserSession fbUserSession2 = zeroInternSettingsActivity.A00;
                                                Preconditions.checkNotNull(fbUserSession2);
                                                preferenceCategory.addPreference(new LIi(fbUserSession2, zeroInternSettingsActivity));
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0J);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0F);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0E);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0D);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A07);
                                                LIO lio = new LIO(zeroInternSettingsActivity);
                                                lio.A02 = C18N.A0S(AbstractC28041Cc.A05, "zero/clear_featurekey_counter_hist");
                                                lio.setTitle("Clear Zero Feature Key Counter");
                                                lio.getEditText().setSingleLine(true);
                                                lio.getEditText().setHint("Enter zero feature key to be reset");
                                                C48764NaZ.A00(lio, preferenceCategory, zeroInternSettingsActivity, 6);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0I);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A02);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A01);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0B);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A06);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0C);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0G);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A08);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0H);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A0A);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A03);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A04);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A09);
                                                A04(preferenceCategory, zeroInternSettingsActivity.A05);
                                            } else {
                                                if (this instanceof FdidOfflineExperimentPreferencesActivity) {
                                                    FdidOfflineExperimentPreferencesActivity fdidOfflineExperimentPreferencesActivity = (FdidOfflineExperimentPreferencesActivity) this;
                                                    try {
                                                        ((C33721cX) fdidOfflineExperimentPreferencesActivity.A01.get()).A00("com.facebook.offlineexperimentbase.fdid.fb.internalsettings.FdidOfflineExperimentPreferencesActivity");
                                                        abstractC46993MZo = (AbstractC46993MZo) ((FW0) AbstractC272018e.A07(fdidOfflineExperimentPreferencesActivity, 99054)).A00.get();
                                                        fdidOfflineExperimentPreferencesActivity.A00 = abstractC46993MZo;
                                                        gkSettingsListActivity = fdidOfflineExperimentPreferencesActivity;
                                                    } catch (RuntimeException e) {
                                                        throw C18N.A0r("Failed to load module for activity: FdidOfflineExperimentPreferencesActivity", e);
                                                    }
                                                } else if (this instanceof FdidOfflineExperimentDetailPreferencesActivity) {
                                                    FdidOfflineExperimentDetailPreferencesActivity fdidOfflineExperimentDetailPreferencesActivity = (FdidOfflineExperimentDetailPreferencesActivity) this;
                                                    try {
                                                        ((C33721cX) fdidOfflineExperimentDetailPreferencesActivity.A01.get()).A00("com.facebook.offlineexperimentbase.fdid.fb.internalsettings.FdidOfflineExperimentDetailPreferencesActivity");
                                                        abstractC46993MZo = (AbstractC46993MZo) ((C32683FVz) AbstractC272018e.A07(fdidOfflineExperimentDetailPreferencesActivity, 99055)).A00.get();
                                                        fdidOfflineExperimentDetailPreferencesActivity.A00 = abstractC46993MZo;
                                                        gkSettingsListActivity = fdidOfflineExperimentDetailPreferencesActivity;
                                                    } catch (RuntimeException e2) {
                                                        throw C18N.A0r("Failed to load module for activity: FdidOfflineExperimentDetailPreferencesActivity", e2);
                                                    }
                                                } else if (this instanceof FamilyDeviceIdPreferencesActivity) {
                                                    FamilyDeviceIdPreferencesActivity familyDeviceIdPreferencesActivity = (FamilyDeviceIdPreferencesActivity) this;
                                                    try {
                                                        ((C33721cX) familyDeviceIdPreferencesActivity.A01.get()).A00("com.facebook.device_id.debug.FamilyDeviceIdPreferencesActivity");
                                                        abstractC46993MZo = (AbstractC46993MZo) ((C32660FTz) AbstractC272018e.A07(familyDeviceIdPreferencesActivity, 99050)).A00.get();
                                                        familyDeviceIdPreferencesActivity.A00 = abstractC46993MZo;
                                                        gkSettingsListActivity = familyDeviceIdPreferencesActivity;
                                                    } catch (RuntimeException e3) {
                                                        throw C18N.A0r("Failed to load module for activity: FamilyDeviceIdPreferencesActivity", e3);
                                                    }
                                                } else if (this instanceof GkSettingsListActivity) {
                                                    GkSettingsListActivity gkSettingsListActivity2 = (GkSettingsListActivity) this;
                                                    try {
                                                        ((C33721cX) gkSettingsListActivity2.A01.get()).A00("com.facebook.abtest.gkprefs.GkSettingsListActivity");
                                                        abstractC46993MZo = (AbstractC46993MZo) ((FTo) AbstractC272018e.A07(gkSettingsListActivity2, 99049)).A00.get();
                                                        gkSettingsListActivity2.A00 = abstractC46993MZo;
                                                        gkSettingsListActivity = gkSettingsListActivity2;
                                                    } catch (RuntimeException e4) {
                                                        throw C18N.A0r("Failed to load module for activity: GkSettingsListActivity", e4);
                                                    }
                                                }
                                                abstractC46993MZo.A00 = gkSettingsListActivity;
                                                abstractC46993MZo.A01 = gkSettingsListActivity;
                                                if (gkSettingsListActivity == null) {
                                                    str = "proxy";
                                                    C24750yX.A0O(str);
                                                } else {
                                                    gkSettingsListActivity.BrM(bundle);
                                                }
                                            }
                                            C0M4 c0m43 = this.A03;
                                            if (c0m43 != null) {
                                                Object obj3 = c0m43.get();
                                                if (obj3 != null) {
                                                    ((C1Za) obj3).A0e();
                                                    if (isFinishing()) {
                                                        i2 = -1833150891;
                                                    } else {
                                                        A0F(bundle);
                                                        C0M4 c0m44 = this.A03;
                                                        if (c0m44 != null) {
                                                            Object obj4 = c0m44.get();
                                                            if (obj4 != null) {
                                                                ((C1Za) obj4).A09();
                                                                C07S c07s4 = this.A01;
                                                                if (c07s4 != null) {
                                                                    c07s4.A00.A03.A0j();
                                                                    AbstractC272018e.A05(65677);
                                                                    if (C273418w.A0D(this.A08) != null) {
                                                                        AbstractC41551rr.A03(this, !(this instanceof MessengerInternalBasePreferenceActivity));
                                                                        i2 = 1957517098;
                                                                    } else {
                                                                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                                        i = -389290499;
                                                                    }
                                                                }
                                                            } else {
                                                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                                i = 1695045051;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                    i = 1288817031;
                                                }
                                            }
                                            C24750yX.A0O(str);
                                        }
                                        C24750yX.A0O("fragments");
                                    }
                                } else {
                                    C24750yX.A0O("fragments");
                                }
                            } else {
                                c07s = this.A01;
                                if (c07s != null) {
                                }
                                C24750yX.A0O("fragments");
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = -1002313036;
                        }
                    }
                }
                C0DX.A07(i2, iA00);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 753717706;
            C0DX.A07(i, iA00);
            throw illegalStateExceptionA0P;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.app.Activity
    public Dialog onCreateDialog(int i) {
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0D();
        Dialog dialogOnCreateDialog = super.onCreateDialog(i);
        C24750yX.A0C(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        C24750yX.A0G(menu, 0);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0Y(menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA00 = C0DX.A00(1726503207);
        try {
            C84163ve c84163ve = (C84163ve) C273418w.A0D(this.A07);
            if (c84163ve != null) {
                c84163ve.A00();
                C07S c07s = this.A01;
                if (c07s == null) {
                    C24750yX.A0O("fragments");
                } else {
                    c07s.A00.A03.A0m();
                    C0M4 c0m4 = this.A03;
                    if (c0m4 == null) {
                        A01();
                    } else {
                        Object obj = c0m4.get();
                        if (obj != null) {
                            ((C1Za) obj).A0E();
                            super.onDestroy();
                            C0DX.A07(-866255619, iA00);
                            return;
                        }
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = 774290948;
                    }
                }
                throw C0RU.createAndThrow();
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 195450378;
            C0DX.A07(i, iA00);
            throw illegalStateExceptionA0P;
        } catch (Throwable th) {
            super.onDestroy();
            C0DX.A07(1915473327, iA00);
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        Boolean boolA06 = ((C1Za) obj).A06(keyEvent, i);
        return boolA06 != null ? boolA06.booleanValue() : super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        if (i == 4) {
            if (this.A02 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            if (C18N.A1X(C1CO.A03(), 72339296649347637L)) {
                onBackPressed();
                return true;
            }
        }
        return super.onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        Boolean boolA07 = ((C1Za) obj).A07(keyEvent, i);
        return boolA07 != null ? boolA07.booleanValue() : super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // android.preference.PreferenceActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNewIntent(Intent intent) {
        AbstractC46993MZo abstractC46993MZo;
        GkSettingsListActivity gkSettingsListActivity;
        C24750yX.A0G(intent, 0);
        ((ActivityIntentSwitchOffDI) C273418w.A0D(this.A05)).A07(this, intent);
        super.onNewIntent(intent);
        if (isFinishing()) {
            C41684Jll c41684Jll = (C41684Jll) C273418w.A0D(this.A06);
            if (c41684Jll == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!c41684Jll.A00(getClass())) {
                return;
            }
        }
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ((C1Za) obj).A0V(intent);
        this.A00 = false;
        if (this instanceof FdidOfflineExperimentPreferencesActivity) {
            FdidOfflineExperimentPreferencesActivity fdidOfflineExperimentPreferencesActivity = (FdidOfflineExperimentPreferencesActivity) this;
            abstractC46993MZo = fdidOfflineExperimentPreferencesActivity.A00;
            gkSettingsListActivity = fdidOfflineExperimentPreferencesActivity;
        } else if (this instanceof FdidOfflineExperimentDetailPreferencesActivity) {
            FdidOfflineExperimentDetailPreferencesActivity fdidOfflineExperimentDetailPreferencesActivity = (FdidOfflineExperimentDetailPreferencesActivity) this;
            abstractC46993MZo = fdidOfflineExperimentDetailPreferencesActivity.A00;
            gkSettingsListActivity = fdidOfflineExperimentDetailPreferencesActivity;
        } else if (this instanceof FamilyDeviceIdPreferencesActivity) {
            FamilyDeviceIdPreferencesActivity familyDeviceIdPreferencesActivity = (FamilyDeviceIdPreferencesActivity) this;
            abstractC46993MZo = familyDeviceIdPreferencesActivity.A00;
            gkSettingsListActivity = familyDeviceIdPreferencesActivity;
        } else if (!(this instanceof GkSettingsListActivity)) {
            this.A00 = true;
            if (this.A00) {
                throw AnonymousClass001.A0P("onActivityNewIntent didn't call super.onActivityNewIntent()");
            }
            return;
        } else {
            GkSettingsListActivity gkSettingsListActivity2 = (GkSettingsListActivity) this;
            abstractC46993MZo = gkSettingsListActivity2.A00;
            gkSettingsListActivity = gkSettingsListActivity2;
        }
        if (abstractC46993MZo != null) {
            OZ3 oz3 = abstractC46993MZo.A01;
            if (oz3 == null) {
                C24750yX.A0O("proxy");
                throw C0RU.createAndThrow();
            }
            oz3.Bnv(intent);
        } else {
            ((FbPreferenceActivity) gkSettingsListActivity).A00 = true;
        }
        if (this.A00) {
        }
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        C24750yX.A0G(menuItem, 0);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        if (((C1Za) obj).A0g(menuItem)) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public void onPause() {
        String str;
        int iA00 = C0DX.A00(-2049975918);
        super.onPause();
        C07S c07s = this.A01;
        if (c07s == null) {
            str = "fragments";
        } else {
            C0X0.A0I(c07s.A00.A03, 5);
            C0M4 c0m4 = this.A03;
            if (c0m4 != null) {
                Object obj = c0m4.get();
                if (obj != null) {
                    ((C1Za) obj).A0G();
                    C0DX.A07(-253616198, iA00);
                    return;
                } else {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A07(1415052601, iA00);
                    throw illegalStateExceptionA0O;
                }
            }
            str = "listenerDispatcher";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        C24750yX.A0G(configuration, 1);
        super.onPictureInPictureModeChanged(z, configuration);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0c(z);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        String str;
        super.onPostCreate(bundle);
        C27801Bb c27801BbA0U = ECF.A0U(this, 66030);
        if (this.A02 == null) {
            str = "fbUserSession";
        } else {
            if (C18N.A1X(C1CO.A03(), 72339777685556071L)) {
                c27801BbA0U.get();
            }
            C0M4 c0m4 = this.A03;
            if (c0m4 != null) {
                Object obj = c0m4.get();
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                ((C1Za) obj).A0W(bundle);
                return;
            }
            str = "listenerDispatcher";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.app.Activity
    public void onPrepareDialog(int i, Dialog dialog) {
        C24750yX.A0G(dialog, 1);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0H();
        super.onPrepareDialog(i, dialog);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        C24750yX.A0G(menu, 0);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0I();
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public void onResume() {
        String str;
        int iA00 = C0DX.A00(-816112255);
        super.onResume();
        C07S c07s = this.A01;
        if (c07s == null) {
            str = "fragments";
        } else {
            c07s.A00.A03.A0p();
            C0M4 c0m4 = this.A03;
            if (c0m4 != null) {
                Object obj = c0m4.get();
                if (obj != null) {
                    ((C1Za) obj).A0J();
                    C0DX.A07(-1984206465, iA00);
                    return;
                } else {
                    IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    C0DX.A07(2010115180, iA00);
                    throw illegalStateExceptionA0P;
                }
            }
            str = "listenerDispatcher";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.app.Activity
    public Object onRetainNonConfigurationInstance() {
        return null;
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        C07S c07s = this.A01;
        if (c07s == null) {
            C24750yX.A0O("fragments");
            throw C0RU.createAndThrow();
        }
        Bundle bundleA00 = c07s.A00();
        if (bundleA00 != null) {
            bundle.putParcelable(AnonymousClass000.A00(201), bundleA00);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0L();
        return super.onSearchRequested();
    }

    @Override // android.app.Activity
    public void onStart() {
        String str;
        int iA00 = C0DX.A00(-1690842579);
        super.onStart();
        C07S c07s = this.A01;
        if (c07s == null) {
            str = "fragments";
        } else {
            c07s.A00.A03.A0q();
            C0M4 c0m4 = this.A03;
            if (c0m4 != null) {
                Object obj = c0m4.get();
                if (obj != null) {
                    ((C1Za) obj).A0M();
                    C0DX.A07(611255703, iA00);
                    return;
                } else {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A07(353587423, iA00);
                    throw illegalStateExceptionA0O;
                }
            }
            str = "listenerDispatcher";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onStop() {
        String str;
        int iA00 = C0DX.A00(1258402420);
        super.onStop();
        C07S c07s = this.A01;
        if (c07s == null) {
            str = "fragments";
        } else {
            c07s.A00.A03.A0r();
            C0M4 c0m4 = this.A03;
            if (c0m4 != null) {
                Object obj = c0m4.get();
                if (obj != null) {
                    ((C1Za) obj).A0N();
                    C0DX.A07(-1505585212, iA00);
                    return;
                } else {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A07(-544256611, iA00);
                    throw illegalStateExceptionA0O;
                }
            }
            str = "listenerDispatcher";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        C24750yX.A0G(charSequence, 0);
        super.onTitleChanged(charSequence, i);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0O();
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0Q();
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        super.onUserLeaveHint();
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0R();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            A01();
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C1Za) obj).A0S();
    }
}
