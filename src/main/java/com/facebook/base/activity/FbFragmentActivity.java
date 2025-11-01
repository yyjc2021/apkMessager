package com.facebook.base.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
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
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC08940Hq;
import p000X.AbstractC42013Jtn;
import p000X.AnonymousClass070;
import p000X.C03R;
import p000X.C07Y;
import p000X.C0DX;
import p000X.C0OO;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C19p;
import p000X.C1Ee;
import p000X.C24750yX;
import p000X.C273518x;
import p000X.C48B;
import p000X.C4GX;
import p000X.C4IX;
import p000X.C4J4;
import p000X.InterfaceC058803j;
import p000X.InterfaceC09390Km;
import p000X.InterfaceC872444a;
import p000X.InterfaceC879547v;
import p000X.InterfaceC882149b;
import p000X.InterfaceC89384Ew;

/* loaded from: classes.dex */
public class FbFragmentActivity extends FragmentActivity implements InterfaceC879547v, InterfaceC882149b, C4IX, InterfaceC058803j, InterfaceC872444a, C48B, C1Ee, InterfaceC89384Ew {
    public AbstractC42013Jtn appCompatDelegateInternal;
    public AnonymousClass070 cachedDelegate;
    public Boolean disableA15SystemNavPaddingOverride;
    public Boolean disableA15SystemStatusPaddingOverride;
    public final AtomicInteger fullscreenOverlayStackCounter = new AtomicInteger(0);
    public boolean isDarkMode;
    public C03R lastWindowSizeClass;
    public boolean launchedWithSavedInstanceState;
    public Bundle savedInstanceState;
    public WeakReference startActivityListener;
    public boolean suppressLifecycleSuperCalls;

    @Override // androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        A2h().onAttachFragment(fragment);
    }

    public final void A2y() {
        this.appCompatDelegateInternal = null;
    }

    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        A2h().Bnu(intent);
    }

    @Override // p000X.C4IX
    public void A5G(C4GX c4gx) {
        C24750yX.A0G(c4gx, 0);
        A2h().A5G(c4gx);
    }

    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return A2h().B80(obj);
    }

    public boolean BQw(Throwable th) {
        C24750yX.A0G(th, 0);
        return A2h().BQw(th);
    }

    public void CmF(C4J4 c4j4) {
        C24750yX.A0G(c4j4, 0);
        A2h().CmF(c4j4);
    }

    @Override // p000X.C4IX
    public void Co8(C4GX c4gx) {
        C24750yX.A0G(c4gx, 0);
        A2h().Co8(c4gx);
    }

    public void D3i(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 1);
        A2h().D3i(obj, obj2);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        C24750yX.A0G(context, 0);
        super.attachBaseContext(context);
        A2h().AAR(context);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return A2h().dispatchGenericMotionEvent(motionEvent);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        return A2h().dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return A2h().dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C24750yX.A0H(str, 0, printWriter);
        A2h().dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity
    public void finishFromChild(Activity activity) {
        C24750yX.A0G(activity, 0);
        A2h().AUi(activity);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        C24750yX.A0G(str, 0);
        return A2h().BHY(str);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        C24750yX.A0G(theme, 0);
        A2h().BpT(theme, i, z);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        A2h().onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        C24750yX.A0G(menuItem, 0);
        return A2h().ByB(menuItem);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        C24750yX.A0G(menu, 0);
        return A2h().Byf(menu);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        return A2h().onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        return A2h().onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        return A2h().onKeyUp(i, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        C24750yX.A0G(intent, 0);
        A2h().CHF(intent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        C24750yX.A0G(menuItem, 0);
        return A2h().CIi(menuItem);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        C24750yX.A0G(configuration, 1);
        A2h().CK4(z, configuration);
    }

    @Override // android.app.Activity
    public void onPrepareDialog(int i, Dialog dialog) {
        C24750yX.A0G(dialog, 1);
        A2h().CLl(i, dialog);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        C24750yX.A0G(menu, 0);
        return A2h().CLu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        C24750yX.A0G(strArr, 1);
        C24750yX.A0G(iArr, 2);
        A2h().CPn(i, strArr, iArr);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        A2h().onSaveInstanceState(bundle);
        this.savedInstanceState = bundle;
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        C24750yX.A0G(charSequence, 0);
        A2h().CaH(charSequence, i);
    }

    @Override // android.app.Activity
    public void setIntent(Intent intent) {
        C24750yX.A0G(intent, 0);
        A2h().A0V(intent);
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        super.setTitle(charSequence);
        AbstractC42013Jtn abstractC42013Jtn = this.appCompatDelegateInternal;
        if (abstractC42013Jtn != null) {
            abstractC42013Jtn.A0S(charSequence);
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        C24750yX.A0G(intent, 0);
        A2h().DBr(intent, bundle);
        this.startActivityListener.get();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        C24750yX.A0G(intent, 0);
        A2h().DBs(intent, i, bundle);
    }

    public final AbstractC42013Jtn A2f() {
        return this.appCompatDelegateInternal;
    }

    public final AnonymousClass070 A2h() {
        AnonymousClass070 anonymousClass070 = this.cachedDelegate;
        if (anonymousClass070 != null) {
            return anonymousClass070;
        }
        C07Y c07y = new C07Y(this);
        this.cachedDelegate = c07y;
        c07y.A0Q(this, new InterfaceC09390Km() { // from class: X.07Z
            public C07Z() {
            }

            @Override // p000X.InterfaceC09390Km
            public void AGW() {
                super/*android.app.Activity*/.closeOptionsMenu();
            }

            @Override // p000X.InterfaceC09390Km
            public void AUb() {
                super/*android.app.Activity*/.finish();
            }

            @Override // p000X.InterfaceC09390Km
            public void AUi(Activity activity) {
                super/*android.app.Activity*/.finishFromChild(activity);
            }

            @Override // p000X.InterfaceC09390Km
            public Object Au7(Class cls) {
                throw AnonymousClass001.A0P("getInterface() is not supported in FbFragmentActivity");
            }

            @Override // p000X.InterfaceC09390Km
            public View B3W(int i) {
                throw AnonymousClass001.A0P("getOptionalView() is not supported in FbFragmentActivity");
            }

            @Override // p000X.InterfaceC09390Km
            public Intent BGw() {
                Intent intent = super/*android.app.Activity*/.getIntent();
                C24750yX.A0C(intent);
                return intent;
            }

            @Override // p000X.InterfaceC09390Km
            public LayoutInflater BGx() {
                LayoutInflater layoutInflater = super/*android.app.Activity*/.getLayoutInflater();
                C24750yX.A0C(layoutInflater);
                return layoutInflater;
            }

            @Override // p000X.InterfaceC09390Km
            public MenuInflater BGy() {
                MenuInflater menuInflater = super/*android.app.Activity*/.getMenuInflater();
                C24750yX.A0C(menuInflater);
                return menuInflater;
            }

            @Override // p000X.InterfaceC09390Km
            public Resources BGz() {
                Resources resources = super/*android.view.ContextThemeWrapper*/.getResources();
                C24750yX.A0C(resources);
                return resources;
            }

            @Override // p000X.InterfaceC09390Km
            public Window BH0() {
                return super/*android.app.Activity*/.getWindow();
            }

            @Override // p000X.InterfaceC09390Km
            public C0X0 BH4() {
                C0X0 c0x0BH4 = super/*androidx.fragment.app.FragmentActivity*/.BH4();
                C24750yX.A0C(c0x0BH4);
                return c0x0BH4;
            }

            @Override // p000X.InterfaceC09390Km
            public Object BHY(String str) {
                return super/*android.app.Activity*/.getSystemService(str);
            }

            @Override // p000X.InterfaceC09390Km
            public View BNp(int i) {
                throw AnonymousClass001.A0P("getView() is not supported in FbFragmentActivity");
            }

            @Override // p000X.InterfaceC09390Km
            public boolean BS3() {
                return super/*android.app.Activity*/.hasWindowFocus();
            }

            @Override // p000X.InterfaceC09390Km
            public boolean Bkh(boolean z) {
                return super/*android.app.Activity*/.moveTaskToBack(z);
            }

            @Override // p000X.InterfaceC09390Km
            public void Bnw() {
            }

            @Override // p000X.InterfaceC09390Km
            public void BpT(Resources.Theme theme, int i, boolean z) {
                FbFragmentActivity fbFragmentActivity = this.A00;
                if (fbFragmentActivity.suppressLifecycleSuperCalls) {
                    return;
                }
                super/*android.app.Activity*/.onApplyThemeResource(theme, i, z);
            }

            @Override // p000X.InterfaceC09390Km
            public void Bqv() {
            }

            @Override // p000X.InterfaceC09390Km
            public boolean ByB(MenuItem menuItem) {
                return super/*android.app.Activity*/.onContextItemSelected(menuItem);
            }

            @Override // p000X.InterfaceC09390Km
            public Dialog Bya(int i) {
                Dialog dialogOnCreateDialog = super/*android.app.Activity*/.onCreateDialog(i);
                C24750yX.A0C(dialogOnCreateDialog);
                return dialogOnCreateDialog;
            }

            @Override // p000X.InterfaceC09390Km
            public boolean Byf(Menu menu) {
                return super/*android.app.Activity*/.onCreateOptionsMenu(menu);
            }

            @Override // p000X.InterfaceC09390Km
            public void CGL(boolean z) {
                super/*androidx.activity.ComponentActivity*/.onMultiWindowModeChanged(z);
            }

            @Override // p000X.InterfaceC09390Km
            public void CHF(Intent intent) {
                super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
            }

            @Override // p000X.InterfaceC09390Km
            public boolean CIi(MenuItem menuItem) {
                return super/*android.app.Activity*/.onOptionsItemSelected(menuItem);
            }

            @Override // p000X.InterfaceC09390Km
            public void CK4(boolean z, Configuration configuration) {
                super/*androidx.activity.ComponentActivity*/.onPictureInPictureModeChanged(z, configuration);
            }

            @Override // p000X.InterfaceC09390Km
            public void CLM(Bundle bundle) {
                super/*android.app.Activity*/.onPostCreate(bundle);
            }

            @Override // p000X.InterfaceC09390Km
            public void CLS() {
                super/*androidx.fragment.app.FragmentActivity*/.onPostResume();
            }

            @Override // p000X.InterfaceC09390Km
            public void CLl(int i, Dialog dialog) {
                super/*android.app.Activity*/.onPrepareDialog(i, dialog);
            }

            @Override // p000X.InterfaceC09390Km
            public boolean CLu(Menu menu) {
                return super/*android.app.Activity*/.onPrepareOptionsMenu(menu);
            }

            @Override // p000X.InterfaceC09390Km
            public void CPn(int i, String[] strArr, int[] iArr) {
                super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
            }

            @Override // p000X.InterfaceC09390Km
            public void CQe() {
                super/*androidx.fragment.app.FragmentActivity*/.A2Z();
            }

            @Override // p000X.InterfaceC09390Km
            public void CaH(CharSequence charSequence, int i) {
                super/*android.app.Activity*/.onTitleChanged(charSequence, i);
            }

            @Override // p000X.InterfaceC09390Km
            public void Ccz() {
                super/*android.app.Activity*/.onUserInteraction();
            }

            @Override // p000X.InterfaceC09390Km
            public void Cd2() {
                super/*androidx.activity.ComponentActivity*/.onUserLeaveHint();
            }

            @Override // p000X.InterfaceC09390Km
            public void Cle() {
                super/*android.app.Activity*/.recreate();
            }

            @Override // p000X.InterfaceC09390Km
            public void Cxl(int i) {
                super/*androidx.activity.ComponentActivity*/.setContentView(i);
            }

            @Override // p000X.InterfaceC09390Km
            public void Cxm(View view) {
                super/*androidx.activity.ComponentActivity*/.setContentView(view);
            }

            @Override // p000X.InterfaceC09390Km
            public void D48(int i) {
                super/*android.app.Activity*/.setRequestedOrientation(i);
            }

            @Override // p000X.InterfaceC09390Km
            public void D53(Intent intent) {
                super/*android.app.Activity*/.setIntent(intent);
            }

            @Override // p000X.InterfaceC09390Km
            public void DBq(Intent intent) {
                super/*android.app.Activity*/.startActivity(intent);
            }

            @Override // p000X.InterfaceC09390Km
            public void DBr(Intent intent, Bundle bundle) {
                super/*android.app.Activity*/.startActivity(intent, bundle);
            }

            @Override // p000X.InterfaceC09390Km
            public void DBs(Intent intent, int i, Bundle bundle) {
                super/*androidx.activity.ComponentActivity*/.startActivityForResult(intent, i, bundle);
            }

            @Override // p000X.InterfaceC09390Km
            public void DE7() {
                this.A00.invalidateOptionsMenu();
            }

            @Override // p000X.InterfaceC09390Km
            public boolean DEK() {
                return true;
            }

            @Override // p000X.InterfaceC09390Km
            public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                return super/*android.app.Activity*/.dispatchGenericMotionEvent(motionEvent);
            }

            @Override // p000X.InterfaceC09390Km
            public boolean dispatchKeyEvent(KeyEvent keyEvent) {
                return super/*androidx.core.app.ComponentActivity*/.dispatchKeyEvent(keyEvent);
            }

            @Override // p000X.InterfaceC09390Km
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
            }

            @Override // p000X.InterfaceC09390Km
            public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
                super/*androidx.fragment.app.FragmentActivity*/.dump(str, fileDescriptor, printWriter, strArr);
            }

            @Override // p000X.InterfaceC09390Km
            public void onActivityDestroy() {
            }

            @Override // p000X.InterfaceC09390Km
            public void onActivityResult(int i, int i2, Intent intent) {
                super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
            }

            @Override // p000X.InterfaceC09390Km
            public void onAttachedToWindow() {
                super/*android.app.Activity*/.onAttachedToWindow();
            }

            @Override // p000X.InterfaceC09390Km
            public void onBackPressed() {
                super/*androidx.activity.ComponentActivity*/.onBackPressed();
            }

            @Override // p000X.InterfaceC09390Km
            public void onConfigurationChanged(Configuration configuration) {
                super/*androidx.activity.ComponentActivity*/.onConfigurationChanged(configuration);
            }

            @Override // p000X.InterfaceC09390Km
            public void onContentChanged() {
                super/*android.app.Activity*/.onContentChanged();
            }

            @Override // p000X.InterfaceC09390Km
            public void onCreate(Bundle bundle) {
                super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
            }

            @Override // p000X.InterfaceC09390Km
            public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
                super/*android.app.Activity*/.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            }

            @Override // p000X.InterfaceC09390Km
            public View onCreatePanelView(int i) {
                return super/*android.app.Activity*/.onCreatePanelView(i);
            }

            @Override // p000X.InterfaceC09390Km
            public void onDestroy() {
                super/*androidx.fragment.app.FragmentActivity*/.onDestroy();
            }

            @Override // p000X.InterfaceC09390Km
            public boolean onKeyDown(int i, KeyEvent keyEvent) {
                return super/*android.app.Activity*/.onKeyDown(i, keyEvent);
            }

            @Override // p000X.InterfaceC09390Km
            public boolean onKeyUp(int i, KeyEvent keyEvent) {
                return super/*android.app.Activity*/.onKeyUp(i, keyEvent);
            }

            @Override // p000X.InterfaceC09390Km
            public void onLowMemory() {
                super/*android.app.Activity*/.onLowMemory();
            }

            @Override // p000X.InterfaceC09390Km
            public void onPause() {
                super/*androidx.fragment.app.FragmentActivity*/.onPause();
            }

            @Override // p000X.InterfaceC09390Km
            public void onResume() {
                super/*androidx.fragment.app.FragmentActivity*/.onResume();
            }

            @Override // p000X.InterfaceC09390Km
            public void onSaveInstanceState(Bundle bundle) {
                super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
            }

            @Override // p000X.InterfaceC09390Km
            public boolean onSearchRequested() {
                return super/*android.app.Activity*/.onSearchRequested();
            }

            @Override // p000X.InterfaceC09390Km
            public void onStart() {
                super/*androidx.fragment.app.FragmentActivity*/.onStart();
            }

            @Override // p000X.InterfaceC09390Km
            public void onStop() {
                super/*androidx.fragment.app.FragmentActivity*/.onStop();
            }

            @Override // p000X.InterfaceC09390Km
            public void onTrimMemory(int i) {
                super/*androidx.activity.ComponentActivity*/.onTrimMemory(i);
            }

            @Override // p000X.InterfaceC09390Km
            public void onWindowFocusChanged(boolean z) {
                super/*android.app.Activity*/.onWindowFocusChanged(z);
            }

            @Override // p000X.InterfaceC09390Km
            public void startActivityForResult(Intent intent, int i) {
                super/*androidx.activity.ComponentActivity*/.startActivityForResult(intent, i);
            }

            @Override // p000X.C4IX
            public void A5G(C4GX c4gx) {
            }

            @Override // p000X.InterfaceC09390Km
            public void AAR(Context context) {
            }

            @Override // p000X.InterfaceC09390Km
            public boolean BQw(Throwable th) {
                return false;
            }

            @Override // p000X.InterfaceC09390Km
            public void Bnq(Bundle bundle) {
            }

            @Override // p000X.InterfaceC09390Km
            public void Bnu(Intent intent) {
            }

            @Override // p000X.InterfaceC09390Km
            public void BrJ(Bundle bundle) {
            }

            @Override // p000X.InterfaceC09390Km
            public void BrN(Bundle bundle) {
            }

            @Override // p000X.InterfaceC09390Km
            public void Bre(Bundle bundle) {
            }

            @Override // p000X.InterfaceC09390Km
            public void CmF(C4J4 c4j4) {
            }

            @Override // p000X.C4IX
            public void Co8(C4GX c4gx) {
            }

            @Override // p000X.InterfaceC09390Km
            public boolean D8P(C03R c03r) {
                return true;
            }

            @Override // p000X.InterfaceC09390Km
            public void onAttachFragment(Fragment fragment) {
            }

            @Override // p000X.InterfaceC09390Km
            public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
                return false;
            }
        });
        return c07y;
    }

    public Integer A2j() {
        return C0RG.A00;
    }

    public final AtomicInteger A2l() {
        return this.fullscreenOverlayStackCounter;
    }

    public final C03R A2m() {
        return this.lastWindowSizeClass;
    }

    public void A2q() {
    }

    @NeverInline
    public final void A2t() {
        if (this.suppressLifecycleSuperCalls) {
            return;
        }
        super.onDestroy();
    }

    public final void A2u() {
        if (this.suppressLifecycleSuperCalls) {
            return;
        }
        super.onPause();
    }

    public final void A2v() {
        if (this.suppressLifecycleSuperCalls) {
            return;
        }
        super.onResume();
    }

    public final void A2w() {
        if (this.suppressLifecycleSuperCalls) {
            return;
        }
        super.onStart();
    }

    @NeverInline
    public final void A2x() {
        if (this.suppressLifecycleSuperCalls) {
            return;
        }
        super.onStop();
    }

    public final void A35(Bundle bundle) {
        if (this.suppressLifecycleSuperCalls) {
            return;
        }
        C07Y c07y = (C07Y) A2h();
        if (c07y == null) {
            C0OO.A00(c07y);
            throw C0RU.createAndThrow();
        }
        c07y.A0e();
        super.onCreate(bundle);
    }

    public final void A36(Bundle bundle) {
        if (this.suppressLifecycleSuperCalls) {
            return;
        }
        super.onPostCreate(bundle);
    }

    public boolean A3B() {
        return false;
    }

    public final boolean A3D() {
        return this.isDarkMode;
    }

    @Override // p000X.InterfaceC882149b
    public /* synthetic */ boolean AOM() {
        return false;
    }

    @Override // p000X.InterfaceC882149b
    public /* synthetic */ boolean AON() {
        return false;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        AbstractC42013Jtn abstractC42013Jtn = this.appCompatDelegateInternal;
        if (abstractC42013Jtn != null) {
            abstractC42013Jtn.A0J();
        } else {
            super.invalidateOptionsMenu();
        }
    }

    public FbFragmentActivity() {
        super.setIntent(new Intent());
        this.startActivityListener = new WeakReference(null);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void A2Z() {
        A2h().CQe();
    }

    public View A2e(int i) {
        return A2h().BNp(i);
    }

    public final FbUserSession A2g() {
        return ((C19p) C273518x.A01(66011)).A03(this);
    }

    public final C07Y A2i() {
        return (C07Y) A2h();
    }

    public Object A2k(Class cls) {
        return cls.isInstance(this) ? this : A2h().Au7(cls);
    }

    public void A2n() {
        A2h().onActivityDestroy();
    }

    public void A2o() {
        A2h().Bnw();
    }

    public void A2p() {
        A2h().Bqv();
    }

    public void A2r() {
        A2h().A0P();
    }

    public void A2s() {
        C07Y c07y = (C07Y) A2h();
        if (c07y != null) {
            c07y.A0f();
        } else {
            C0OO.A00(c07y);
            throw C0RU.createAndThrow();
        }
    }

    public void A31(Bundle bundle) {
        A2h().Bnq(bundle);
    }

    public void A32(Bundle bundle) {
        A2h().BrJ(bundle);
    }

    public void A33(Bundle bundle) {
        A2h().BrN(bundle);
    }

    public void A34(Bundle bundle) {
        A2h().Bre(bundle);
    }

    public boolean A39() {
        C07Y c07y = (C07Y) A2h();
        if (c07y != null) {
            return c07y.A0k();
        }
        C0OO.A00(c07y);
        throw C0RU.createAndThrow();
    }

    public boolean A3A() {
        C07Y c07y = (C07Y) A2h();
        if (c07y != null) {
            return c07y.A0l();
        }
        C0OO.A00(c07y);
        throw C0RU.createAndThrow();
    }

    public boolean A3C() {
        return A2h().DEK();
    }

    public boolean A3E(C03R c03r) {
        return A2h().D8P(c03r);
    }

    @Override // androidx.fragment.app.FragmentActivity, p000X.InterfaceC879547v
    public C0X0 BH4() {
        return A2h().BH4();
    }

    @Override // p000X.InterfaceC872444a
    public Object CkN(Class cls) {
        return A2k(cls);
    }

    @Override // p000X.InterfaceC879547v
    public void DE7() {
        A2h().DE7();
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        A2h().AGW();
    }

    @Override // android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        A2h().AUb();
    }

    @Override // android.app.Activity
    public Intent getIntent() {
        return A2h().A0R();
    }

    @Override // android.app.Activity
    public LayoutInflater getLayoutInflater() {
        return A2h().A0T();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        return A2h().A0N();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return A2h().A0S();
    }

    @Override // android.app.Activity
    public Window getWindow() {
        return A2h().A0O();
    }

    @Override // android.app.Activity
    public boolean hasWindowFocus() {
        return A2h().BS3();
    }

    @Override // android.app.Activity
    public boolean moveTaskToBack(boolean z) {
        return A2h().Bkh(z);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        A2h().onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        A2h().onAttachedToWindow();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        A2h().onBackPressed();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        A2h().onContentChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0010  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        boolean z;
        int iA00 = C0DX.A00(-185146432);
        if (bundle != null) {
            z = bundle.isEmpty() ? false : true;
        }
        this.launchedWithSavedInstanceState = z;
        A2h().onCreate(bundle);
        C0DX.A07(165356469, iA00);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        C24750yX.A0I(contextMenu, view);
        A2h().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.app.Activity
    public Dialog onCreateDialog(int i) {
        return A2h().Bya(i);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public View onCreatePanelView(int i) {
        return A2h().onCreatePanelView(i);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(1836282813);
        A2h().onDestroy();
        C0DX.A07(1874763330, iA00);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        A2h().onLowMemory();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        A2h().CGL(z);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(980943167);
        A2h().onPause();
        C0DX.A07(-1867768974, iA00);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        A2h().CLM(bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        A2h().CLS();
    }

    @Override // android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(-1286269085);
        AbstractC08940Hq.A02(this);
        super.onRestart();
        C0DX.A07(425816785, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-579160485);
        A2h().onResume();
        C0DX.A07(-465304790, iA00);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        return A2h().onSearchRequested();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(993614065);
        A2h().onStart();
        C0DX.A07(-1000182798, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-1768347970);
        A2h().onStop();
        C0DX.A07(-240090656, iA00);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        A2h().onTrimMemory(i);
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        A2h().Ccz();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        A2h().Cd2();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        A2h().onWindowFocusChanged(z);
    }

    @Override // android.app.Activity
    public void recreate() {
        A2h().Cle();
        super.recreate();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        A2h().Cxl(i);
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        C07Y c07y = (C07Y) A2h();
        if (c07y != null) {
            c07y.A0h(i);
        } else {
            C0OO.A00(c07y);
            throw C0RU.createAndThrow();
        }
    }

    public void A2z(Context context) {
    }

    public final void A37(C03R c03r) {
        this.lastWindowSizeClass = c03r;
    }

    public final void A38(boolean z) {
        this.isDarkMode = z;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        A2h().Cxm(view);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        C24750yX.A0G(intent, 0);
        A2h().DBq(intent);
        this.startActivityListener.get();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        C24750yX.A0G(intent, 0);
        A2h().DBs(intent, i, null);
    }
}
