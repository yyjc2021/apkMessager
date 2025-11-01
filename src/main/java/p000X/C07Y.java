package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.build.BuildConstants;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.intentswitchoff.ActivityIntentSwitchOffDI;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.systrace.Systrace;
import com.google.common.base.Throwables;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.07Y */
/* loaded from: classes.dex */
public final class C07Y extends AnonymousClass070 implements InterfaceC09390Km, InterfaceC879547v, C0LR {
    public long A00;
    public LayoutInflater A01;
    public FbFragmentActivity A02;
    public C48708NLv A03;
    public boolean A04;
    public C1Za A05;
    public C0M4 A06;
    public C0M4 A07;
    public HT1 A08;
    public C1071751r A09;
    public Set A0A;
    public Set A0B;
    public Set A0C;
    public boolean A0D;
    public boolean A0E;
    public final C0M4 A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final Set A0Q;

    public static final void A0F(Context context, Throwable th, int i) {
        Throwables.throwIfInstanceOf(th, AWJ.class);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n              \n              Failed inflating resource: ");
        sbA0k.append(i);
        sbA0k.append("\n              With Resource Name: ");
        sbA0k.append(context.getResources().getResourceName(i));
        String stackTraceString = Log.getStackTraceString(th);
        C24750yX.A0C(stackTraceString);
        sbA0k.append(AbstractC18130li.A0V(stackTraceString, "line #-1 (sorry, not yet implemented)", false) ? "\n  TESTING NOTE:  If you receive this error in a test, you might not have a theme set on the activity.  This can be set in the testing manifest or by adding a call to setTheme(R.style.Theme_FBUi) when creating the activity" : "");
        sbA0k.append("\n  Original Throwable: ");
        sbA0k.append(Log.getStackTraceString(th));
        AWJ awj = new AWJ(AbstractC18280lx.A0m(AnonymousClass001.A0e("\n              ", sbA0k)));
        awj.initCause(th);
        throw awj;
    }

    private final void A0G(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 0);
        this.A0A = C273518x.A02(21);
        this.A0C = C273318u.A07(16454);
        this.A0B = AbstractC29061Hl.A07(fbUserSession, 47);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 67005);
        HT1 ht1A05 = (HT1) C273518x.A01(65574);
        if (A0K()) {
            ht1A05 = ht1A05.A05(context);
        }
        this.A08 = ht1A05;
        if (ht1A05 == null) {
            C24750yX.A0O("fbResources");
            throw C0RU.createAndThrow();
        }
        this.A07 = C273318u.A00(101356);
        this.A05 = (C1Za) C273318u.A05(this.A02, 65676);
    }

    public final void A0i(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A00 = -1L;
        if (((MobileConfigUnsafeContext) C1CO.A07()).Ac4(36313755214290512L)) {
            try {
                Intent intent = this.A02.getIntent();
                if (intent.getExtras() != null) {
                    Bundle extras = intent.getExtras();
                    C24750yX.A0F(extras);
                    extras.setClassLoader(getClass().getClassLoader());
                    AbstractC120455m1 abstractC120455m1A02 = AbstractC84203vl.A02(this.A02, intent);
                    if (abstractC120455m1A02 != null) {
                        C48708NLv c48708NLv = new C48708NLv(C273318u.A00(66216));
                        c48708NLv.A04(this.A02, abstractC120455m1A02, abstractC120455m1A02.A0A());
                        this.A03 = c48708NLv;
                        this.A00 = ((C0Js) C273518x.A01(65750)).now();
                    }
                }
            } catch (AbstractC79253mG unused) {
            } catch (BadParcelableException e) {
                C0NH c0nh = (C0NH) C273518x.A01(65727);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                c0nh.DBI("FbFragmentActivity", message);
            }
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Bnu(Intent intent) {
        this.A04 = true;
        A04().DBI("onActivityNewIntent", getClass().getName());
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CHF(Intent intent) {
        A07().A07(this.A02, intent);
        super.CHF(intent);
        if (!this.A02.isFinishing() || A03().A00(getClass())) {
            C1Za c1Za = this.A05;
            if (c1Za == null) {
                A0D();
                throw C0RU.createAndThrow();
            }
            c1Za.A0V(intent);
            this.A04 = false;
            this.A02.A30(intent);
            if (!this.A04) {
                throw AnonymousClass001.A0P("onActivityNewIntent didn't call super.onActivityNewIntent()");
            }
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Cle() {
        this.A0E = true;
        super.Cle();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (i == 4 && ((MobileConfigUnsafeContext) A06()).Ac4(72339296649347637L)) {
            onBackPressed();
            return true;
        }
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0F();
        return super.onKeyLongPress(i, keyEvent);
    }

    private final InterfaceC90234Iy A01() {
        return (InterfaceC90234Iy) this.A0P.A0L();
    }

    private final C94134as A02() {
        return (C94134as) this.A0K.A0L();
    }

    @NeverInline
    private final C41684Jll A03() {
        return (C41684Jll) this.A0J.A0L();
    }

    private final C0NH A04() {
        return (C0NH) this.A0L.A0L();
    }

    private final C42331tW A05() {
        return (C42331tW) this.A0G.A0L();
    }

    @NeverInline
    private final C4A5 A06() {
        return (C4A5) this.A0I.A0L();
    }

    private final ActivityIntentSwitchOffDI A07() {
        return (ActivityIntentSwitchOffDI) this.A0H.A0L();
    }

    private final C1ZL A08() {
        return (C1ZL) this.A0N.A0L();
    }

    private final C0NX A09() {
        return (C0NX) this.A0O.A0L();
    }

    public static void A0D() {
        C24750yX.A0O("_listenerDispatcher");
        throw C0RU.createAndThrow();
    }

    private final void A0E() {
        this.A0M.A0L();
    }

    private final boolean A0K() {
        FbFragmentActivity fbFragmentActivity = this.A02;
        if (!(fbFragmentActivity instanceof C1ZZ)) {
            return false;
        }
        C24750yX.A0K(fbFragmentActivity, "null cannot be cast to non-null type com.facebook.common.pictureinpicture.PictureInPicture");
        return true;
    }

    public static final boolean A0L(Activity activity, ActivityNotFoundException activityNotFoundException, ComponentName componentName) {
        StringBuilder sbA0n;
        String className;
        StringBuilder sbA0k;
        String strA0e;
        StringBuilder sbA0k2;
        String str;
        PackageManager packageManager;
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        try {
            PackageManager packageManager2 = activity.getPackageManager();
            if (packageManager2 == null) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("ERROR: Package manager not found on ");
                strA0e = AnonymousClass001.A0Y(activity);
            } else {
                boolean z = ((ComponentInfo) packageManager2.getActivityInfo(componentName, 33408)).enabled;
                File[] fileArrListFiles = AnonymousClass030.A02(activity).listFiles();
                boolean z2 = false;
                long jCurrentTimeMillis = -1;
                String name = null;
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    Arrays.sort(fileArrListFiles, new C270317m(1));
                    File file = fileArrListFiles[0];
                    if (Integer.toString(BuildConstants.A00()).equals(file.getName())) {
                        jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
                        z2 = true;
                    } else {
                        name = file.getName();
                    }
                }
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(componentName.toShortString());
                sbA0k.append(" is currently ");
                int componentEnabledSetting = packageManager2.getComponentEnabledSetting(componentName);
                sbA0k.append(componentEnabledSetting != 0 ? componentEnabledSetting != 1 ? componentEnabledSetting != 2 ? componentEnabledSetting != 3 ? componentEnabledSetting != 4 ? AbstractC10760Rg.A0i("INVALID(", ")", componentEnabledSetting) : "DISABLED_UNTIL_USED" : "DISABLED_USER" : "DISABLED" : "ENABLED" : "DEFAULT");
                sbA0k.append(", but was initially ");
                sbA0k.append(z ? "enabled" : "disabled");
                sbA0k.append(". The Pre-TOS process ");
                if (z2) {
                    sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("completed successfully ");
                    sbA0k2.append(jCurrentTimeMillis);
                    str = "ms ago.";
                } else if (name != null) {
                    sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("last completed for version ");
                    sbA0k2.append(name);
                    str = ".";
                } else {
                    strA0e = "has never been run.";
                }
                strA0e = AnonymousClass001.A0e(str, sbA0k2);
            }
            c0nh.softReport("FbFragmentActivity", AnonymousClass001.A0e(strA0e, sbA0k), activityNotFoundException);
            if (C24750yX.areEqual(activity.getPackageName(), componentName.getPackageName()) && (packageManager = activity.getPackageManager()) != null && packageManager.getComponentEnabledSetting(componentName) == 0) {
                packageManager.setComponentEnabledSetting(componentName, 1, 1);
                componentName.getClassName();
                return true;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            sbA0n = AnonymousClass001.A0k();
            sbA0n.append("failed to get info on ");
            className = componentName.getClassName();
            c0nh.softReport("FbFragmentActivity", AnonymousClass001.A0e(className, sbA0n), e);
            return false;
        } catch (IllegalArgumentException e2) {
            e = e2;
            sbA0n = AnonymousClass001.A0n("failed to enable ");
            sbA0n.append(componentName.getClassName());
            className = " because it is not present.";
            c0nh.softReport("FbFragmentActivity", AnonymousClass001.A0e(className, sbA0n), e);
            return false;
        } catch (SecurityException e3) {
            e = e3;
            sbA0n = AnonymousClass001.A0n("failed to enable ");
            sbA0n.append(componentName.getClassName());
            className = " due to security violation.";
            c0nh.softReport("FbFragmentActivity", AnonymousClass001.A0e(className, sbA0n), e);
            return false;
        }
        return false;
    }

    @Override // p000X.AnonymousClass070
    public Intent A0R() {
        A0I("getIntent()");
        return super.A0R();
    }

    @Override // p000X.AnonymousClass070
    public Resources A0S() {
        HT1 ht1 = this.A08;
        if (ht1 != null) {
            return ht1;
        }
        C24750yX.A0O("fbResources");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass070
    public FbFragmentActivity A0U() {
        return this.A02;
    }

    @Override // p000X.AnonymousClass070
    public void A0V(Intent intent) {
        A0I("setIntent()");
        super.A0V(intent);
    }

    public final C1Za A0X() {
        C1Za c1Za = this.A05;
        if (c1Za != null) {
            return c1Za;
        }
        A0D();
        throw C0RU.createAndThrow();
    }

    public final C067607w A0Y() {
        return new C067607w(this);
    }

    public final C33461c4 A0Z() {
        Object obj = this.A0F.get();
        C24750yX.A0C(obj);
        return (C33461c4) obj;
    }

    public final C32371Zp A0b() {
        C0M4 c0m4 = this.A06;
        if (c0m4 == null) {
            C24750yX.A0O("_themePreferences");
            throw C0RU.createAndThrow();
        }
        Object obj = c0m4.get();
        C24750yX.A0C(obj);
        return (C32371Zp) obj;
    }

    public final Set A0c() {
        return this.A0Q;
    }

    @NeverInline
    public final void A0d() {
        C0M4 c0m4 = this.A07;
        if (c0m4 == null) {
            C24750yX.A0O("disposableContextHelper");
            throw C0RU.createAndThrow();
        }
        ((C84163ve) c0m4.get()).A00();
    }

    public final void A0h(int i) {
        AbstractC55342df.A01(this.A02, new Runnable() { // from class: X.0Db
            public static final String __redex_internal_original_name = "FbFragmentActivityImpl$forceSetRequestedOrientationInternal$1";
            public final /* synthetic */ int A00;

            public RunnableC07960Db(int i2) {
                i = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.070*/.D48(i);
            }
        });
    }

    public final boolean A0k() {
        return AbstractC40881qX.A00(this.A02);
    }

    public final boolean A0m() {
        return this.A0D;
    }

    @Override // p000X.AnonymousClass070, p000X.C4IX
    public void A5G(C4GX c4gx) {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0a(c4gx);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public View B3W(int i) {
        A0I("getOptionalView(id)");
        return this.A02.findViewById(i);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public Object BHY(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.BHY(str);
        }
        LayoutInflater layoutInflater = (LayoutInflater) super.BHY("layout_inflater");
        if (layoutInflater == null) {
            throw AnonymousClass001.A0O();
        }
        LayoutInflater layoutInflater2 = this.A01;
        if (layoutInflater2 == null) {
            A0E();
            this.A01 = layoutInflater;
            layoutInflater2 = layoutInflater;
        }
        C24750yX.A0K(layoutInflater2, "null cannot be cast to non-null type android.view.LayoutInflater");
        return layoutInflater2;
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public View BNp(int i) {
        A0I("getView(id)");
        return AbstractC07540Bh.A00(this.A02, i);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean BQw(Throwable th) {
        C1Za c1Za = this.A05;
        if (c1Za != null) {
            return c1Za.A0h(th);
        }
        A0D();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Bnw() {
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Bqv() {
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public Dialog Bya(int i) {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0D();
        return super.Bya(i);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean Byf(Menu menu) {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0Y(menu);
        return super.Byf(menu);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean CIi(MenuItem menuItem) {
        C1Za c1Za = this.A05;
        if (c1Za != null) {
            return c1Za.A0g(menuItem) || super.CIi(menuItem);
        }
        A0D();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CLl(int i, Dialog dialog) {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0H();
        super.CLl(i, dialog);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean CLu(Menu menu) {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0I();
        return super.CLu(menu);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CmF(C4J4 c4j4) {
        C0M4 c0m4 = this.A07;
        if (c0m4 == null) {
            C24750yX.A0O("disposableContextHelper");
            throw C0RU.createAndThrow();
        }
        ((C84163ve) c0m4.get()).A01(c4j4);
    }

    @Override // p000X.AnonymousClass070, p000X.C4IX
    public void Co8(C4GX c4gx) {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0b(c4gx);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Cxl(int i) {
        boolean zA0F = Systrace.A0F(32L);
        if (zA0F) {
            C02M.A07("setContentView(%s)", Long.toHexString(i), -586213552);
        }
        try {
            try {
                super.Cxl(i);
                if (zA0F) {
                    C02M.A00(-50817784);
                }
            } catch (RuntimeException e) {
                A0F(this.A02, e, i);
                throw C0RU.createAndThrow();
            }
        } catch (Throwable th) {
            if (zA0F) {
                C02M.A00(141680551);
            }
            throw th;
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void D48(int i) {
        if (((C33461c4) this.A0F.get()).A02(this.A02.A2l().get())) {
            A0h(i);
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void DBs(Intent intent, int i, Bundle bundle) {
        String className;
        A0I("startActivityForResult");
        try {
            super.DBs(intent, i, bundle);
        } catch (ActivityNotFoundException e) {
            if (intent.hasExtra("expect_activity_not_found")) {
                throw e;
            }
            ComponentName component = intent.getComponent();
            if (component == null) {
                A04().softReport("FbFragmentActivity", "failed component was null", e);
            } else if (A0L(this.A02, e, component)) {
                DBs(intent, i, bundle);
            }
        } catch (SecurityException e2) {
            if (!((MobileConfigUnsafeContext) A06()).Ac4(72339777684769636L)) {
                throw e2;
            }
            C0NH c0nhA04 = A04();
            if (intent.getComponent() == null) {
                className = "";
            } else {
                ComponentName component2 = intent.getComponent();
                className = component2 != null ? component2.getClassName() : null;
            }
            String action = intent.getAction();
            if (action == null) {
                action = StrictModeDI.empty;
            }
            c0nhA04.softReport("FbFragmentActivity", AbstractC10760Rg.A12("Failed to start intent with classname: ", className, " and action: ", action, " due to security violation."), e2);
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean DEK() {
        return false;
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean dispatchTouchEvent(final MotionEvent motionEvent) throws Throwable {
        C1ZQ c1zqA02 = A08().A02(this.A02, motionEvent, C1ZO.A00());
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        c1zqA02.A02(new Runnable() { // from class: X.0Nd
            public static final String __redex_internal_original_name = "FbFragmentActivityImpl$dispatchTouchEvent$1";

            @Override // java.lang.Runnable
            public final void run() {
                if (Systrace.A0F(32L)) {
                    C02M.A05("FbActivityListeners.onTouchEvent", 145227211);
                }
            }
        }, "start_tracing_dispatch_touch_event");
        try {
            A02().A03(this.A02, motionEvent, fbUserSessionA06);
            c1zqA02.A02(new Runnable() { // from class: X.0Ne
                public static final String __redex_internal_original_name = "FbFragmentActivityImpl$dispatchTouchEvent$2";

                @Override // java.lang.Runnable
                public final void run() {
                    Set set = this.A0A;
                    if (set != null) {
                        MotionEvent motionEvent2 = motionEvent;
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((C44G) it.next()).Caf(motionEvent2);
                        }
                    }
                }
            }, "dispatch_touch_event_listeners");
            c1zqA02.A02(new Runnable() { // from class: X.0Nf
                public static final String __redex_internal_original_name = "FbFragmentActivityImpl$dispatchTouchEvent$3";

                @Override // java.lang.Runnable
                public final void run() {
                    Set set = this.A0C;
                    if (set != null) {
                        MotionEvent motionEvent2 = motionEvent;
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((C44G) it.next()).Caf(motionEvent2);
                        }
                    }
                }
            }, "dispatch_unscoped_touch_event_listeners");
            c1zqA02.A02(new Runnable() { // from class: X.0Ng
                public static final String __redex_internal_original_name = "FbFragmentActivityImpl$dispatchTouchEvent$4";

                @Override // java.lang.Runnable
                public final void run() {
                    Set set = this.A0B;
                    if (set != null) {
                        MotionEvent motionEvent2 = motionEvent;
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((C44G) it.next()).Caf(motionEvent2);
                        }
                    }
                }
            }, "dispatch_user_scoped_touch_event_listeners");
            c1zqA02.A02(new Runnable() { // from class: X.0Nh
                public static final String __redex_internal_original_name = "FbFragmentActivityImpl$dispatchTouchEvent$5";

                @Override // java.lang.Runnable
                public final void run() {
                    C94234b2.A01().A02(motionEvent);
                }
            }, "dispatch_touch_up_listener");
            try {
                c1zqA02.A03("call_super_dispatch_touch_event");
                return super.dispatchTouchEvent(motionEvent);
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (message == null || message.length() == 0 || !("pointerIndex out of range".equals(message) || C24750yX.A0W("invalid pointerIndex -1 for MotionEvent", 1, message))) {
                    throw e;
                }
                ((C0NH) C273518x.A01(65727)).softReport("FbFragmentActivity", e);
                return false;
            } finally {
                c1zqA02.A01();
            }
        } finally {
            c1zqA02.A02(new Runnable() { // from class: X.0Ni
                public static final String __redex_internal_original_name = "FbFragmentActivityImpl$dispatchTouchEvent$6";

                @Override // java.lang.Runnable
                public final void run() {
                    if (Systrace.A0F(32L)) {
                        C02M.A00(1614514510);
                    }
                }
            }, "stop_tracing_dispatch_touch_event");
        }
    }

    @Override // p000X.AnonymousClass070, p000X.C0LR
    public Context getContext() {
        return this.A02;
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onActivityDestroy() {
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onBackPressed() {
        if (C0A8.A01(this.A02.BH4())) {
            C1Za c1Za = this.A05;
            if (c1Za == null) {
                A0D();
                throw C0RU.createAndThrow();
            }
            if (!c1Za.A0d()) {
                this.A02.A2p();
                super.onBackPressed();
            }
            ((C29S) C273518x.A01(16756)).A00();
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        Boolean boolA06 = c1Za.A06(keyEvent, i);
        return boolA06 != null ? boolA06.booleanValue() : super.onKeyDown(i, keyEvent);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        Boolean boolA07 = c1Za.A07(keyEvent, i);
        return boolA07 != null ? boolA07.booleanValue() : super.onKeyUp(i, keyEvent);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putStringArrayList("attached_fragment_names", new ArrayList<>(this.A0Q));
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0X(bundle);
        bundle.putInt("fb_fragment_activity_sentinel", 1);
        bundle.putBoolean("is_recreating", this.A0E);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean onSearchRequested() {
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0L();
        return super.onSearchRequested();
    }

    public C07Y(FbFragmentActivity fbFragmentActivity) {
        this.A02 = fbFragmentActivity;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A0P = C273318u.A01(contextA00, 65552);
        this.A0Q = new LinkedHashSet();
        this.A0N = C27791Ba.A00(this.A02, 16646);
        this.A0I = C1CO.A00();
        this.A0O = C273318u.A00(66216);
        this.A0M = C273518x.A00(134);
        this.A0L = C273518x.A00(65727);
        this.A0H = C273518x.A00(6);
        this.A0J = C273518x.A00(115078);
        this.A0G = C273518x.A00(65952);
        this.A0K = C273518x.A00(132463);
        this.A0F = C27791Ba.A00(this.A02, 67664);
    }

    private final void A0I(String str) {
        if (Looper.getMainLooper().isCurrentThread()) {
            return;
        }
        InterfaceC09250Jq interfaceC09250JqACl = A09().ACl("activity", 817903748);
        interfaceC09250JqACl.A8c("method", str);
        interfaceC09250JqACl.CxF(new IllegalStateException(AbstractC10760Rg.A0k("Android Activity.", str, " called off main thread")));
        interfaceC09250JqACl.report();
    }

    public final boolean A0J() {
        return ((MobileConfigUnsafeContext) C1CO.A07()).Ac4(36320846205174668L) && this.A02.A3B();
    }

    @Override // p000X.AnonymousClass070
    public LayoutInflater A0T() {
        LayoutInflater layoutInflaterA0T = super.A0T();
        LayoutInflater layoutInflater = this.A01;
        if (layoutInflater == null) {
            A0E();
            this.A01 = layoutInflaterA0T;
            layoutInflater = layoutInflaterA0T;
        }
        C24750yX.A0K(layoutInflater, "null cannot be cast to non-null type android.view.LayoutInflater");
        return layoutInflater;
    }

    public final C42331tW A0a() {
        return A05();
    }

    public final void A0f() {
        C27791Ba.A02(this.A02, 66030);
    }

    public final void A0g() {
        Resources resourcesA0S = super.A0S();
        HT1 ht1 = this.A08;
        if (ht1 == null) {
            C24750yX.A0O("fbResources");
            throw C0RU.createAndThrow();
        }
        ht1.A04(resourcesA0S.getConfiguration(), resourcesA0S.getDisplayMetrics());
    }

    public final boolean A0l() {
        return A0R().getBooleanExtra("disable_edge_to_edge_system_bars_views", false);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void AAR(Context context) throws Throwable {
        C1ZQ c1zqA03 = A08().A03(this.A02, C1ZO.A01());
        c1zqA03.A03("call_delegate_on_base_context_attached");
        this.A02.A2z(context);
        c1zqA03.A03("inject_fields");
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A0G(C1BN.A06(interfaceC90234Iy), context);
        c1zqA03.A03("update_resources");
        A0g();
        c1zqA03.A01();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void AUb() {
        super.AUb();
        A0I("finish");
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A08();
        FbUserSession fbUserSession = C19p.A07;
        A0a().A00(this.A02, C1BN.A06(A01()));
        FbFragmentActivity fbFragmentActivity = this.A02;
        AbstractC41541rq.A01(fbFragmentActivity, fbFragmentActivity.getIntent());
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public Object Au7(Class cls) {
        if (cls.isInstance(this)) {
            return this;
        }
        return null;
    }

    @Override // p000X.InterfaceC09390Km
    public Intent BGw() {
        return A0R();
    }

    @Override // p000X.InterfaceC09390Km
    public final LayoutInflater BGx() {
        return super.A0T();
    }

    @Override // p000X.InterfaceC09390Km
    public MenuInflater BGy() {
        return A0N();
    }

    @Override // p000X.InterfaceC09390Km
    public Resources BGz() {
        return A0S();
    }

    @Override // p000X.InterfaceC09390Km
    public Window BH0() {
        return A0O();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void BpT(Resources.Theme theme, int i, boolean z) {
        String str;
        super.BpT(theme, i, z);
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            str = "_listenerDispatcher";
        } else {
            c1Za.A0A();
            C0M4 c0m4 = this.A06;
            if (c0m4 != null) {
                C32371Zp c32371Zp = (C32371Zp) c0m4.get();
                int iIntValue = this.A02.A2j().intValue();
                boolean zA06 = iIntValue != 2 ? iIntValue != 1 ? c32371Zp.A06() : true : false;
                this.A02.getApplicationContext().getResources();
                super.A0S();
                this.A02.getResources();
                c32371Zp.A04(theme, zA06);
                Resources.Theme theme2 = this.A02.getApplicationContext().getTheme();
                C24750yX.A0C(theme2);
                c32371Zp.A03(theme2);
                this.A02.A38(zA06);
                return;
            }
            str = "_themePreferences";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean ByB(MenuItem menuItem) {
        return super.ByB(menuItem);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CK4(boolean z, Configuration configuration) {
        super.CK4(z, configuration);
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0c(z);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CLM(Bundle bundle) throws Throwable {
        A08().A06(this.A02, bundle, C1ZO.A05());
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CLS() {
        super.CLS();
        AbstractC42013Jtn abstractC42013JtnA2f = this.A02.A2f();
        if (abstractC42013JtnA2f != null) {
            abstractC42013JtnA2f.A0O();
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CPn(int i, String[] strArr, int[] iArr) {
        super.CPn(i, strArr, iArr);
        C1071751r c1071751r = this.A09;
        if (c1071751r != null) {
            c1071751r.A00(i, strArr, iArr);
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CQe() {
        super.CQe();
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0K();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void CaH(CharSequence charSequence, int i) {
        super.CaH(charSequence, i);
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0O();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Ccz() {
        super.Ccz();
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0Q();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Cd2() {
        super.Cd2();
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0R();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void DBq(Intent intent) {
        super.DBq(intent);
        A0I("startActivity(intent)");
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void DBr(Intent intent, Bundle bundle) {
        super.DBr(intent, bundle);
        A0I("startActivity(intent, options)");
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (NPP.A04(printWriter, str, strArr)) {
            return;
        }
        super.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0T(i, i2, intent);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        Set set = this.A0Q;
        String name = fragment.getClass().getName();
        C24750yX.A0C(name);
        set.add(name);
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0Z(fragment);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onConfigurationChanged(Configuration configuration) {
        A0g();
        AbstractC40741qJ.A05(this.A02);
        super.onConfigurationChanged(configuration);
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0B();
        AbstractC42013Jtn abstractC42013JtnA2f = this.A02.A2f();
        if (abstractC42013JtnA2f != null) {
            abstractC42013JtnA2f.A0K();
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onContentChanged() {
        super.onContentChanged();
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0C();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onCreate(Bundle bundle) throws Throwable {
        C1ZQ c1zqA01 = A08().A01(this.A02, bundle, C1ZO.A02());
        c1zqA01.A03("activity_perform_injections");
        this.A02.A2o();
        c1zqA01.A03("fb_activity_listener_before_super_on_create");
        C1Za c1Za = this.A05;
        if (c1Za != null) {
            c1Za.A0U(this.A02);
            boolean zA0f = c1Za.A0f(bundle);
            c1zqA01.A03("maybe_finish_oncreate_early_on_activity_finish");
            if (!zA0f) {
                c1zqA01.A03("fb_activity_listener_before_activity_create");
                C1Za c1Za2 = this.A05;
                if (c1Za2 != null) {
                    if (!c1Za2.A0e()) {
                        c1zqA01.A01();
                        return;
                    }
                }
            }
            this.A0D = true;
            return;
        }
        C24750yX.A0O("_listenerDispatcher");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onDestroy() throws Throwable {
        A08().A07(this.A02, C1ZO.A03());
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onPause() throws Throwable {
        A08().A07(this.A02, C1ZO.A04());
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onResume() throws Throwable {
        C1ZQ c1zqA03 = A08().A03(this.A02, C1ZO.A06());
        c1zqA03.A03("recreate_if_window_size_changed");
        FbFragmentActivity fbFragmentActivity = this.A02;
        C03R c03rA2m = fbFragmentActivity.A2m();
        if (c03rA2m == null || !fbFragmentActivity.A3E(c03rA2m)) {
            c1zqA03.A01();
        } else {
            C18960nH.A0F("FbFragmentActivity", "onResume - recreating the activity due to window size changes");
            this.A02.recreate();
        }
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onStart() throws Throwable {
        A08().A07(this.A02, C1ZO.A07());
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onStop() throws Throwable {
        A08().A07(this.A02, C1ZO.A08());
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0P();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C1Za c1Za = this.A05;
        if (c1Za == null) {
            A0D();
            throw C0RU.createAndThrow();
        }
        c1Za.A0S();
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
        A0I("startActivityForResult(intent, requestCode)");
    }

    @Override // p000X.AnonymousClass070
    public void A0W(FbFragmentActivity fbFragmentActivity) {
        this.A02 = fbFragmentActivity;
    }

    public final void A0e() {
        A0f();
    }

    public final void A0j(C1071751r c1071751r) {
        this.A09 = c1071751r;
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void AUi(Activity activity) {
        super.AUi(activity);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Bnq(Bundle bundle) {
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void BrJ(Bundle bundle) {
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void BrN(Bundle bundle) {
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public void Bre(Bundle bundle) {
    }

    @Override // p000X.InterfaceC09390Km
    public void D53(Intent intent) {
        A0V(intent);
    }

    @Override // p000X.AnonymousClass070, p000X.InterfaceC09390Km
    public boolean D8P(C03R c03r) {
        return false;
    }
}
