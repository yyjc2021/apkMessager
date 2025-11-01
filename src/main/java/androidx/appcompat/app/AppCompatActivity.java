package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R$style.C01942;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p000X.AbstractC165617oR;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41925Jrq;
import p000X.AbstractC42013Jtn;
import p000X.AnonymousClass001;
import p000X.C09460Kw;
import p000X.C0DX;
import p000X.C0TP;
import p000X.C0TQ;
import p000X.C37222Hke;
import p000X.C37354Hoc;
import p000X.C37355Hod;
import p000X.C42281K1m;
import p000X.C5Z2;
import p000X.HZ0;
import p000X.HZa;
import p000X.InterfaceC44068KqZ;
import p000X.InterfaceC44075Kqg;
import p000X.JB6;
import p000X.K23;
import p000X.K27;
import p000X.KQF;
import p000X.R13;

/* loaded from: classes8.dex */
public abstract class AppCompatActivity extends FragmentActivity implements InterfaceC44068KqZ, InterfaceC44075Kqg {
    public AbstractC42013Jtn A00;

    public AppCompatActivity() {
        this.savedStateRegistryController.A00.A01(new R13(this, 0), "androidx:appcompat");
        A2W(new C42281K1m(this));
    }

    public AbstractC42013Jtn A2e() {
        AbstractC42013Jtn abstractC42013Jtn = this.A00;
        if (abstractC42013Jtn != null) {
            return abstractC42013Jtn;
        }
        boolean z = AbstractC42013Jtn.A04;
        HZ0 hz0 = new HZ0(this, null, this, this);
        this.A00 = hz0;
        return hz0;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        A2V();
        HZ0 hz0 = (HZ0) A2e();
        AbstractC36440HSv.A0H(hz0).addView(view, layoutParams);
        HZa.A00(hz0);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        HZ0 hz0 = (HZ0) A2e();
        hz0.A0S = true;
        int i = hz0.A02;
        if (i == -100) {
            i = -100;
        }
        int iA00 = HZ0.A00(context, hz0, i);
        if (AbstractC42013Jtn.A0I(context)) {
            AbstractC42013Jtn.A0F(context);
        }
        C09460Kw c09460KwA04 = HZ0.A04(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(HZ0.A01(context, null, c09460KwA04, iA00, false));
            } catch (IllegalStateException unused) {
            }
        } else if (context instanceof C5Z2) {
            try {
                ((C5Z2) context).A01(HZ0.A01(context, null, c09460KwA04, iA00, false));
            } catch (IllegalStateException unused2) {
            }
        } else if (HZ0.A0o) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configurationA0A = AbstractC165617oR.A0A(context.createConfigurationContext(configuration2));
            Configuration configurationA0A2 = AbstractC165617oR.A0A(context);
            configurationA0A.uiMode = configurationA0A2.uiMode;
            if (configurationA0A.equals(configurationA0A2)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configurationA0A.diff(configurationA0A2) != 0) {
                    float f = configurationA0A.fontScale;
                    float f2 = configurationA0A2.fontScale;
                    if (f != f2) {
                        configuration.fontScale = f2;
                    }
                    int i2 = configurationA0A.mcc;
                    int i3 = configurationA0A2.mcc;
                    if (i2 != i3) {
                        configuration.mcc = i3;
                    }
                    int i4 = configurationA0A.mnc;
                    int i5 = configurationA0A2.mnc;
                    if (i4 != i5) {
                        configuration.mnc = i5;
                    }
                    LocaleList locales = configurationA0A.getLocales();
                    LocaleList locales2 = configurationA0A2.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration.setLocales(locales2);
                        configuration.locale = configurationA0A2.locale;
                    }
                    int i6 = configurationA0A.touchscreen;
                    int i7 = configurationA0A2.touchscreen;
                    if (i6 != i7) {
                        configuration.touchscreen = i7;
                    }
                    int i8 = configurationA0A.keyboard;
                    int i9 = configurationA0A2.keyboard;
                    if (i8 != i9) {
                        configuration.keyboard = i9;
                    }
                    int i10 = configurationA0A.keyboardHidden;
                    int i11 = configurationA0A2.keyboardHidden;
                    if (i10 != i11) {
                        configuration.keyboardHidden = i11;
                    }
                    int i12 = configurationA0A.navigation;
                    int i13 = configurationA0A2.navigation;
                    if (i12 != i13) {
                        configuration.navigation = i13;
                    }
                    int i14 = configurationA0A.navigationHidden;
                    int i15 = configurationA0A2.navigationHidden;
                    if (i14 != i15) {
                        configuration.navigationHidden = i15;
                    }
                    int i16 = configurationA0A.orientation;
                    int i17 = configurationA0A2.orientation;
                    if (i16 != i17) {
                        configuration.orientation = i17;
                    }
                    int i18 = configurationA0A.screenLayout & 15;
                    int i19 = configurationA0A2.screenLayout & 15;
                    if (i18 != i19) {
                        configuration.screenLayout |= i19;
                    }
                    int i20 = configurationA0A.screenLayout & 192;
                    int i21 = configurationA0A2.screenLayout & 192;
                    if (i20 != i21) {
                        configuration.screenLayout |= i21;
                    }
                    int i22 = configurationA0A.screenLayout & 48;
                    int i23 = configurationA0A2.screenLayout & 48;
                    if (i22 != i23) {
                        configuration.screenLayout |= i23;
                    }
                    int i24 = configurationA0A.screenLayout & 768;
                    int i25 = configurationA0A2.screenLayout & 768;
                    if (i24 != i25) {
                        configuration.screenLayout |= i25;
                    }
                    int i26 = configurationA0A.colorMode & 3;
                    int i27 = configurationA0A2.colorMode & 3;
                    if (i26 != i27) {
                        configuration.colorMode |= i27;
                    }
                    int i28 = configurationA0A.colorMode & 12;
                    int i29 = configurationA0A2.colorMode & 12;
                    if (i28 != i29) {
                        configuration.colorMode |= i29;
                    }
                    int i30 = configurationA0A.uiMode & 15;
                    int i31 = configurationA0A2.uiMode & 15;
                    if (i30 != i31) {
                        configuration.uiMode |= i31;
                    }
                    int i32 = configurationA0A.uiMode & 48;
                    int i33 = configurationA0A2.uiMode & 48;
                    if (i32 != i33) {
                        configuration.uiMode |= i33;
                    }
                    int i34 = configurationA0A.screenWidthDp;
                    int i35 = configurationA0A2.screenWidthDp;
                    if (i34 != i35) {
                        configuration.screenWidthDp = i35;
                    }
                    int i36 = configurationA0A.screenHeightDp;
                    int i37 = configurationA0A2.screenHeightDp;
                    if (i36 != i37) {
                        configuration.screenHeightDp = i37;
                    }
                    int i38 = configurationA0A.smallestScreenWidthDp;
                    int i39 = configurationA0A2.smallestScreenWidthDp;
                    if (i38 != i39) {
                        configuration.smallestScreenWidthDp = i39;
                    }
                    int i40 = configurationA0A.densityDpi;
                    int i41 = configurationA0A2.densityDpi;
                    if (i40 != i41) {
                        configuration.densityDpi = i41;
                    }
                }
            }
            Configuration configurationA01 = HZ0.A01(context, configuration, c09460KwA04, iA00, true);
            C5Z2 c5z2 = new C5Z2(context, C01942._name_removed__res_0x7f1f0001);
            c5z2.A01(configurationA01);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = c5z2.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        C0TQ.A00(theme);
                    } else {
                        synchronized (C0TP.A02) {
                            if (!C0TP.A01) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    C0TP.A00 = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException unused3) {
                                }
                                C0TP.A01 = true;
                            }
                            Method method = C0TP.A00;
                            if (method != null) {
                                try {
                                    method.invoke(theme, null);
                                } catch (IllegalAccessException | InvocationTargetException unused4) {
                                    C0TP.A00 = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused5) {
            }
            context = c5z2;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionMenuView actionMenuView;
        K23 k23;
        HZ0 hz0 = (HZ0) A2e();
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        if (getWindow().hasFeature(0)) {
            if (jb6 == null || !(jb6 instanceof C37354Hoc) || (actionMenuView = ((K27) ((C37354Hoc) jb6).A02).A09.A0H) == null || (k23 = actionMenuView.A07) == null || !k23.A01()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        ActionMenuView actionMenuView;
        K23 k23;
        int keyCode = keyEvent.getKeyCode();
        HZ0 hz0 = (HZ0) A2e();
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        if (keyCode != 82 || jb6 == null || !(jb6 instanceof C37354Hoc)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 1 && (actionMenuView = ((K27) ((C37354Hoc) jb6).A02).A09.A0H) != null && (k23 = actionMenuView.A07) != null) {
            k23.A03();
        }
        return true;
    }

    @Override // android.app.Activity
    public View findViewById(int i) {
        HZ0 hz0 = (HZ0) A2e();
        HZ0.A08(hz0);
        return hz0.A0A.findViewById(i);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        HZ0 hz0 = (HZ0) A2e();
        MenuInflater menuInflater = hz0.A07;
        if (menuInflater != null) {
            return menuInflater;
        }
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        C37222Hke c37222Hke = new C37222Hke(jb6 != null ? jb6.A02() : hz0.A0j);
        hz0.A07 = c37222Hke;
        return c37222Hke;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return super.getResources();
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        A2e().A0J();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A2e().A0K();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(-112121549);
        super.onDestroy();
        A2e().A0M();
        C0DX.A07(160187004, iA00);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent intentA00;
        Intent intentA002;
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        HZ0 hz0 = (HZ0) A2e();
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        if (menuItem.getItemId() != 16908332 || jb6 == null) {
            return false;
        }
        if ((((K27) (jb6 instanceof C37355Hod ? ((C37355Hod) jb6).A0B : ((C37354Hoc) jb6).A02)).A01 & 4) == 0 || (intentA00 = AbstractC41925Jrq.A00(this)) == null) {
            return false;
        }
        if (!shouldUpRecreateTask(intentA00)) {
            navigateUpTo(intentA00);
            return true;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (((this instanceof InterfaceC44075Kqg) && (intentA002 = AbstractC41925Jrq.A00(this)) != null) || (intentA002 = AbstractC41925Jrq.A00(this)) != null) {
            ComponentName component = intentA002.getComponent();
            if (component == null) {
                component = intentA002.resolveActivity(getPackageManager());
            }
            int size = arrayListA0t.size();
            try {
                Intent intentA01 = AbstractC41925Jrq.A01(component, this);
                while (intentA01 != null) {
                    arrayListA0t.add(size, intentA01);
                    intentA01 = AbstractC41925Jrq.A01(intentA01.getComponent(), this);
                }
                arrayListA0t.add(intentA002);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e);
            }
        }
        KQF.A00(this, arrayListA0t);
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        HZ0.A08((HZ0) A2e());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        A2e().A0O();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-1109923859);
        super.onStart();
        A2e().A0P();
        C0DX.A07(476223630, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-200454610);
        super.onStop();
        A2e().A0Q();
        C0DX.A07(-1510167227, iA00);
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        A2e().A0S(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionMenuView actionMenuView;
        K23 k23;
        HZ0 hz0 = (HZ0) A2e();
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        if (getWindow().hasFeature(0)) {
            if (jb6 == null || !(jb6 instanceof C37354Hoc) || (actionMenuView = ((K27) ((C37354Hoc) jb6).A02).A09.A0H) == null || (k23 = actionMenuView.A07) == null || !k23.A03()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        A2V();
        HZ0 hz0 = (HZ0) A2e();
        ViewGroup viewGroupA0H = AbstractC36440HSv.A0H(hz0);
        viewGroupA0H.removeAllViews();
        viewGroupA0H.addView(view, layoutParams);
        HZa.A00(hz0);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        ((HZ0) A2e()).A03 = i;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        A2V();
        HZ0 hz0 = (HZ0) A2e();
        ViewGroup viewGroupA0H = AbstractC36440HSv.A0H(hz0);
        viewGroupA0H.removeAllViews();
        viewGroupA0H.addView(view);
        HZa.A00(hz0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        A2V();
        A2e().A0R(i);
    }
}
