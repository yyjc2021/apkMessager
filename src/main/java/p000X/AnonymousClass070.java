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
import com.facebook.base.activity.FbFragmentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.070 */
/* loaded from: classes.dex */
public class AnonymousClass070 implements InterfaceC879547v, C0LR, InterfaceC058803j {
    public FbFragmentActivity A00;
    public InterfaceC09390Km A01;
    public final AnonymousClass071 A02 = new AnonymousClass071();

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A02.A00(obj);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 1);
        this.A02.A01(obj, obj2);
    }

    public static void A00() {
        C24750yX.A0O("callActivitySuper");
        throw C0RU.createAndThrow();
    }

    public MenuInflater A0N() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BGy();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public Window A0O() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BH0();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public final void A0P() {
        AnonymousClass071 anonymousClass071 = this.A02;
        synchronized (anonymousClass071) {
            IdentityHashMap identityHashMap = anonymousClass071.A00;
            if (identityHashMap != null) {
                Set setEntrySet = identityHashMap.entrySet();
                C24750yX.A0C(setEntrySet);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj : setEntrySet) {
                    C24750yX.A0C(obj);
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    if (!(entry.getValue() instanceof InterfaceC17940lK)) {
                        C24750yX.A0F(key);
                        linkedHashSet.add(key);
                    }
                }
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    identityHashMap.remove(it.next());
                }
            }
        }
    }

    public Intent A0R() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BGw();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public Resources A0S() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BGz();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public LayoutInflater A0T() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BGx();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public FbFragmentActivity A0U() {
        FbFragmentActivity fbFragmentActivity = this.A00;
        if (fbFragmentActivity != null) {
            return fbFragmentActivity;
        }
        C24750yX.A0O("activity");
        throw C0RU.createAndThrow();
    }

    public void A0V(Intent intent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.D53(intent);
    }

    public void A5G(C4GX c4gx) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.A5G(c4gx);
    }

    public void AAR(Context context) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.AAR(context);
    }

    public void AGW() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.AGW();
    }

    public void AUb() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.AUb();
    }

    public void AUi(Activity activity) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.AUi(activity);
    }

    public View B3W(int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.B3W(i);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC879547v
    public C0X0 BH4() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BH4();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public Object BHY(String str) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BHY(str);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public View BNp(int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BNp(i);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean BQw(Throwable th) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BQw(th);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean BS3() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.BS3();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean Bkh(boolean z) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.Bkh(z);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void Bnq(Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Bnq(bundle);
    }

    public void Bnu(Intent intent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Bnu(intent);
    }

    public void Bnw() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Bnw();
    }

    public void BpT(Resources.Theme theme, int i, boolean z) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.BpT(theme, i, z);
    }

    public void Bqv() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Bqv();
    }

    public void BrJ(Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.BrJ(bundle);
    }

    public void BrN(Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.BrN(bundle);
    }

    public void Bre(Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Bre(bundle);
    }

    public boolean ByB(MenuItem menuItem) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.ByB(menuItem);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public Dialog Bya(int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.Bya(i);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean Byf(Menu menu) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.Byf(menu);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void CGL(boolean z) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CGL(z);
    }

    public void CHF(Intent intent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CHF(intent);
    }

    public boolean CIi(MenuItem menuItem) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.CIi(menuItem);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void CK4(boolean z, Configuration configuration) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CK4(z, configuration);
    }

    public void CLM(Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CLM(bundle);
    }

    public void CLS() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CLS();
    }

    public void CLl(int i, Dialog dialog) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CLl(i, dialog);
    }

    public boolean CLu(Menu menu) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.CLu(menu);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void CPn(int i, String[] strArr, int[] iArr) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CPn(i, strArr, iArr);
    }

    public void CQe() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CQe();
    }

    public void CaH(CharSequence charSequence, int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CaH(charSequence, i);
    }

    public void Ccz() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Ccz();
    }

    public void Cd2() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Cd2();
    }

    public void Cle() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Cle();
    }

    public void CmF(C4J4 c4j4) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.CmF(c4j4);
    }

    public void Co8(C4GX c4gx) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Co8(c4gx);
    }

    public void Cxl(int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Cxl(i);
    }

    public void Cxm(View view) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.Cxm(view);
    }

    public void D48(int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.D48(i);
    }

    public boolean D8P(C03R c03r) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.D8P(c03r);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void DBq(Intent intent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.DBq(intent);
    }

    public void DBr(Intent intent, Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.DBr(intent, bundle);
    }

    public void DBs(Intent intent, int i, Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.DBs(intent, i, bundle);
    }

    @Override // p000X.InterfaceC879547v
    public void DE7() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.DE7();
    }

    public boolean DEK() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.DEK();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.dispatchGenericMotionEvent(motionEvent);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.dispatchKeyEvent(keyEvent);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.dispatchTouchEvent(motionEvent);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.dump(str, fileDescriptor, printWriter, strArr);
    }

    public void onActivityDestroy() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onActivityDestroy();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onActivityResult(i, i2, intent);
    }

    public void onAttachFragment(Fragment fragment) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onAttachFragment(fragment);
    }

    public void onAttachedToWindow() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onAttachedToWindow();
    }

    public void onBackPressed() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onConfigurationChanged(configuration);
    }

    public void onContentChanged() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onContentChanged();
    }

    public void onCreate(Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onCreate(bundle);
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreatePanelView(int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.onCreatePanelView(i);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void onDestroy() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onDestroy();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.onKeyDown(i, keyEvent);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.onKeyLongPress(i, keyEvent);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.onKeyUp(i, keyEvent);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void onLowMemory() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onLowMemory();
    }

    public void onPause() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onPause();
    }

    public void onResume() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onSaveInstanceState(bundle);
    }

    public boolean onSearchRequested() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.onSearchRequested();
        }
        A00();
        throw C0RU.createAndThrow();
    }

    public void onStart() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onStart();
    }

    public void onStop() {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onStop();
    }

    public void onTrimMemory(int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onTrimMemory(i);
    }

    public void onWindowFocusChanged(boolean z) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.onWindowFocusChanged(z);
    }

    public void startActivityForResult(Intent intent, int i) {
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km == null) {
            A00();
            throw C0RU.createAndThrow();
        }
        interfaceC09390Km.startActivityForResult(intent, i);
    }

    public void A0Q(FbFragmentActivity fbFragmentActivity, InterfaceC09390Km interfaceC09390Km) {
        A0W(fbFragmentActivity);
        this.A01 = interfaceC09390Km;
    }

    public Object Au7(Class cls) {
        if (cls.isInstance(this)) {
            return this;
        }
        InterfaceC09390Km interfaceC09390Km = this.A01;
        if (interfaceC09390Km != null) {
            return interfaceC09390Km.Au7(cls);
        }
        A00();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C0LR
    public Context getContext() {
        return A0U();
    }

    public void A0W(FbFragmentActivity fbFragmentActivity) {
        this.A00 = fbFragmentActivity;
    }
}
