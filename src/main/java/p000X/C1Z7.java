package p000X;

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
import com.facebook.base.activity.DelegatingFbFragmentFrameworkActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: X.1Z7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Z7 implements InterfaceC09390Km {
    public final /* synthetic */ DelegatingFbFragmentFrameworkActivity A00;

    public C1Z7(DelegatingFbFragmentFrameworkActivity delegatingFbFragmentFrameworkActivity) {
        this.A00 = delegatingFbFragmentFrameworkActivity;
    }

    @Override // p000X.C4IX
    public void A5G(C4GX c4gx) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A5G(c4gx);
    }

    @Override // p000X.InterfaceC09390Km
    public void AAR(Context context) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.attachBaseContext(context);
    }

    @Override // p000X.InterfaceC09390Km
    public void AGW() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.closeOptionsMenu();
    }

    @Override // p000X.InterfaceC09390Km
    public void AUb() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.finish();
    }

    @Override // p000X.InterfaceC09390Km
    public void AUi(Activity activity) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.finishFromChild(activity);
    }

    @Override // p000X.InterfaceC09390Km
    public Object Au7(Class cls) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.A2k(cls);
    }

    @Override // p000X.InterfaceC09390Km
    public View B3W(int i) {
        return this.A00.A2h().B3W(i);
    }

    @Override // p000X.InterfaceC09390Km
    public Intent BGw() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.getIntent();
    }

    @Override // p000X.InterfaceC09390Km
    public LayoutInflater BGx() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.getLayoutInflater();
    }

    @Override // p000X.InterfaceC09390Km
    public MenuInflater BGy() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.getMenuInflater();
    }

    @Override // p000X.InterfaceC09390Km
    public Resources BGz() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.getResources();
    }

    @Override // p000X.InterfaceC09390Km
    public Window BH0() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.getWindow();
    }

    @Override // p000X.InterfaceC09390Km
    public C0X0 BH4() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.BH4();
    }

    @Override // p000X.InterfaceC09390Km
    public Object BHY(String str) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.getSystemService(str);
    }

    @Override // p000X.InterfaceC09390Km
    public View BNp(int i) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.A2e(i);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean BQw(Throwable th) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.BQw(th);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean BS3() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.hasWindowFocus();
    }

    @Override // p000X.InterfaceC09390Km
    public boolean Bkh(boolean z) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.moveTaskToBack(z);
    }

    @Override // p000X.InterfaceC09390Km
    public void Bnq(Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A31(bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public void Bnu(Intent intent) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A30(intent);
    }

    @Override // p000X.InterfaceC09390Km
    public void Bnw() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A2o();
    }

    @Override // p000X.InterfaceC09390Km
    public void BpT(Resources.Theme theme, int i, boolean z) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onApplyThemeResource(theme, i, z);
    }

    @Override // p000X.InterfaceC09390Km
    public void Bqv() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A2p();
    }

    @Override // p000X.InterfaceC09390Km
    public void BrJ(Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A32(bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public void BrN(Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A33(bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public void Bre(Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A34(bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean ByB(MenuItem menuItem) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onContextItemSelected(menuItem);
    }

    @Override // p000X.InterfaceC09390Km
    public Dialog Bya(int i) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onCreateDialog(i);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean Byf(Menu menu) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onCreateOptionsMenu(menu);
    }

    @Override // p000X.InterfaceC09390Km
    public void CGL(boolean z) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onMultiWindowModeChanged(z);
    }

    @Override // p000X.InterfaceC09390Km
    public void CHF(Intent intent) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onNewIntent(intent);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean CIi(MenuItem menuItem) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onOptionsItemSelected(menuItem);
    }

    @Override // p000X.InterfaceC09390Km
    public void CK4(boolean z, Configuration configuration) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onPictureInPictureModeChanged(z, configuration);
    }

    @Override // p000X.InterfaceC09390Km
    public void CLM(Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onPostCreate(bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public void CLS() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onPostResume();
    }

    @Override // p000X.InterfaceC09390Km
    public void CLl(int i, Dialog dialog) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onPrepareDialog(i, dialog);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean CLu(Menu menu) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onPrepareOptionsMenu(menu);
    }

    @Override // p000X.InterfaceC09390Km
    public void CPn(int i, String[] strArr, int[] iArr) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // p000X.InterfaceC09390Km
    public void CQe() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A2Z();
    }

    @Override // p000X.InterfaceC09390Km
    public void CaH(CharSequence charSequence, int i) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onTitleChanged(charSequence, i);
    }

    @Override // p000X.InterfaceC09390Km
    public void Ccz() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onUserInteraction();
    }

    @Override // p000X.InterfaceC09390Km
    public void Cd2() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onUserLeaveHint();
    }

    @Override // p000X.InterfaceC09390Km
    public void Cle() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.recreate();
    }

    @Override // p000X.InterfaceC09390Km
    public void CmF(C4J4 c4j4) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.CmF(c4j4);
    }

    @Override // p000X.C4IX
    public void Co8(C4GX c4gx) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.Co8(c4gx);
    }

    @Override // p000X.InterfaceC09390Km
    public void Cxl(int i) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.setContentView(i);
    }

    @Override // p000X.InterfaceC09390Km
    public void Cxm(View view) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.setContentView(view);
    }

    @Override // p000X.InterfaceC09390Km
    public void D48(int i) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.setRequestedOrientation(i);
    }

    @Override // p000X.InterfaceC09390Km
    public void D53(Intent intent) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.setIntent(intent);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean D8P(C03R c03r) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.A3E(c03r);
    }

    @Override // p000X.InterfaceC09390Km
    public void DBq(Intent intent) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.startActivity(intent);
    }

    @Override // p000X.InterfaceC09390Km
    public void DBr(Intent intent, Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.startActivity(intent, bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public void DBs(Intent intent, int i, Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.startActivityForResult(intent, i, bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public void DE7() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.DE7();
    }

    @Override // p000X.InterfaceC09390Km
    public boolean DEK() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.A3C();
    }

    @Override // p000X.InterfaceC09390Km
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.dispatchKeyEvent(keyEvent);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.dispatchTouchEvent(motionEvent);
    }

    @Override // p000X.InterfaceC09390Km
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p000X.InterfaceC09390Km
    public void onActivityDestroy() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A2n();
    }

    @Override // p000X.InterfaceC09390Km
    public void onActivityResult(int i, int i2, Intent intent) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onActivityResult(i, i2, intent);
    }

    @Override // p000X.InterfaceC09390Km
    public void onAttachFragment(Fragment fragment) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.A2d(fragment);
    }

    @Override // p000X.InterfaceC09390Km
    public void onAttachedToWindow() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onAttachedToWindow();
    }

    @Override // p000X.InterfaceC09390Km
    public void onBackPressed() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onBackPressed();
    }

    @Override // p000X.InterfaceC09390Km
    public void onConfigurationChanged(Configuration configuration) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onConfigurationChanged(configuration);
    }

    @Override // p000X.InterfaceC09390Km
    public void onContentChanged() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onContentChanged();
    }

    @Override // p000X.InterfaceC09390Km
    public void onCreate(Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onCreate(bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // p000X.InterfaceC09390Km
    public View onCreatePanelView(int i) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onCreatePanelView(i);
    }

    @Override // p000X.InterfaceC09390Km
    public void onDestroy() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onDestroy();
    }

    @Override // p000X.InterfaceC09390Km
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onKeyDown(i, keyEvent);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // p000X.InterfaceC09390Km
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onKeyUp(i, keyEvent);
    }

    @Override // p000X.InterfaceC09390Km
    public void onLowMemory() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onLowMemory();
    }

    @Override // p000X.InterfaceC09390Km
    public void onPause() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onPause();
    }

    @Override // p000X.InterfaceC09390Km
    public void onResume() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onResume();
    }

    @Override // p000X.InterfaceC09390Km
    public void onSaveInstanceState(Bundle bundle) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onSaveInstanceState(bundle);
    }

    @Override // p000X.InterfaceC09390Km
    public boolean onSearchRequested() {
        return super/*com.facebook.base.activity.FbFragmentActivity*/.onSearchRequested();
    }

    @Override // p000X.InterfaceC09390Km
    public void onStart() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onStart();
    }

    @Override // p000X.InterfaceC09390Km
    public void onStop() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onStop();
    }

    @Override // p000X.InterfaceC09390Km
    public void onTrimMemory(int i) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onTrimMemory(i);
    }

    @Override // p000X.InterfaceC09390Km
    public void onWindowFocusChanged(boolean z) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onWindowFocusChanged(z);
    }

    @Override // p000X.InterfaceC09390Km
    public void startActivityForResult(Intent intent, int i) {
        super/*com.facebook.base.activity.FbFragmentActivity*/.startActivityForResult(intent, i);
    }
}
