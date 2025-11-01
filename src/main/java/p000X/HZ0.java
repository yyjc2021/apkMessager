package p000X;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.tigon.tigonhuc.HucClient;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HZ0 extends AbstractC42013Jtn implements InterfaceC44405Kw9, LayoutInflater.Factory2 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Configuration A04;
    public Rect A05;
    public Rect A06;
    public MenuInflater A07;
    public View A08;
    public ViewGroup A09;
    public Window A0A;
    public PopupWindow A0B;
    public TextView A0C;
    public OnBackInvokedDispatcher A0D;
    public JB6 A0E;
    public HZa A0F;
    public AbstractC40908JXl A0G;
    public AbstractC40908JXl A0H;
    public C40239J6c A0I;
    public C42292K1x A0J;
    public C41874Jqu A0K;
    public J85 A0L;
    public ActionBarContextView A0M;
    public InterfaceC44409KwD A0N;
    public CharSequence A0P;
    public Runnable A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public C40239J6c[] A0f;
    public OnBackInvokedCallback A0g;
    public C42291K1w A0h;
    public boolean A0i;
    public final Context A0j;
    public final InterfaceC44068KqZ A0k;
    public final Object A0l;
    public static final C0SJ A0n = new C0SJ(0);
    public static final int[] A0p = {R.attr.windowBackground};
    public static final boolean A0o = !"robolectric".equals(Build.FINGERPRINT);
    public C0VG A0O = null;
    public boolean A0W = true;
    public final Runnable A0m = new RunnableC36570HZb(this);

    public HZ0(Context context, Window window, InterfaceC44068KqZ interfaceC44068KqZ, Object obj) {
        this.A02 = -100;
        this.A0j = context;
        this.A0k = interfaceC44068KqZ;
        this.A0l = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AppCompatActivity)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                        if (appCompatActivity != null) {
                            this.A02 = ((HZ0) appCompatActivity.A2e()).A02;
                        }
                    }
                } else {
                    break;
                }
            }
        }
        if (this.A02 == -100) {
            C0SJ c0sj = A0n;
            String strA0Y = AnonymousClass001.A0Y(obj);
            Number number = (Number) c0sj.get(strA0Y);
            if (number != null) {
                this.A02 = number.intValue();
                c0sj.remove(strA0Y);
            }
        }
        if (window != null) {
            A07(window);
        }
        AnonymousClass525.A02();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(Context context, HZ0 hz0, int i) {
        AbstractC40908JXl abstractC40908JXlA02;
        long j;
        LocationManager locationManager;
        LocationManager locationManager2;
        int i2 = -1;
        if (i != -100) {
            if (i == -1) {
                return i;
            }
            if (i != 0) {
                if (i == 1 || i == 2) {
                    return i;
                }
                if (i != 3) {
                    throw AnonymousClass001.A0P("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                abstractC40908JXlA02 = hz0.A0G;
                if (abstractC40908JXlA02 == null) {
                    abstractC40908JXlA02 = new C37356Hoe(context, hz0);
                    hz0.A0G = abstractC40908JXlA02;
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                abstractC40908JXlA02 = hz0.A02(context);
            }
            if (abstractC40908JXlA02 instanceof C37357Hof) {
                C40204J4s c40204J4s = ((C37357Hof) abstractC40908JXlA02).A00;
                JPM jpm = c40204J4s.A02;
                if (jpm.A00 <= System.currentTimeMillis()) {
                    Context context2 = c40204J4s.A00;
                    Location locationA00 = null;
                    if (C8M4.A00(context2, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            locationManager2 = c40204J4s.A01;
                        } catch (Exception unused) {
                        }
                        locationA00 = locationManager2.isProviderEnabled("network") ? AbstractC12440a2.A00(locationManager2, "network") : null;
                    }
                    if (C8M4.A00(context2, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            locationManager = c40204J4s.A01;
                        } catch (Exception unused2) {
                        }
                        if (locationManager.isProviderEnabled("gps")) {
                            Location locationA002 = AbstractC12440a2.A00(locationManager, "gps");
                            if (locationA002 != null) {
                                if (locationA00 == null || locationA002.getTime() > locationA00.getTime()) {
                                    locationA00 = locationA002;
                                }
                            } else if (locationA00 == null) {
                                int i3 = Calendar.getInstance().get(11);
                                if (i3 >= 6 && i3 < 22) {
                                    return 1;
                                }
                            }
                            JPM jpm2 = c40204J4s.A02;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C40876JWe c40876JWe = C40876JWe.A03;
                            if (c40876JWe == null) {
                                c40876JWe = new C40876JWe();
                                C40876JWe.A03 = c40876JWe;
                            }
                            c40876JWe.A00(jCurrentTimeMillis - 86400000, locationA00.getLatitude(), locationA00.getLongitude());
                            c40876JWe.A00(jCurrentTimeMillis, locationA00.getLatitude(), locationA00.getLongitude());
                            boolean zA1P = AnonymousClass001.A1P(c40876JWe.A00, 1);
                            long j2 = c40876JWe.A01;
                            long j3 = c40876JWe.A02;
                            c40876JWe.A00(jCurrentTimeMillis + 86400000, locationA00.getLatitude(), locationA00.getLongitude());
                            long j4 = c40876JWe.A01;
                            if (j2 == -1 || j3 == -1) {
                                j = 43200000 + jCurrentTimeMillis;
                            } else {
                                if (jCurrentTimeMillis <= j3) {
                                    j4 = jCurrentTimeMillis > j2 ? j3 : j2;
                                }
                                j = j4 + 60000;
                            }
                            jpm2.A01 = zA1P;
                            jpm2.A00 = j;
                            if (jpm.A01) {
                                return 1;
                            }
                        }
                    }
                } else if (jpm.A01) {
                }
            } else {
                i2 = 1;
                if (((C37356Hoe) abstractC40908JXlA02).A00.isPowerSaveMode()) {
                }
            }
            return 2;
        }
        return i2;
    }

    public static Configuration A01(Context context, Configuration configuration, C09460Kw c09460Kw, int i, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : AbstractC165617oR.A0A(context.getApplicationContext()).uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (c09460Kw != null) {
            configuration2.setLocales(LocaleList.forLanguageTags(((C09730Mi) c09460Kw.A00).A00.toLanguageTags()));
        }
        return configuration2;
    }

    private AbstractC40908JXl A02(Context context) {
        AbstractC40908JXl abstractC40908JXl = this.A0H;
        if (abstractC40908JXl != null) {
            return abstractC40908JXl;
        }
        C40204J4s c40204J4s = C40204J4s.A03;
        if (c40204J4s == null) {
            Context applicationContext = context.getApplicationContext();
            LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
            c40204J4s = new C40204J4s();
            c40204J4s.A02 = new JPM();
            c40204J4s.A00 = applicationContext;
            c40204J4s.A01 = locationManager;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C40204J4s.A03 = c40204J4s;
        }
        C37357Hof c37357Hof = new C37357Hof(this, c40204J4s);
        this.A0H = c37357Hof;
        return c37357Hof;
    }

    public static ActionMenuView A03(HZ0 hz0) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) hz0.A0N;
        ActionBarOverlayLayout.A01(actionBarOverlayLayout);
        return ((K27) actionBarOverlayLayout.A06).A09.A0H;
    }

    public static C09460Kw A04(Context context) {
        C09460Kw c09460Kw;
        C09460Kw c09460Kw2;
        C09460Kw c09460KwA05 = null;
        if (Build.VERSION.SDK_INT < 33 && (c09460Kw = AbstractC42013Jtn.A01) != null) {
            c09460KwA05 = A05(AbstractC165617oR.A0A(context.getApplicationContext()));
            LocaleList localeList = ((C09730Mi) c09460Kw.A00).A00;
            if (localeList.isEmpty()) {
                c09460Kw2 = C09460Kw.A01;
            } else {
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                int i = 0;
                while (true) {
                    int size = localeList.size();
                    LocaleList localeList2 = ((C09730Mi) c09460KwA05.A00).A00;
                    if (i >= size + localeList2.size()) {
                        break;
                    }
                    Locale locale = i < localeList.size() ? localeList.get(i) : localeList2.get(i - localeList.size());
                    if (locale != null) {
                        linkedHashSetA1B.add(locale);
                    }
                    i++;
                }
                c09460Kw2 = new C09460Kw(new C09730Mi(new LocaleList((Locale[]) linkedHashSetA1B.toArray(new Locale[linkedHashSetA1B.size()]))));
            }
            if (!((C09730Mi) c09460Kw2.A00).A00.isEmpty()) {
                return c09460Kw2;
            }
        }
        return c09460KwA05;
    }

    public static C09460Kw A05(Configuration configuration) {
        return C09460Kw.A00(configuration.getLocales().toLanguageTags());
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0110, code lost:
    
        if (r0.getCount() > 0) goto L156;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A06(KeyEvent keyEvent, C40239J6c c40239J6c) {
        Context contextA02;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (c40239J6c.A0C || this.A0U) {
            return;
        }
        int i2 = c40239J6c.A01;
        if (i2 == 0 && (AbstractC165617oR.A0A(this.A0j).screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.A0A.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, c40239J6c.A0A)) {
            A0Y(c40239J6c, true);
            return;
        }
        Context context = this.A0j;
        ViewManager viewManager = (ViewManager) context.getSystemService("window");
        if (viewManager == null || !A0D(keyEvent, c40239J6c, this)) {
            return;
        }
        ViewGroup viewGroup = c40239J6c.A08;
        if (viewGroup != null && !c40239J6c.A0E) {
            View view = c40239J6c.A06;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                i = -1;
                if (layoutParams.width != -1) {
                }
            }
            c40239J6c.A0B = false;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams2.gravity = c40239J6c.A02;
            layoutParams2.windowAnimations = c40239J6c.A03;
            viewManager.addView(c40239J6c.A08, layoutParams2);
            c40239J6c.A0C = true;
            if (i2 != 0) {
                A0V();
                return;
            }
            return;
        }
        if (viewGroup == null) {
            A0A(this);
            JB6 jb6 = this.A0E;
            if (jb6 == null || (contextA02 = jb6.A02()) == null) {
                contextA02 = context;
            }
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            Resources.Theme themeNewTheme = contextA02.getResources().newTheme();
            themeNewTheme.setTo(contextA02.getTheme());
            themeNewTheme.resolveAttribute(com.facebook.orca.R.attr._name_removed__res_0x7f040013, typedValueA0g, true);
            int i3 = typedValueA0g.resourceId;
            if (i3 != 0) {
                themeNewTheme.applyStyle(i3, true);
            }
            themeNewTheme.resolveAttribute(com.facebook.orca.R.attr._name_removed__res_0x7f040a82, typedValueA0g, true);
            int i4 = typedValueA0g.resourceId;
            if (i4 == 0) {
                i4 = C01942._name_removed__res_0x7f1f04a8;
            }
            themeNewTheme.applyStyle(i4, true);
            C5Z2 c5z2 = new C5Z2(contextA02, 0);
            c5z2.getTheme().setTo(themeNewTheme);
            c40239J6c.A04 = c5z2;
            TypedArray typedArrayObtainStyledAttributes = c5z2.obtainStyledAttributes(AbstractC1072351x.A09);
            c40239J6c.A00 = typedArrayObtainStyledAttributes.getResourceId(86, 0);
            c40239J6c.A03 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            typedArrayObtainStyledAttributes.recycle();
            c40239J6c.A08 = new C37383HpJ(c40239J6c.A04, this);
            c40239J6c.A02 = 81;
        } else if (c40239J6c.A0E && viewGroup.getChildCount() > 0) {
            c40239J6c.A08.removeAllViews();
        }
        View view2 = c40239J6c.A06;
        if (view2 == null) {
            if (c40239J6c.A0A != null) {
                C42292K1x c42292K1x = this.A0J;
                if (c42292K1x == null) {
                    c42292K1x = new C42292K1x(this);
                    this.A0J = c42292K1x;
                }
                if (c40239J6c.A09 == null) {
                    Context context2 = c40239J6c.A04;
                    K21 k21 = new K21();
                    k21.A00 = C01932._name_removed__res_0x7f1e0028;
                    k21.A01 = context2;
                    k21.A02 = LayoutInflater.from(context2);
                    c40239J6c.A09 = k21;
                    k21.A06 = c42292K1x;
                    K2O k2o = c40239J6c.A0A;
                    k2o.A08(k2o.A0M, k21);
                }
                K21 k212 = c40239J6c.A09;
                ViewGroup viewGroup2 = c40239J6c.A08;
                if (k212.A03 == null) {
                    k212.A03 = (ExpandedMenuView) k212.A02.inflate(C01932._name_removed__res_0x7f1e0025, viewGroup2, false);
                    C37279HmK c37279HmK = k212.A04;
                    if (c37279HmK == null) {
                        c37279HmK = new C37279HmK(k212);
                        k212.A04 = c37279HmK;
                    }
                    k212.A03.setAdapter((ListAdapter) c37279HmK);
                    k212.A03.setOnItemClickListener(k212);
                }
                ExpandedMenuView expandedMenuView = k212.A03;
                c40239J6c.A07 = expandedMenuView;
                if (expandedMenuView != null) {
                }
            }
            c40239J6c.A0E = true;
            return;
        }
        c40239J6c.A07 = view2;
        if (c40239J6c.A06 == null) {
            K21 k213 = c40239J6c.A09;
            C37279HmK c37279HmK2 = k213.A04;
            if (c37279HmK2 == null) {
                c37279HmK2 = new C37279HmK(k213);
                k213.A04 = c37279HmK2;
            }
        }
        ViewGroup.LayoutParams layoutParams3 = c40239J6c.A07.getLayoutParams();
        if (layoutParams3 == null) {
            layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
        }
        c40239J6c.A08.setBackgroundResource(c40239J6c.A00);
        ViewParent parent = c40239J6c.A07.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(c40239J6c.A07);
        }
        c40239J6c.A08.addView(c40239J6c.A07, layoutParams3);
        if (!c40239J6c.A07.hasFocus()) {
            c40239J6c.A07.requestFocus();
        }
        i = -2;
        c40239J6c.A0B = false;
        WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
        layoutParams22.gravity = c40239J6c.A02;
        layoutParams22.windowAnimations = c40239J6c.A03;
        viewManager.addView(c40239J6c.A08, layoutParams22);
        c40239J6c.A0C = true;
        if (i2 != 0) {
        }
    }

    private void A07(Window window) {
        if (this.A0A != null) {
            throw AnonymousClass001.A0P("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof HZa) {
            throw AnonymousClass001.A0P("AppCompat has already installed itself into the Window");
        }
        HZa hZa = new HZa(callback, this);
        this.A0F = hZa;
        window.setCallback(hZa);
        Context context = this.A0j;
        C1072451y c1072451y = new C1072451y(context, context.obtainStyledAttributes((AttributeSet) null, A0p));
        Drawable drawableA02 = c1072451y.A02(0);
        if (drawableA02 != null) {
            window.setBackgroundDrawable(drawableA02);
        }
        c1072451y.A02.recycle();
        this.A0A = window;
        if (Build.VERSION.SDK_INT < 33 || this.A0D != null) {
            return;
        }
        A0U();
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0072, code lost:
    
        if (r6 != null) goto L159;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(HZ0 hz0) {
        ViewGroup viewGroup;
        InterfaceC44595KzF interfaceC44595KzF;
        if (hz0.A0d) {
            return;
        }
        Context context = hz0.A0j;
        int[] iArr = AbstractC1072351x.A09;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw AnonymousClass001.A0P("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            if (hz0.A0X) {
                hz0.A0X = false;
            }
            A0B(hz0);
            hz0.A0e = true;
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false) && !hz0.A0e) {
            A0B(hz0);
            hz0.A0X = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            A0B(hz0);
            hz0.A0b = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            if (hz0.A0d) {
                A0B(hz0);
            }
            hz0.A0c = true;
        }
        hz0.A0Z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        A09(hz0);
        hz0.A0A.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (hz0.A0e) {
            boolean z = hz0.A0c;
            int i = C01932._name_removed__res_0x7f1e002d;
            if (z) {
                i = C01932._name_removed__res_0x7f1e002e;
            }
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(i, (ViewGroup) null);
        } else {
            if (!hz0.A0Z) {
                if (hz0.A0X) {
                    TypedValue typedValueA0g = AbstractC36435HSq.A0g();
                    context.getTheme().resolveAttribute(com.facebook.orca.R.attr._name_removed__res_0x7f04001a, typedValueA0g, true);
                    int i2 = typedValueA0g.resourceId;
                    viewGroup = (ViewGroup) LayoutInflater.from(i2 != 0 ? new C5Z2(context, i2) : context).inflate(C01932._name_removed__res_0x7f1e002f, (ViewGroup) null);
                    InterfaceC44409KwD interfaceC44409KwD = (InterfaceC44409KwD) viewGroup.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b067d);
                    hz0.A0N = interfaceC44409KwD;
                    Window.Callback callback = hz0.A0A.getCallback();
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC44409KwD;
                    ActionBarOverlayLayout.A01(actionBarOverlayLayout);
                    ((K27) actionBarOverlayLayout.A06).A07 = callback;
                    if (hz0.A0b) {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) hz0.A0N;
                        ActionBarOverlayLayout.A01(actionBarOverlayLayout2);
                        actionBarOverlayLayout2.A08 = true;
                    }
                    C0B9.A00(viewGroup, new C36573HZf(hz0, 0));
                    if (hz0.A0N == null) {
                        hz0.A0C = ECF.A0D(viewGroup, com.facebook.orca.R.id._name_removed__res_0x7f0b1707);
                    }
                    try {
                        Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
                        if (!method.isAccessible()) {
                            method.setAccessible(true);
                        }
                        method.invoke(viewGroup, null);
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0050);
                    ViewGroup viewGroup2 = (ViewGroup) hz0.A0A.findViewById(R.id.content);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(R.id.content);
                        if (viewGroup2 instanceof FrameLayout) {
                            viewGroup2.setForeground(null);
                        }
                    }
                    hz0.A0A.setContentView(viewGroup);
                    contentFrameLayout.A06 = new C36572HZe(hz0);
                    hz0.A09 = viewGroup;
                    Object obj = hz0.A0l;
                    CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : hz0.A0P;
                    if (!TextUtils.isEmpty(title)) {
                        InterfaceC44409KwD interfaceC44409KwD2 = hz0.A0N;
                        if (interfaceC44409KwD2 != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) interfaceC44409KwD2;
                            ActionBarOverlayLayout.A01(actionBarOverlayLayout3);
                            interfaceC44595KzF = actionBarOverlayLayout3.A06;
                        } else {
                            JB6 jb6 = hz0.A0E;
                            if (jb6 != null) {
                                interfaceC44595KzF = jb6 instanceof C37355Hod ? ((C37355Hod) jb6).A0B : ((C37354Hoc) jb6).A02;
                            } else {
                                TextView textView = hz0.A0C;
                                if (textView != null) {
                                    textView.setText(title);
                                }
                            }
                        }
                        interfaceC44595KzF.D6r(title);
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) hz0.A09.findViewById(R.id.content);
                    View decorView = hz0.A0A.getDecorView();
                    contentFrameLayout2.A07.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    if (contentFrameLayout2.isLaidOut()) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
                    TypedValue typedValueA0g2 = contentFrameLayout2.A04;
                    if (typedValueA0g2 == null) {
                        typedValueA0g2 = AbstractC36435HSq.A0g();
                        contentFrameLayout2.A04 = typedValueA0g2;
                    }
                    typedArrayObtainStyledAttributes2.getValue(124, typedValueA0g2);
                    TypedValue typedValueA0g3 = contentFrameLayout2.A05;
                    if (typedValueA0g3 == null) {
                        typedValueA0g3 = AbstractC36435HSq.A0g();
                        contentFrameLayout2.A05 = typedValueA0g3;
                    }
                    typedArrayObtainStyledAttributes2.getValue(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, typedValueA0g3);
                    if (typedArrayObtainStyledAttributes2.hasValue(122)) {
                        TypedValue typedValueA0g4 = contentFrameLayout2.A02;
                        if (typedValueA0g4 == null) {
                            typedValueA0g4 = AbstractC36435HSq.A0g();
                            contentFrameLayout2.A02 = typedValueA0g4;
                        }
                        typedArrayObtainStyledAttributes2.getValue(122, typedValueA0g4);
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(123)) {
                        TypedValue typedValueA0g5 = contentFrameLayout2.A03;
                        if (typedValueA0g5 == null) {
                            typedValueA0g5 = AbstractC36435HSq.A0g();
                            contentFrameLayout2.A03 = typedValueA0g5;
                        }
                        typedArrayObtainStyledAttributes2.getValue(123, typedValueA0g5);
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS)) {
                        TypedValue typedValueA0g6 = contentFrameLayout2.A00;
                        if (typedValueA0g6 == null) {
                            typedValueA0g6 = AbstractC36435HSq.A0g();
                            contentFrameLayout2.A00 = typedValueA0g6;
                        }
                        typedArrayObtainStyledAttributes2.getValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, typedValueA0g6);
                    }
                    if (typedArrayObtainStyledAttributes2.hasValue(121)) {
                        TypedValue typedValueA0g7 = contentFrameLayout2.A01;
                        if (typedValueA0g7 == null) {
                            typedValueA0g7 = AbstractC36435HSq.A0g();
                            contentFrameLayout2.A01 = typedValueA0g7;
                        }
                        typedArrayObtainStyledAttributes2.getValue(121, typedValueA0g7);
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    hz0.A0d = true;
                    C40239J6c c40239J6cA0T = hz0.A0T(0);
                    if (hz0.A0U || c40239J6cA0T.A0A != null) {
                        return;
                    }
                    hz0.A01 = (1 << MinidumpReader.MODULE_FULL_SIZE) | hz0.A01;
                    if (hz0.A0Y) {
                        return;
                    }
                    hz0.A0A.getDecorView().postOnAnimation(hz0.A0m);
                    hz0.A0Y = true;
                    return;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("AppCompat does not support the current theme features: { windowActionBar: ");
                sbA0k.append(hz0.A0X);
                sbA0k.append(", windowActionBarOverlay: ");
                sbA0k.append(hz0.A0b);
                sbA0k.append(", android:windowIsFloating: ");
                sbA0k.append(hz0.A0Z);
                sbA0k.append(", windowActionModeOverlay: ");
                sbA0k.append(hz0.A0c);
                sbA0k.append(", windowNoTitle: ");
                sbA0k.append(hz0.A0e);
                throw AnonymousClass001.A0M(" }", sbA0k);
            }
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e0024, (ViewGroup) null);
            hz0.A0b = false;
            hz0.A0X = false;
        }
    }

    public static void A09(HZ0 hz0) {
        if (hz0.A0A == null) {
            Object obj = hz0.A0l;
            if (obj instanceof Activity) {
                hz0.A07(((Activity) obj).getWindow());
            }
        }
        if (hz0.A0A == null) {
            throw AnonymousClass001.A0P("We have not been given a Window");
        }
    }

    public static void A0A(HZ0 hz0) {
        C37355Hod c37355Hod;
        A08(hz0);
        if (hz0.A0X && hz0.A0E == null) {
            Object obj = hz0.A0l;
            if (obj instanceof Activity) {
                c37355Hod = new C37355Hod((Activity) obj, hz0.A0b);
            } else if (!(obj instanceof Dialog)) {
                return;
            } else {
                c37355Hod = new C37355Hod((Dialog) obj);
            }
            hz0.A0E = c37355Hod;
            boolean z = hz0.A0V;
            C37355Hod c37355Hod2 = c37355Hod;
            if (c37355Hod2.A0E) {
                return;
            }
            c37355Hod2.A05(AbstractC36437HSs.A03(z ? 1 : 0), 4);
        }
    }

    public static void A0B(HZ0 hz0) {
        if (hz0.A0d) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0C(HZ0 hz0, boolean z, boolean z2) throws PackageManager.NameNotFoundException {
        int i;
        if (hz0.A0U) {
            return;
        }
        int i2 = hz0.A02;
        if (i2 == -100) {
            i2 = -100;
        }
        Context context = hz0.A0j;
        int iA00 = i2 != -100 ? A00(context, hz0, i2) : -1;
        int i3 = Build.VERSION.SDK_INT;
        C09460Kw c09460KwA04 = i3 < 33 ? A04(context) : null;
        if (!z2 && c09460KwA04 != null) {
            c09460KwA04 = A05(AbstractC165617oR.A0A(context));
        }
        Configuration configurationA01 = A01(context, null, c09460KwA04, iA00, false);
        if (!hz0.A0R) {
            Object obj = hz0.A0l;
            if (obj instanceof Activity) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    i = 0;
                } else {
                    try {
                        ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i3 >= 29 ? 269221888 : 786432);
                        if (activityInfo != null) {
                            hz0.A00 = activityInfo.configChanges;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        hz0.A00 = 0;
                    }
                    hz0.A0R = true;
                    i = hz0.A00;
                }
            } else {
                hz0.A0R = true;
                i = hz0.A00;
            }
        }
        Configuration configurationA0A = hz0.A04;
        if (configurationA0A == null) {
            configurationA0A = AbstractC165617oR.A0A(context);
        }
        int i4 = configurationA0A.uiMode & 48;
        int i5 = configurationA01.uiMode & 48;
        C09460Kw c09460KwA05 = A05(configurationA0A);
        C09460Kw c09460KwA052 = c09460KwA04 == null ? null : A05(configurationA01);
        int i6 = i4 != i5 ? 512 : 0;
        if (c09460KwA052 != null && !c09460KwA05.equals(c09460KwA052)) {
            i6 = i6 | 4 | Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
        }
        if (((i ^ (-1)) & i6) != 0 && z && hz0.A0S && (A0o || hz0.A0T)) {
            Object obj2 = hz0.A0l;
            if (obj2 instanceof Activity) {
                Activity activity = (Activity) obj2;
                if (!activity.isChild()) {
                    if (i3 >= 31 && (i6 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                        AbstractC22355AkG.A0B(activity).setLayoutDirection(configurationA01.getLayoutDirection());
                    }
                    activity.recreate();
                }
            }
        } else if (i6 != 0) {
            boolean z3 = (i & i6) == i6;
            Resources resources = context.getResources();
            Configuration configuration = new Configuration(resources.getConfiguration());
            configuration.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            if (c09460KwA052 != null) {
                configuration.setLocales(LocaleList.forLanguageTags(((C09730Mi) c09460KwA052.A00).A00.toLanguageTags()));
            }
            resources.updateConfiguration(configuration, null);
            int i7 = hz0.A03;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(hz0.A03, true);
            }
            if (z3) {
                Object obj3 = hz0.A0l;
                if (obj3 instanceof Activity) {
                    Activity activity2 = (Activity) obj3;
                    if (!(activity2 instanceof LifecycleOwner) ? !(!hz0.A0T || hz0.A0U) : ((LifecycleOwner) activity2).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                        activity2.onConfigurationChanged(configuration);
                    }
                }
            }
        }
        if (c09460KwA052 != null) {
            LocaleList.setDefault(LocaleList.forLanguageTags(((C09730Mi) A05(AbstractC165617oR.A0A(context)).A00).A00.toLanguageTags()));
        }
        if (i2 == 0) {
            hz0.A02(context).A01();
        } else {
            AbstractC40908JXl abstractC40908JXl = hz0.A0H;
            if (abstractC40908JXl != null) {
                abstractC40908JXl.A00();
            }
            if (i2 == 3) {
                AbstractC40908JXl c37356Hoe = hz0.A0G;
                if (c37356Hoe == null) {
                    c37356Hoe = new C37356Hoe(context, hz0);
                    hz0.A0G = c37356Hoe;
                }
                c37356Hoe.A01();
                return;
            }
        }
        AbstractC40908JXl abstractC40908JXl2 = hz0.A0G;
        if (abstractC40908JXl2 != null) {
            abstractC40908JXl2.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00d9 A[PHI: r7
      0x00d9: PHI (r7v1 X.K2O) = (r7v0 X.K2O), (r7v9 X.K2O) binds: [B:123:0x0051, B:147:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0D(KeyEvent keyEvent, C40239J6c c40239J6c, HZ0 hz0) {
        InterfaceC44409KwD interfaceC44409KwD;
        InterfaceC44409KwD interfaceC44409KwD2;
        Resources.Theme themeNewTheme;
        InterfaceC44409KwD interfaceC44409KwD3;
        if (!hz0.A0U) {
            if (c40239J6c.A0D) {
                return true;
            }
            C40239J6c c40239J6c2 = hz0.A0I;
            if (c40239J6c2 != null && c40239J6c2 != c40239J6c) {
                hz0.A0Y(c40239J6c2, false);
            }
            Window.Callback callback = hz0.A0A.getCallback();
            if (callback != null) {
                c40239J6c.A06 = callback.onCreatePanelView(c40239J6c.A01);
            }
            int i = c40239J6c.A01;
            if (i != 0) {
                boolean z = false;
                if (i == 108) {
                    z = true;
                    InterfaceC44409KwD interfaceC44409KwD4 = hz0.A0N;
                    if (interfaceC44409KwD4 != null) {
                        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC44409KwD4;
                        ActionBarOverlayLayout.A01(actionBarOverlayLayout);
                        ((K27) actionBarOverlayLayout.A06).A0D = true;
                    }
                }
                if (c40239J6c.A06 == null && (!z || !(hz0.A0E instanceof C37354Hoc))) {
                    K2O k2o = c40239J6c.A0A;
                    if (k2o == null || c40239J6c.A0F) {
                        if (k2o == null) {
                            Context context = hz0.A0j;
                            int i2 = c40239J6c.A01;
                            if ((i2 == 0 || i2 == 108) && hz0.A0N != null) {
                                TypedValue typedValueA0g = AbstractC36435HSq.A0g();
                                Resources.Theme theme = context.getTheme();
                                theme.resolveAttribute(com.facebook.orca.R.attr._name_removed__res_0x7f04001a, typedValueA0g, true);
                                if (typedValueA0g.resourceId != 0) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                    themeNewTheme.applyStyle(typedValueA0g.resourceId, true);
                                    themeNewTheme.resolveAttribute(com.facebook.orca.R.attr._name_removed__res_0x7f04001b, typedValueA0g, true);
                                } else {
                                    theme.resolveAttribute(com.facebook.orca.R.attr._name_removed__res_0x7f04001b, typedValueA0g, true);
                                    themeNewTheme = null;
                                }
                                if (typedValueA0g.resourceId != 0) {
                                    if (themeNewTheme == null) {
                                        themeNewTheme = context.getResources().newTheme();
                                        themeNewTheme.setTo(theme);
                                    }
                                    themeNewTheme.applyStyle(typedValueA0g.resourceId, true);
                                } else if (themeNewTheme != null) {
                                }
                                C5Z2 c5z2 = new C5Z2(context, 0);
                                c5z2.getTheme().setTo(themeNewTheme);
                                context = c5z2;
                            }
                            K2O k2o2 = new K2O(context);
                            k2o2.A03 = hz0;
                            K2O k2o3 = c40239J6c.A0A;
                            if (k2o2 != k2o3) {
                                if (k2o3 != null) {
                                    k2o3.A0B(c40239J6c.A09);
                                }
                                c40239J6c.A0A = k2o2;
                                K21 k21 = c40239J6c.A09;
                                if (k21 != null) {
                                    k2o2.A08(k2o2.A0M, k21);
                                }
                            }
                            k2o = c40239J6c.A0A;
                            if (k2o != null) {
                                if (z && (interfaceC44409KwD2 = hz0.A0N) != null) {
                                    C42291K1w c42291K1w = hz0.A0h;
                                    if (c42291K1w == null) {
                                        c42291K1w = new C42291K1w(hz0);
                                        hz0.A0h = c42291K1w;
                                    }
                                    interfaceC44409KwD2.D1I(k2o, c42291K1w);
                                }
                                K2O k2o4 = c40239J6c.A0A;
                                k2o4.A07();
                                if (callback.onCreatePanelMenu(i, k2o4)) {
                                    c40239J6c.A0F = false;
                                } else {
                                    K2O k2o5 = c40239J6c.A0A;
                                    if (null != k2o5) {
                                        k2o5.A0B(c40239J6c.A09);
                                        c40239J6c.A0A = null;
                                    }
                                    if (z && (interfaceC44409KwD = hz0.A0N) != null) {
                                        interfaceC44409KwD.D1I(null, hz0.A0h);
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                    K2O k2o6 = c40239J6c.A0A;
                    k2o6.A07();
                    Bundle bundle = c40239J6c.A05;
                    if (bundle != null) {
                        k2o6.A09(bundle);
                        c40239J6c.A05 = null;
                    }
                    if (!callback.onPreparePanel(0, c40239J6c.A06, c40239J6c.A0A)) {
                        if (z && (interfaceC44409KwD3 = hz0.A0N) != null) {
                            interfaceC44409KwD3.D1I(null, hz0.A0h);
                        }
                        c40239J6c.A0A.A06();
                        return false;
                    }
                    c40239J6c.A0A.setQwertyMode(AbstractC93754aD.A1U(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType(), 1));
                    c40239J6c.A0A.A06();
                }
                c40239J6c.A0D = true;
                c40239J6c.A0B = false;
                hz0.A0I = c40239J6c;
                return true;
            }
        }
        return false;
    }

    private void A0U() {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcherA00 = null;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.A0D;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.A0g) != null) {
            AbstractC41806Jnz.A02(onBackInvokedDispatcher, onBackInvokedCallback);
            this.A0g = null;
        }
        Object obj = this.A0l;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                onBackInvokedDispatcherA00 = AbstractC41806Jnz.A00(activity);
            }
        }
        this.A0D = onBackInvokedDispatcherA00;
        A0V();
    }

    public C40239J6c A0T(int i) {
        C40239J6c[] c40239J6cArr = this.A0f;
        if (c40239J6cArr == null || c40239J6cArr.length <= i) {
            C40239J6c[] c40239J6cArr2 = new C40239J6c[i + 1];
            if (c40239J6cArr != null) {
                System.arraycopy(c40239J6cArr, 0, c40239J6cArr2, 0, c40239J6cArr.length);
            }
            this.A0f = c40239J6cArr2;
            c40239J6cArr = c40239J6cArr2;
        }
        C40239J6c c40239J6c = c40239J6cArr[i];
        if (c40239J6c != null) {
            return c40239J6c;
        }
        C40239J6c c40239J6c2 = new C40239J6c();
        c40239J6c2.A01 = i;
        c40239J6c2.A0E = false;
        c40239J6cArr[i] = c40239J6c2;
        return c40239J6c2;
    }

    public void A0V() {
        C42279K1k c42279K1kA01;
        if (Build.VERSION.SDK_INT >= 33) {
            if (this.A0D == null || (!A0T(0).A0C && this.A0L == null)) {
                OnBackInvokedCallback onBackInvokedCallback = this.A0g;
                if (onBackInvokedCallback == null) {
                    return;
                }
                AbstractC41806Jnz.A02(this.A0D, onBackInvokedCallback);
                c42279K1kA01 = null;
            } else if (this.A0g != null) {
                return;
            } else {
                c42279K1kA01 = AbstractC41806Jnz.A01(this, this.A0D);
            }
            this.A0g = c42279K1kA01;
        }
    }

    public void A0W(int i) {
        C40239J6c c40239J6cA0T = A0T(i);
        if (c40239J6cA0T.A0A != null) {
            Bundle bundleA0G = C18N.A0G();
            c40239J6cA0T.A0A.A0A(bundleA0G);
            if (bundleA0G.size() > 0) {
                c40239J6cA0T.A05 = bundleA0G;
            }
            K2O k2o = c40239J6cA0T.A0A;
            k2o.A07();
            k2o.clear();
        }
        c40239J6cA0T.A0F = true;
        c40239J6cA0T.A0E = true;
        if ((i == 108 || i == 0) && this.A0N != null) {
            C40239J6c c40239J6cA0T2 = A0T(0);
            c40239J6cA0T2.A0D = false;
            A0D(null, c40239J6cA0T2, this);
        }
    }

    public void A0X(Menu menu, C40239J6c c40239J6c, int i) {
        if (menu == null) {
            menu = c40239J6c.A0A;
        }
        if (!c40239J6c.A0C || this.A0U) {
            return;
        }
        HZa hZa = this.A0F;
        Window.Callback callback = this.A0A.getCallback();
        try {
            hZa.A03 = true;
            callback.onPanelClosed(i, menu);
        } finally {
            hZa.A03 = false;
        }
    }

    public void A0Y(C40239J6c c40239J6c, boolean z) {
        ViewGroup viewGroup;
        InterfaceC44409KwD interfaceC44409KwD;
        if (z && c40239J6c.A01 == 0 && (interfaceC44409KwD = this.A0N) != null && interfaceC44409KwD.BZm()) {
            A0Z(c40239J6c.A0A);
            return;
        }
        ViewManager viewManager = (ViewManager) this.A0j.getSystemService("window");
        if (viewManager != null && c40239J6c.A0C && (viewGroup = c40239J6c.A08) != null) {
            viewManager.removeView(viewGroup);
            if (z) {
                A0X(null, c40239J6c, c40239J6c.A01);
            }
        }
        c40239J6c.A0D = false;
        c40239J6c.A0B = false;
        c40239J6c.A0C = false;
        c40239J6c.A07 = null;
        c40239J6c.A0E = true;
        if (this.A0I == c40239J6c) {
            this.A0I = null;
        }
        if (c40239J6c.A01 == 0) {
            A0V();
        }
    }

    public void A0Z(K2O k2o) {
        if (this.A0i) {
            return;
        }
        this.A0i = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.A0N;
        ActionBarOverlayLayout.A01(actionBarOverlayLayout);
        actionBarOverlayLayout.A06.AOo();
        Window.Callback callback = this.A0A.getCallback();
        if (callback != null && !this.A0U) {
            callback.onPanelClosed(MinidumpReader.MODULE_FULL_SIZE, k2o);
        }
        this.A0i = false;
    }

    public boolean A0a() {
        InterfaceC44595KzF interfaceC44595KzF;
        boolean z = this.A0a;
        this.A0a = false;
        C40239J6c c40239J6cA0T = A0T(0);
        if (c40239J6cA0T.A0C) {
            if (!z) {
                A0Y(c40239J6cA0T, true);
            }
            return true;
        }
        J85 j85 = this.A0L;
        if (j85 != null) {
            j85.A00();
            return true;
        }
        A0A(this);
        JB6 jb6 = this.A0E;
        if (jb6 != null) {
            if (jb6 instanceof C37355Hod) {
                interfaceC44595KzF = ((C37355Hod) jb6).A0B;
                if (interfaceC44595KzF != null) {
                }
            } else {
                interfaceC44595KzF = ((C37354Hoc) jb6).A02;
            }
            Toolbar toolbar = ((K27) interfaceC44595KzF).A09;
            K20 k20 = toolbar.A0J;
            if (k20 != null && k20.A01 != null) {
                toolbar.A0G();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x00a9, code lost:
    
        if (r1 != false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x00e4, code lost:
    
        if (A0D(r7, r4, r6) != false) goto L166;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0b(KeyEvent keyEvent) {
        boolean zA01;
        ActionMenuView actionMenuView;
        K23 k23;
        ActionMenuView actionMenuViewA03;
        K23 k232;
        Object obj = this.A0l;
        if ((obj instanceof C0N0) || (obj instanceof AbstractDialogC36569HYz)) {
            this.A0A.getDecorView();
        }
        if (keyEvent.getKeyCode() == 82) {
            HZa hZa = this.A0F;
            Window.Callback callback = this.A0A.getCallback();
            try {
                hZa.A01 = true;
                if (callback.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
            } finally {
                hZa.A01 = false;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.A0a = (keyEvent.getFlags() & 128) != 0;
                return false;
            }
            if (keyCode != 82) {
                return false;
            }
            if (keyEvent.getRepeatCount() == 0) {
                C40239J6c c40239J6cA0T = A0T(0);
                if (!c40239J6cA0T.A0C) {
                    A0D(keyEvent, c40239J6cA0T, this);
                }
            }
        } else {
            if (keyCode == 4) {
                return A0a();
            }
            if (keyCode != 82) {
                return false;
            }
            if (this.A0L == null) {
                C40239J6c c40239J6cA0T2 = A0T(0);
                InterfaceC44409KwD interfaceC44409KwD = this.A0N;
                if (interfaceC44409KwD != null) {
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC44409KwD;
                    ActionBarOverlayLayout.A01(actionBarOverlayLayout);
                    Toolbar toolbar = ((K27) actionBarOverlayLayout.A06).A09;
                    if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.A0H) != null && actionMenuView.A09 && !ViewConfiguration.get(this.A0j).hasPermanentMenuKey()) {
                        if (this.A0N.BZm()) {
                            ActionMenuView actionMenuViewA032 = A03(this);
                            if (actionMenuViewA032 != null && (k23 = actionMenuViewA032.A07) != null) {
                                zA01 = k23.A01();
                            }
                        } else if (!this.A0U && A0D(keyEvent, c40239J6cA0T2, this) && (actionMenuViewA03 = A03(this)) != null && (k232 = actionMenuViewA03.A07) != null) {
                            zA01 = k232.A03();
                        }
                    }
                }
                zA01 = c40239J6cA0T2.A0C;
                if (zA01 || c40239J6cA0T2.A0B) {
                    A0Y(c40239J6cA0T2, true);
                } else if (c40239J6cA0T2.A0D) {
                    if (c40239J6cA0T2.A0F) {
                        c40239J6cA0T2.A0D = false;
                    }
                    A06(keyEvent, c40239J6cA0T2);
                    AudioManager audioManager = (AudioManager) this.A0j.getApplicationContext().getSystemService("audio");
                    if (audioManager != null) {
                        audioManager.playSoundEffect(0);
                        return true;
                    }
                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                    return true;
                }
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC44405Kw9
    public boolean CEm(MenuItem menuItem, K2O k2o) {
        Window.Callback callback = this.A0A.getCallback();
        if (callback == null || this.A0U) {
            return false;
        }
        K2O k2oA03 = k2o.A03();
        C40239J6c[] c40239J6cArr = this.A0f;
        if (c40239J6cArr == null) {
            return false;
        }
        for (C40239J6c c40239J6c : c40239J6cArr) {
            if (c40239J6c != null && c40239J6c.A0A == k2oA03) {
                return callback.onMenuItemSelected(c40239J6c.A01, menuItem);
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC44405Kw9
    public void CEs(K2O k2o) {
        ActionMenuView actionMenuView;
        K23 k23;
        K23 k232;
        ActionMenuView actionMenuViewA03;
        K23 k233;
        InterfaceC44409KwD interfaceC44409KwD = this.A0N;
        if (interfaceC44409KwD != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC44409KwD;
            ActionBarOverlayLayout.A01(actionBarOverlayLayout);
            Toolbar toolbar = ((K27) actionBarOverlayLayout.A06).A09;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.A0H) != null && actionMenuView.A09 && (!ViewConfiguration.get(this.A0j).hasPermanentMenuKey() || ((actionMenuViewA03 = A03(this)) != null && (k233 = actionMenuViewA03.A07) != null && (k233.A0A != null || k233.A02())))) {
                Window.Callback callback = this.A0A.getCallback();
                if (this.A0N.BZm()) {
                    ActionMenuView actionMenuViewA032 = A03(this);
                    if (actionMenuViewA032 != null && (k232 = actionMenuViewA032.A07) != null) {
                        k232.A01();
                    }
                    if (this.A0U) {
                        return;
                    }
                    callback.onPanelClosed(MinidumpReader.MODULE_FULL_SIZE, A0T(0).A0A);
                    return;
                }
                if (callback == null || this.A0U) {
                    return;
                }
                if (this.A0Y && (this.A01 & 1) != 0) {
                    View decorView = this.A0A.getDecorView();
                    Runnable runnable = this.A0m;
                    decorView.removeCallbacks(runnable);
                    runnable.run();
                }
                C40239J6c c40239J6cA0T = A0T(0);
                K2O k2o2 = c40239J6cA0T.A0A;
                if (k2o2 == null || c40239J6cA0T.A0F || !callback.onPreparePanel(0, c40239J6cA0T.A06, k2o2)) {
                    return;
                }
                callback.onMenuOpened(MinidumpReader.MODULE_FULL_SIZE, c40239J6cA0T.A0A);
                ActionMenuView actionMenuViewA033 = A03(this);
                if (actionMenuViewA033 == null || (k23 = actionMenuViewA033.A07) == null) {
                    return;
                }
                k23.A03();
                return;
            }
        }
        C40239J6c c40239J6cA0T2 = A0T(0);
        c40239J6cA0T2.A0E = true;
        A0Y(c40239J6cA0T2, false);
        A06(null, c40239J6cA0T2);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        C41874Jqu c41874Jqu = this.A0K;
        if (c41874Jqu == null) {
            Context context2 = this.A0j;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(AbstractC1072351x.A09);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                c41874Jqu = new C41874Jqu();
                this.A0K = c41874Jqu;
            } else {
                try {
                    c41874Jqu = (C41874Jqu) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.A0K = c41874Jqu;
                } catch (Throwable unused) {
                    c41874Jqu = new C41874Jqu();
                    this.A0K = c41874Jqu;
                }
            }
        }
        return c41874Jqu.A01(str, context, attributeSet);
    }
}
