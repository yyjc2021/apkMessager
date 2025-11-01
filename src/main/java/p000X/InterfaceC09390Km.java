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
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: X.0Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC09390Km extends C4IX {
    void AAR(Context context);

    void AGW();

    void AUb();

    void AUi(Activity activity);

    Object Au7(Class cls);

    View B3W(int i);

    Intent BGw();

    LayoutInflater BGx();

    MenuInflater BGy();

    Resources BGz();

    Window BH0();

    C0X0 BH4();

    Object BHY(String str);

    View BNp(int i);

    boolean BQw(Throwable th);

    boolean BS3();

    boolean Bkh(boolean z);

    void Bnq(Bundle bundle);

    void Bnu(Intent intent);

    void Bnw();

    void BpT(Resources.Theme theme, int i, boolean z);

    void Bqv();

    void BrJ(Bundle bundle);

    void BrN(Bundle bundle);

    void Bre(Bundle bundle);

    boolean ByB(MenuItem menuItem);

    Dialog Bya(int i);

    boolean Byf(Menu menu);

    void CGL(boolean z);

    void CHF(Intent intent);

    boolean CIi(MenuItem menuItem);

    void CK4(boolean z, Configuration configuration);

    void CLM(Bundle bundle);

    void CLS();

    void CLl(int i, Dialog dialog);

    boolean CLu(Menu menu);

    void CPn(int i, String[] strArr, int[] iArr);

    void CQe();

    void CaH(CharSequence charSequence, int i);

    void Ccz();

    void Cd2();

    void Cle();

    void CmF(C4J4 c4j4);

    void Cxl(int i);

    void Cxm(View view);

    void D48(int i);

    void D53(Intent intent);

    boolean D8P(C03R c03r);

    void DBq(Intent intent);

    void DBr(Intent intent, Bundle bundle);

    void DBs(Intent intent, int i, Bundle bundle);

    void DE7();

    boolean DEK();

    boolean dispatchGenericMotionEvent(MotionEvent motionEvent);

    boolean dispatchKeyEvent(KeyEvent keyEvent);

    boolean dispatchTouchEvent(MotionEvent motionEvent);

    void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    void onActivityDestroy();

    void onActivityResult(int i, int i2, Intent intent);

    void onAttachFragment(Fragment fragment);

    void onAttachedToWindow();

    void onBackPressed();

    void onConfigurationChanged(Configuration configuration);

    void onContentChanged();

    void onCreate(Bundle bundle);

    void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo);

    View onCreatePanelView(int i);

    void onDestroy();

    boolean onKeyDown(int i, KeyEvent keyEvent);

    boolean onKeyLongPress(int i, KeyEvent keyEvent);

    boolean onKeyUp(int i, KeyEvent keyEvent);

    void onLowMemory();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    boolean onSearchRequested();

    void onStart();

    void onStop();

    void onTrimMemory(int i);

    void onWindowFocusChanged(boolean z);

    void startActivityForResult(Intent intent, int i);
}
