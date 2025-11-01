package com.facebook.base.activity;

import android.app.Activity;
import android.app.Dialog;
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
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p000X.AbstractC08940Hq;
import p000X.AnonymousClass070;
import p000X.C03R;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C4J4;

/* loaded from: classes3.dex */
public abstract class DelegatingFbFragmentFrameworkActivity extends FbFragmentActivity {
    public AnonymousClass070 A00;

    public static AnonymousClass070 A1J(DelegatingFbFragmentFrameworkActivity delegatingFbFragmentFrameworkActivity, Object obj) {
        C24750yX.A0G(obj, 0);
        return delegatingFbFragmentFrameworkActivity.A00;
    }

    public static void A1M() {
        C24750yX.A0O("delegate");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2Z() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.CQe();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onAttachFragment(fragment);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public View A2e(int i) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.BNp(i);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public Object A2k(Class cls) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.Au7(cls);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onActivityDestroy();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2o() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Bnw();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2p() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Bqv();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2r() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.A0P();
        super.A2r();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        C24750yX.A0G(intent, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Bnu(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Bnq(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.BrJ(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A33(Bundle bundle) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.BrN(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Bre(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3C() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.DEK();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3E(C03R c03r) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.D8P(c03r);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.B80(obj);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, p000X.InterfaceC879547v
    public C0X0 BH4() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.BH4();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.C48B
    public boolean BQw(Throwable th) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, th);
        if (anonymousClass070A1J != null) {
            return anonymousClass070A1J.BQw(th);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.C1Ee
    public void CmF(C4J4 c4j4) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, c4j4);
        if (anonymousClass070A1J == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070A1J.CmF(c4j4);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 1);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.D3i(obj, obj2);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.dispatchKeyEvent(keyEvent);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.dispatchTouchEvent(motionEvent);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C24750yX.A0H(str, 0, printWriter);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.AUb();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finishFromChild(Activity activity) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, activity);
        if (anonymousClass070A1J == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070A1J.AUi(activity);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public Intent getIntent() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.A0R();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public LayoutInflater getLayoutInflater() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.A0T();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public MenuInflater getMenuInflater() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.A0N();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.A0S();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        C24750yX.A0G(str, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.BHY(str);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public Window getWindow() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.A0O();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean hasWindowFocus() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.BS3();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onActivityResult(i, i2, intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper
    public void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        C24750yX.A0G(theme, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.BpT(theme, i, z);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onAttachedToWindow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onBackPressed();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, configuration);
        if (anonymousClass070A1J == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070A1J.onConfigurationChanged(configuration);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onContentChanged();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onContextItemSelected(MenuItem menuItem) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, menuItem);
        if (anonymousClass070A1J != null) {
            return anonymousClass070A1J.ByB(menuItem);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        C24750yX.A0I(contextMenu, view);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public Dialog onCreateDialog(int i) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.Bya(i);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, menu);
        if (anonymousClass070A1J != null) {
            return anonymousClass070A1J.Byf(menu);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public View onCreatePanelView(int i) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.onCreatePanelView(i);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.onKeyDown(i, keyEvent);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.onKeyLongPress(i, keyEvent);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 1);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.onKeyUp(i, keyEvent);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onLowMemory();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.CGL(z);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, menuItem);
        if (anonymousClass070A1J != null) {
            return anonymousClass070A1J.CIi(menuItem);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-40861928);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onPause();
        C0DX.A07(-779747833, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        C24750yX.A0G(configuration, 1);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.CK4(z, configuration);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.CLM(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.CLS();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onPrepareDialog(int i, Dialog dialog) {
        C24750yX.A0G(dialog, 1);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.CLl(i, dialog);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, menu);
        if (anonymousClass070A1J != null) {
            return anonymousClass070A1J.CLu(menu);
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        C18P.A1I(strArr, iArr);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.CPn(i, strArr, iArr);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(279891343);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onResume();
        C0DX.A07(538970676, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onSaveInstanceState(bundle);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 != null) {
            return anonymousClass070.onSearchRequested();
        }
        A1M();
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-531876491);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onStart();
        C0DX.A07(-1137686555, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-565756428);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onStop();
        C0DX.A07(-680968360, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        C24750yX.A0G(charSequence, 0);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.CaH(charSequence, i);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onTrimMemory(i);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onUserInteraction() {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Ccz();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Cd2();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.onWindowFocusChanged(z);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Cxl(i);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void setIntent(Intent intent) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, intent);
        if (anonymousClass070A1J == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070A1J.A0V(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void setRequestedOrientation(int i) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.D48(i);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, intent);
        if (anonymousClass070A1J == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070A1J.DBq(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, intent);
        if (anonymousClass070A1J == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070A1J.startActivityForResult(intent, i);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        AnonymousClass070 anonymousClass070 = this.A00;
        if (anonymousClass070 == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070.Cxm(view);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        AnonymousClass070 anonymousClass070A1J = A1J(this, intent);
        if (anonymousClass070A1J == null) {
            A1M();
            throw C0RU.createAndThrow();
        }
        anonymousClass070A1J.DBr(intent, bundle);
    }
}
