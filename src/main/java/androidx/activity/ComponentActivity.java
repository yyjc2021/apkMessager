package androidx.activity;

import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import p000X.A0J;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10740Re;
import p000X.AbstractC10760Rg;
import p000X.AbstractC10790Rk;
import p000X.AbstractC12320Yq;
import p000X.AbstractC12330Yr;
import p000X.AbstractC63202tV;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass072;
import p000X.AnonymousClass074;
import p000X.AnonymousClass075;
import p000X.AnonymousClass076;
import p000X.AnonymousClass078;
import p000X.AnonymousClass479;
import p000X.AnonymousClass494;
import p000X.C07260Aa;
import p000X.C07C;
import p000X.C07H;
import p000X.C07I;
import p000X.C07O;
import p000X.C08B;
import p000X.C08K;
import p000X.C0A9;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0KC;
import p000X.C0KU;
import p000X.C0ML;
import p000X.C0NP;
import p000X.C0NW;
import p000X.C0RN;
import p000X.C0RU;
import p000X.C0U1;
import p000X.C0mO;
import p000X.C17F;
import p000X.C21072A1i;
import p000X.C24750yX;
import p000X.C33831cq;
import p000X.C49A;
import p000X.C4Dy;
import p000X.C4FE;
import p000X.C53586QPu;
import p000X.InterfaceC09340Ke;
import p000X.InterfaceC09440Ks;
import p000X.InterfaceC09510Lb;
import p000X.InterfaceC09720Mh;

/* loaded from: classes.dex */
public abstract class ComponentActivity extends androidx.core.app.ComponentActivity implements LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, InterfaceC09720Mh, C0NW, AnonymousClass479, C49A, C4FE, C4Dy, InterfaceC09340Ke, InterfaceC09440Ks, InterfaceC09510Lb {
    public ViewModelStore _viewModelStore;
    public final C0RN activityResultRegistry;
    public int contentLayoutId;
    public final C0K4 defaultViewModelProviderFactory$delegate;
    public boolean dispatchingOnMultiWindowModeChanged;
    public boolean dispatchingOnPictureInPictureModeChanged;
    public final C0K4 fullyDrawnReporter$delegate;
    public final AtomicInteger nextLocalRequestCode;
    public final C0K4 onBackPressedDispatcher$delegate;
    public final CopyOnWriteArrayList onConfigurationChangedListeners;
    public final CopyOnWriteArrayList onMultiWindowModeChangedListeners;
    public final CopyOnWriteArrayList onNewIntentListeners;
    public final CopyOnWriteArrayList onPictureInPictureModeChangedListeners;
    public final CopyOnWriteArrayList onTrimMemoryListeners;
    public final CopyOnWriteArrayList onUserLeaveHintListeners;
    public final C0ML reportFullyDrawnExecutor;
    public final AnonymousClass076 savedStateRegistryController;
    public final AnonymousClass072 contextAwareHelper = new AnonymousClass072();
    public final AnonymousClass074 menuHostHelper = new AnonymousClass074(new Runnable() { // from class: X.073
        public static final String __redex_internal_original_name = "ComponentActivity$$ExternalSyntheticLambda0";

        @Override // java.lang.Runnable
        public final void run() {
            this.A00.invalidateOptionsMenu();
        }

        public /* synthetic */ AnonymousClass073() {
        }
    });

    public static /* synthetic */ void A08(ComponentActivity componentActivity, C08B c08b, Lifecycle.Event event) {
        C24750yX.A0G(event, 3);
        if (event == Lifecycle.Event.ON_CREATE) {
            c08b.A04(C0A9.A00(componentActivity));
        }
    }

    public static /* synthetic */ void A09(ComponentActivity componentActivity, Lifecycle.Event event) {
        C24750yX.A0G(event, 2);
        if (event == Lifecycle.Event.ON_DESTROY) {
            componentActivity.contextAwareHelper.A01 = null;
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.getViewModelStore().clear();
            }
            componentActivity.reportFullyDrawnExecutor.A3y();
        }
    }

    @Override // p000X.InterfaceC09340Ke
    public void A6i(C0KC c0kc) {
        C24750yX.A0G(c0kc, 0);
        AnonymousClass074 anonymousClass074 = this.menuHostHelper;
        anonymousClass074.A02.add(c0kc);
        anonymousClass074.A00.run();
    }

    @Override // p000X.AnonymousClass479
    public final void A6t(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        this.onConfigurationChangedListeners.add(c0u1);
    }

    @Override // p000X.C49A
    public final void A72(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        this.onMultiWindowModeChangedListeners.add(c0u1);
    }

    @Override // p000X.C4FE
    public final void A73(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        this.onPictureInPictureModeChangedListeners.add(c0u1);
    }

    @Override // p000X.C4Dy
    public final void A79(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        this.onTrimMemoryListeners.add(c0u1);
    }

    @Override // p000X.InterfaceC09340Ke
    public void Cp5(C0KC c0kc) {
        C24750yX.A0G(c0kc, 0);
        AnonymousClass074 anonymousClass074 = this.menuHostHelper;
        anonymousClass074.A02.remove(c0kc);
        anonymousClass074.A01.remove(c0kc);
        anonymousClass074.A00.run();
    }

    @Override // p000X.AnonymousClass479
    public final void Cp9(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        this.onConfigurationChangedListeners.remove(c0u1);
    }

    @Override // p000X.C49A
    public final void CpD(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        this.onMultiWindowModeChangedListeners.remove(c0u1);
    }

    @Override // p000X.C4FE
    public final void CpE(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        this.onPictureInPictureModeChangedListeners.remove(c0u1);
    }

    @Override // p000X.C4Dy
    public final void CpI(C0U1 c0u1) {
        C24750yX.A0G(c0u1, 0);
        this.onTrimMemoryListeners.remove(c0u1);
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public AbstractC63202tV getDefaultViewModelCreationExtras() {
        Bundle extras;
        C33831cq c33831cq = new C33831cq(null, null, 1);
        if (getApplication() != null) {
            AnonymousClass494 anonymousClass494 = ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY;
            Application application = getApplication();
            C24750yX.A0C(application);
            c33831cq.A01(anonymousClass494, application);
        }
        c33831cq.A01(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        c33831cq.A01(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            c33831cq.A01(SavedStateHandleSupport.DEFAULT_ARGS_KEY, extras);
        }
        return c33831cq;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        Iterator it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            ((C0U1) it.next()).accept(configuration);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        C24750yX.A0G(menu, 1);
        if (i == 0) {
            super.onCreatePanelMenu(i, menu);
            this.menuHostHelper.A01(menu, getMenuInflater());
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        C24750yX.A0G(menuItem, 1);
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.menuHostHelper.A02(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        C24750yX.A0G(configuration, 1);
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                ((C0U1) it.next()).accept(new A0J(configuration));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.onNewIntent(intent);
        Iterator it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            ((C0U1) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        C24750yX.A0G(menu, 1);
        Iterator it = this.menuHostHelper.A02.iterator();
        while (it.hasNext()) {
            ((C07O) ((C0KC) it.next())).A00.A11(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        C24750yX.A0G(configuration, 1);
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                ((C0U1) it.next()).accept(new C21072A1i(z, configuration));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        C24750yX.A0G(menu, 2);
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        this.menuHostHelper.A00(menu);
        return true;
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)} passing\n      in a {@link RequestMultiplePermissions} object for the {@link ActivityResultContract} and\n      handling the result in the {@link ActivityResultCallback#onActivityResult(Object) callback}.")
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        C24750yX.A0G(strArr, 1);
        C24750yX.A0G(iArr, 2);
        if (this.activityResultRegistry.A05(new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr), i, -1)) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C08K c08k;
        ViewModelStore viewModelStore = this._viewModelStore;
        if (viewModelStore == null && ((c08k = (C08K) getLastNonConfigurationInstance()) == null || (viewModelStore = c08k.A00) == null)) {
            return null;
        }
        C08K c08k2 = new C08K();
        c08k2.A00 = viewModelStore;
        return c08k2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        Lifecycle lifecycle = getLifecycle();
        if (lifecycle instanceof LifecycleRegistry) {
            if (lifecycle == null) {
                C24750yX.A0K(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
                throw C0RU.createAndThrow();
            }
            ((LifecycleRegistry) lifecycle).setCurrentState(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.savedStateRegistryController.A02(bundle);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartActivityForResult} object for the {@link ActivityResultContract}.")
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        C24750yX.A0G(intent, 0);
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartIntentSenderForResult} object for the\n      {@link ActivityResultContract}.")
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        C24750yX.A0G(intentSender, 0);
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public static /* synthetic */ Bundle A01(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        C0RN c0rn = componentActivity.activityResultRegistry;
        Map map = c0rn.A02;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c0rn.A01));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(c0rn.A00));
        return bundle;
    }

    public final void A03() {
        if (this._viewModelStore == null) {
            C08K c08k = (C08K) getLastNonConfigurationInstance();
            if (c08k != null) {
                this._viewModelStore = c08k.A00;
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new ViewModelStore();
            }
        }
    }

    public static /* synthetic */ void A04(ComponentActivity componentActivity) {
        Bundle bundleA00 = componentActivity.savedStateRegistryController.A00.A00("android:support:activity-result");
        if (bundleA00 != null) {
            C0RN c0rn = componentActivity.activityResultRegistry;
            ArrayList<Integer> integerArrayList = bundleA00.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA00.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleA00.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                c0rn.A01.addAll(stringArrayList2);
            }
            Bundle bundle = bundleA00.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle != null) {
                c0rn.A00.putAll(bundle);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                Map map = c0rn.A02;
                if (map.containsKey(str)) {
                    Object objRemove = map.remove(str);
                    if (!c0rn.A00.containsKey(str)) {
                        C07260Aa.A02(c0rn.A04).remove(objRemove);
                    }
                }
                Integer num = integerArrayList.get(i);
                C24750yX.A0C(num);
                int iIntValue = num.intValue();
                String str2 = stringArrayList.get(i);
                C24750yX.A0C(str2);
                Integer numValueOf = Integer.valueOf(iIntValue);
                c0rn.A04.put(numValueOf, str2);
                map.put(str2, numValueOf);
            }
        }
    }

    public C53586QPu A0B() {
        return (C53586QPu) this.fullyDrawnReporter$delegate.getValue();
    }

    public final void A2W(C0KU c0ku) {
        AnonymousClass072 anonymousClass072 = this.contextAwareHelper;
        if (anonymousClass072.A01 != null) {
            c0ku.By6();
        }
        anonymousClass072.A00.add(c0ku);
    }

    public final void A2X(C0U1 c0u1) {
        this.onNewIntentListeners.add(c0u1);
    }

    @Override // p000X.C0NW
    public final C0RN AXZ() {
        return this.activityResultRegistry;
    }

    @Override // p000X.InterfaceC09440Ks
    public final C08B B3B() {
        return (C08B) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return (ViewModelProvider.Factory) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    @Override // p000X.InterfaceC09720Mh
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistryController.A00;
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      with the appropriate {@link ActivityResultContract} and handling the result in the\n      {@link ActivityResultCallback#onActivityResult(Object) callback}.")
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.activityResultRegistry.A05(intent, i, i2)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // p000X.InterfaceC09510Lb
    public final AbstractC10740Re registerForActivityResult(AbstractC10790Rk abstractC10790Rk, C0NP c0np) {
        C0RN c0rn = this.activityResultRegistry;
        C24750yX.A0G(c0rn, 1);
        return c0rn.A01(c0np, abstractC10790Rk, this, AbstractC10760Rg.A0V("activity_rq#", this.nextLocalRequestCode.getAndIncrement()));
    }

    public ComponentActivity() {
        AnonymousClass076 anonymousClass076A00 = AnonymousClass075.A00(this);
        this.savedStateRegistryController = anonymousClass076A00;
        this.reportFullyDrawnExecutor = new AnonymousClass078(this);
        this.fullyDrawnReporter$delegate = AnonymousClass016.A01(new C07C(this));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new C0RN() { // from class: X.07D
            public C07D() {
            }

            @Override // p000X.C0RN
            public void A03(AbstractC10790Rk abstractC10790Rk, Object obj, final int i) {
                Bundle bundleExtra;
                ComponentActivity componentActivity = this.A00;
                final C10780Rj c10780RjA01 = abstractC10790Rk.A01(componentActivity, obj);
                if (c10780RjA01 != null) {
                    AnonymousClass001.A09().post(new Runnable() { // from class: X.0RL
                        public static final String __redex_internal_original_name = "ComponentActivity$activityResultRegistry$1$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C07D c07d = this.A01;
                            int i2 = i;
                            Object obj2 = c10780RjA01.A00;
                            String strA0c = AnonymousClass001.A0c(Integer.valueOf(i2), c07d.A04);
                            if (strA0c != null) {
                                C069808u c069808u = (C069808u) c07d.A06.get(strA0c);
                                if (c069808u == null) {
                                    ((C0RN) c07d).A00.remove(strA0c);
                                    c07d.A03.put(strA0c, obj2);
                                } else {
                                    C0NP c0np = c069808u.A00;
                                    if (c07d.A01.remove(strA0c)) {
                                        c0np.Bnz(obj2);
                                    }
                                }
                            }
                        }
                    });
                    return;
                }
                Intent intentA02 = abstractC10790Rk.A02(componentActivity, obj);
                if (intentA02.getExtras() != null) {
                    Bundle extras = intentA02.getExtras();
                    C24750yX.A0F(extras);
                    if (extras.getClassLoader() == null) {
                        intentA02.setExtrasClassLoader(componentActivity.getClassLoader());
                    }
                }
                if (intentA02.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                    bundleExtra = intentA02.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    intentA02.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                } else {
                    bundleExtra = null;
                }
                if (AnonymousClass001.A1W("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentA02)) {
                    String[] stringArrayExtra = intentA02.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    AbstractC36554HYh.A06(componentActivity, stringArrayExtra, i);
                    return;
                }
                if (!AnonymousClass001.A1W("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentA02)) {
                    componentActivity.startActivityForResult(intentA02, i, bundleExtra);
                    return;
                }
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentA02.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                try {
                    C24750yX.A0F(intentSenderRequest);
                    componentActivity.startIntentSenderForResult(intentSenderRequest.A03, i, intentSenderRequest.A02, intentSenderRequest.A00, intentSenderRequest.A01, 0, bundleExtra);
                } catch (IntentSender.SendIntentException e) {
                    AnonymousClass001.A09().post(new Runnable() { // from class: X.0RM
                        public static final String __redex_internal_original_name = "ComponentActivity$activityResultRegistry$1$$ExternalSyntheticLambda1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.A05(new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", e), i, 0);
                        }
                    });
                }
            }
        };
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList();
        this.onNewIntentListeners = new CopyOnWriteArrayList();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList();
        Lifecycle lifecycle = getLifecycle();
        if (lifecycle == null) {
            throw AnonymousClass001.A0P("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        lifecycle.addObserver(new C17F(this, 0));
        getLifecycle().addObserver(new C17F(this, 1));
        getLifecycle().addObserver(new C17F(this, 2));
        anonymousClass076A00.A00();
        SavedStateHandleSupport.enableSavedStateHandles(this);
        this.savedStateRegistryController.A00.A01(new C0mO(this, 0), "android:support:activity-result");
        A2W(new C0KU() { // from class: X.07G
            @Override // p000X.C0KU
            public final void By6() {
                ComponentActivity.A04(this.A00);
            }

            public /* synthetic */ C07G() {
            }
        });
        this.defaultViewModelProviderFactory$delegate = AnonymousClass016.A01(new C07H(this));
        this.onBackPressedDispatcher$delegate = AnonymousClass016.A01(new C07I(this));
    }

    public final void A0A(C08B c08b) {
        getLifecycle().addObserver(new LifecycleEventObserver(this) { // from class: X.08I
            public final /* synthetic */ ComponentActivity A00;
            public final /* synthetic */ C08B A01;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ComponentActivity.A08(this.A00, c08b, event);
            }

            public /* synthetic */ C08I(ComponentActivity this, C08B c08b2) {
                c08b = c08b2;
                this.A00 = this;
            }
        });
    }

    public void A2V() {
        View decorView = getWindow().getDecorView();
        C24750yX.A0C(decorView);
        decorView.setTag(R.id._name_removed__res_0x7f0b1872, this);
        View decorView2 = getWindow().getDecorView();
        C24750yX.A0C(decorView2);
        decorView2.setTag(R.id._name_removed__res_0x7f0b1875, this);
        View decorView3 = getWindow().getDecorView();
        C24750yX.A0C(decorView3);
        decorView3.setTag(R.id._name_removed__res_0x7f0b1874, this);
        View decorView4 = getWindow().getDecorView();
        C24750yX.A0C(decorView4);
        decorView4.setTag(R.id._name_removed__res_0x7f0b1873, this);
        View decorView5 = getWindow().getDecorView();
        C24750yX.A0C(decorView5);
        decorView5.setTag(R.id._name_removed__res_0x7f0b12f1, this);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        A2V();
        C0ML c0ml = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        C24750yX.A0C(decorView);
        c0ml.DKO(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        if (getApplication() == null) {
            throw AnonymousClass001.A0P("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        A03();
        ViewModelStore viewModelStore = this._viewModelStore;
        if (viewModelStore != null) {
            return viewModelStore;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the\n      {@link OnBackPressedDispatcher} via {@link #getOnBackPressedDispatcher()}.\n      The OnBackPressedDispatcher controls how back button events are dispatched\n      to one or more {@link OnBackPressedCallback} objects.")
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        B3B().A03();
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(950917542);
        this.savedStateRegistryController.A01(bundle);
        AnonymousClass072 anonymousClass072 = this.contextAwareHelper;
        anonymousClass072.A01 = this;
        Iterator it = anonymousClass072.A00.iterator();
        while (it.hasNext()) {
            ((C0KU) it.next()).By6();
        }
        super.onCreate(bundle);
        ReportFragment.Companion.injectIfNeededIn(this);
        int i = this.contentLayoutId;
        if (i != 0) {
            setContentView(i);
        }
        C0DX.A07(-1508650169, iA00);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            ((C0U1) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        super.onUserLeaveHint();
        Iterator it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (AbstractC12320Yq.A04()) {
                AbstractC12320Yq.A01("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            A0B().A00();
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        A2V();
        C0ML c0ml = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        C24750yX.A0C(decorView);
        c0ml.DKO(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in android.app.Activity")
    public void onMultiWindowModeChanged(boolean z) {
        if (!this.dispatchingOnMultiWindowModeChanged) {
            Iterator it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                ((C0U1) it.next()).accept(new A0J());
            }
        }
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in android.app.Activity")
    public void onPictureInPictureModeChanged(boolean z) {
        if (!this.dispatchingOnPictureInPictureModeChanged) {
            Iterator it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                ((C0U1) it.next()).accept(new C21072A1i(z));
            }
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        A2V();
        C0ML c0ml = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        C24750yX.A0C(decorView);
        c0ml.DKO(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartActivityForResult} object for the {@link ActivityResultContract}.")
    public void startActivityForResult(Intent intent, int i) {
        C24750yX.A0G(intent, 0);
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartIntentSenderForResult} object for the\n      {@link ActivityResultContract}.")
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        C24750yX.A0G(intentSender, 0);
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        A2V();
        C0ML c0ml = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        C24750yX.A0C(decorView);
        c0ml.DKO(decorView);
        super.setContentView(view);
    }
}
