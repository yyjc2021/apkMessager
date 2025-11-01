package com.facebook.browser.lite;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.facebook.browser.lite.BrowserLiteActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC27654CzP;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC48721NNh;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C46829MRu;
import p000X.C47017Mak;
import p000X.C47900MqA;
import p000X.C48328MzN;
import p000X.C49103NgZ;
import p000X.C51393OsP;
import p000X.ECE;
import p000X.ECF;
import p000X.LLK;
import p000X.LLP;
import p000X.LVK;
import p000X.MJR;
import p000X.MNL;
import p000X.MOO;
import p000X.NBY;
import p000X.NOT;
import p000X.NPP;
import p000X.ORQ;
import p000X.OY0;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC48831Nbi;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC48832Nbj;

@Deprecated
/* loaded from: classes9.dex */
public class BrowserLiteActivity extends FragmentActivity implements ORQ {
    public Resources A01;
    public LLK A02;
    public C47017Mak A03;
    public NOT A04;
    public C48328MzN A05;
    public boolean A06;
    public double A00 = 1.0d;
    public final OY0 A07 = new C49103NgZ(19791876, 0);

    private long A00() {
        long longExtra = getIntent().getLongExtra("BrowserLiteIntent.HANDLE_INTENT_START_TIME", 0L);
        if (longExtra > 0) {
            AbstractC48721NNh.A01(this.A07, "BLIH.Intent_Creation", longExtra);
        }
        return longExtra;
    }

    public static /* synthetic */ WindowInsets A03(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsets.CONSUMED;
    }

    private void A0A() {
        Locale locale = (Locale) getIntent().getSerializableExtra(ECE.A00(102));
        if (locale != null) {
            Configuration configuration = this.A01.getConfiguration();
            if (locale.equals(configuration.locale)) {
                return;
            }
            configuration.locale = locale;
            Resources resources = this.A01;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Locale.setDefault(locale);
        }
    }

    public static void A0C(Bundle bundle, BrowserLiteActivity browserLiteActivity, String str, int i) {
        LLK llk = browserLiteActivity.A02;
        if (llk != null) {
            llk.A0R(i);
            if (browserLiteActivity.getCallingActivity() != null) {
                browserLiteActivity.setResult(browserLiteActivity.A02.A00, new Intent(browserLiteActivity.getIntent()).putExtra("KEY_URL", str).putExtra("last_tap_point", i).putExtra("fragment_title", browserLiteActivity.A02.A0k).putExtras(bundle));
            }
        }
        browserLiteActivity.finish();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        C24750yX.A0G(context, 0);
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        this.A01 = resources;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (NPP.A04(printWriter, str, strArr)) {
            return;
        }
        super.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        int i = MNL.A00 - 1;
        MNL.A00 = i;
        if (i < 0) {
            NBY.A01.A04("ActivityCounter", "sCounter = %d < 0! This should not happen!", AnonymousClass001.A1Z(i));
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        View currentFocus = getCurrentFocus();
        if (inputMethodManager != null && currentFocus != null) {
            AbstractC22359AkK.A1A(currentFocus, inputMethodManager);
        }
        int[] intArrayExtra = getIntent().getIntArrayExtra("BrowserLiteIntent.EXTRA_ANIMATION");
        if (intArrayExtra == null || intArrayExtra.length != 4) {
            return;
        }
        overridePendingTransition(intArrayExtra[2], intArrayExtra[3]);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.A01;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        super.onActionModeFinished(actionMode);
        LLK llk = this.A02;
        MOO moo = llk.A1O;
        ArrayList arrayList = llk.A0o;
        if (arrayList != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("onActionModeFinished", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                it.next();
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        super.onActionModeStarted(actionMode);
        LLK llk = this.A02;
        MOO moo = llk.A1O;
        ArrayList arrayList = llk.A0o;
        if (arrayList != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String strA0g = AbstractC44813L6s.A0g("onActionModeStarted", sbA0k);
            long jA06 = AbstractC44812L6r.A06(strA0g);
            OY0 oy0 = moo.A00;
            AbstractC48721NNh.A03(oy0, sbA0k);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                it.next();
            }
            AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        LLK llk = this.A02;
        if (llk != null) {
            llk.onActivityResult(i, i2, intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        LLK llk = this.A02;
        if (llk == null) {
            A0C(C18N.A0G(), this, null, 2);
        } else {
            if (llk.C8B(true)) {
                return;
            }
            this.A02.AGK(2, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A0A();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Bundle bundle2;
        int iA00 = C0DX.A00(-1315188815);
        long jA00 = A00();
        if (jA00 > 0) {
            long jNanoTime = System.nanoTime();
            OY0 oy0 = this.A07;
            AbstractC48721NNh.A00(oy0, "BLA.launch_end");
            AbstractC48721NNh.A01(oy0, "BLA.onCreate_start", jNanoTime);
            AbstractC48721NNh.A01(oy0, "activity_start_ts", jNanoTime - jA00);
        }
        this.A06 = getIntent().getBooleanExtra("extra_hide_system_status_bar", false);
        int intExtra = getIntent().getIntExtra("BrowserLiteIntent.EXTRA_ACTIVITY_THEME_RES", 0);
        if (intExtra != 0) {
            setTheme(intExtra);
        }
        int[] intArrayExtra = getIntent().getIntArrayExtra("BrowserLiteIntent.EXTRA_ACTIVITY_THEME_STYLES");
        if (intArrayExtra != null) {
            for (int i : intArrayExtra) {
                getTheme().applyStyle(i, true);
            }
        }
        if (bundle != null && (bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key")) != null) {
            bundle2.setClassLoader(getClassLoader());
        }
        super.onCreate(bundle);
        if (bundle == null) {
            MNL.A00++;
        }
        int[] intArrayExtra2 = getIntent().getIntArrayExtra("BrowserLiteIntent.EXTRA_ANIMATION");
        if (intArrayExtra2 != null && intArrayExtra2.length == 4) {
            overridePendingTransition(intArrayExtra2[0], intArrayExtra2[1]);
        }
        A0A();
        NBY.A00 = getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_LOGCAT", false);
        OY0 oy02 = this.A07;
        AbstractC48721NNh.A00(oy02, "BLA.setContentView_start");
        setContentView(C01932._name_removed__res_0x7f1e00d4);
        AbstractC48721NNh.A00(oy02, "BLA.setContentView_end");
        if ((getWindow().getAttributes().flags & 1024) != 0) {
            C46829MRu c46829MRu = new C46829MRu();
            View childAt = ((ViewGroup) ECF.A0B(this)).getChildAt(0);
            c46829MRu.A01 = childAt;
            if (childAt != null) {
                childAt.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC48831Nbi(c46829MRu, 1));
                c46829MRu.A02 = (FrameLayout.LayoutParams) c46829MRu.A01.getLayoutParams();
            }
        }
        if (!getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_PAYMENT_ENABLED", false) && !getIntent().getBooleanExtra("BrowserLiteIntent.EXTRA_AUTOFILL_FRAMEWORK_FORM_DETECTION_LOGGING", false)) {
            AbstractC22355AkG.A0B(this).setImportantForAutofill(8);
        }
        if (bundle != null) {
            this.A02 = (LLK) BH4().A0a("BROWSER_LITE_FRAGMENT_TAG");
        } else {
            LLK llk = new LLK();
            this.A02 = llk;
            Intent intent = getIntent();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("BrowserLiteIntent.ACTIVITY_INTENT", intent);
            llk.setArguments(bundleA0G);
            C0X0 c0x0BH4 = BH4();
            C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
            c0a7A0F.A0S(this.A02, "BROWSER_LITE_FRAGMENT_TAG", R.id._name_removed__res_0x7f0b0309);
            c0a7A0F.A06();
            c0x0BH4.A0s();
        }
        this.A04 = NOT.A00();
        C48328MzN c48328MzN = C48328MzN.A02;
        if (c48328MzN == null) {
            c48328MzN = new C48328MzN();
            C48328MzN.A02 = c48328MzN;
        }
        this.A05 = c48328MzN;
        this.A03 = new C47017Mak();
        if (getIntent().getBooleanExtra(ECE.A00(272), false) && this.A03 != null) {
            C0X0 c0x0BH42 = BH4();
            if (c0x0BH42.A0a("rageshake_listener_fragment") == null) {
                LLP llp = new LLP();
                C0A7 c0a7A0F2 = ECF.A0F(c0x0BH42);
                c0a7A0F2.A0S(llp, "rageshake_listener_fragment", 0);
                c0a7A0F2.A0A();
                c0a7A0F2.A06();
            }
        }
        double doubleExtra = getIntent().getDoubleExtra(ECE.A00(100), 1.0d);
        this.A00 = doubleExtra;
        if (doubleExtra < 0.25d || doubleExtra >= 1.0d) {
            this.A00 = 1.0d;
            getWindow().setLayout(-1, -1);
        } else {
            getWindow().setLayout(-1, (int) (this.A01.getDisplayMetrics().heightPixels * this.A00));
            getWindow().setGravity(87);
        }
        if (Build.VERSION.SDK_INT >= 35 && getApplicationInfo().targetSdkVersion >= 35) {
            View viewA0B = ECF.A0B(this);
            if (viewA0B != null) {
                viewA0B.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.Nb7
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        return BrowserLiteActivity.A03(view, windowInsets);
                    }
                });
            }
            if (Build.VERSION.SDK_INT > 35 && getApplicationInfo().targetSdkVersion > 35) {
                B3B().A05(new C51393OsP(this, 1));
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new C47900MqA(this));
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0309);
        viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC48832Nbj(viewFindViewById, this, arrayListA0t));
        AbstractC48721NNh.A00(oy02, "BLA.onCreate_end");
        C0DX.A07(1756737450, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(1494063891);
        super.onDestroy();
        isFinishing();
        C0DX.A07(106872659, iA00);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        C0A7 c0a7A0F;
        if (intent.getStringExtra("BrowserLiteIntent.EXTRA_BROWSER_HISTORY_ITEM_ID") != null) {
            LLK llk = this.A02;
            if (llk.A0S != null) {
                llk.A0T(MJR.A2U, C0RG.A00);
            }
            llk.A0R(4);
            Bundle bundleA0G = C18N.A0G();
            this.A02.getIntent().putExtra("BrowserLiteIntent.EXTRA_ON_SAVED_INSTANCE_STATE_ENABLED", true);
            this.A02.onSaveInstanceState(bundleA0G);
            c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0L(this.A02);
            setIntent(intent);
            A00();
            this.A02 = new LLK();
            bundleA0G.putParcelable("BrowserLiteIntent.ACTIVITY_INTENT", intent);
            this.A02.setArguments(bundleA0G);
        } else {
            if (intent.getData().equals(getIntent().getData())) {
                return;
            }
            int i = AbstractC27654CzP.A01(C0RG.A0n).equals(intent.getStringExtra("iab_click_source")) ? 13 : 4;
            LLK llk2 = this.A02;
            if (i == 4 && llk2.A0S != null) {
                llk2.A0T(MJR.A2U, C0RG.A00);
            }
            llk2.A0R(i);
            c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0L(this.A02);
            setIntent(intent);
            A00();
            if (i == 13 && AbstractC44811L6q.A1Z("BrowserLiteIntent.PERFORMANCE_LOGGER_SKIP_LOGGING", intent)) {
                AbstractC48721NNh.A00(this.A07, "BLA.onNewIntent.skipLog");
            }
            LLK llk3 = new LLK();
            this.A02 = llk3;
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putParcelable("BrowserLiteIntent.ACTIVITY_INTENT", intent);
            llk3.setArguments(bundleA0G2);
        }
        c0a7A0F.A0S(this.A02, "BROWSER_LITE_FRAGMENT_TAG", R.id._name_removed__res_0x7f0b0309);
        c0a7A0F.A07();
        if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            return;
        }
        C18960nH.A0G("BrowserLiteActivity", "Try to commit fragment when activity is not created");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        Fragment fragmentA0a;
        int iA00 = C0DX.A00(118453648);
        super.onPause();
        if (this.A03 != null && (fragmentA0a = BH4().A0a("rageshake_listener_fragment")) != null) {
            fragmentA0a.onPause();
        }
        C0DX.A07(-1056468934, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        BrowserLiteWebChromeClient browserLiteWebChromeClientA0E;
        super.onRequestPermissionsResult(i, strArr, iArr);
        LVK lvkBKL = this.A02.BKL();
        if (lvkBKL == null || (browserLiteWebChromeClientA0E = lvkBKL.A0E()) == null) {
            return;
        }
        browserLiteWebChromeClientA0E.A06(i, iArr);
    }

    @Override // android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(-1184821610);
        AbstractC08940Hq.A02(this);
        super.onRestart();
        C0DX.A07(-1154159822, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Fragment fragmentA0a;
        int iA00 = C0DX.A00(-1240128304);
        super.onResume();
        if (this.A03 != null && (fragmentA0a = BH4().A0a("rageshake_listener_fragment")) != null) {
            fragmentA0a.onResume();
        }
        if (this.A06) {
            Window window = getWindow();
            View viewA0B = AbstractC22355AkG.A0B(this);
            viewA0B.setSystemUiVisibility(viewA0B.getSystemUiVisibility() | 4);
            window.setFlags(1024, 1024);
        }
        C0DX.A07(-259344038, iA00);
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        if (this.A02 != null) {
            this.A04.A07(this.A02.A0A, Collections.singletonMap("action", "ig_browser_touch_interaction"));
        }
        C48328MzN c48328MzN = this.A05;
        LLK llk = this.A02;
        c48328MzN.A00(llk == null ? null : llk.A0A);
        super.onUserInteraction();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        super.onUserLeaveHint();
    }
}
