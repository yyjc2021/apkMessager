package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ReportFragment;
import p000X.C0DX;
import p000X.C0N0;
import p000X.C0SJ;
import p000X.C24750yX;

/* loaded from: classes.dex */
public abstract class ComponentActivity extends Activity implements LifecycleOwner, C0N0 {
    public final C0SJ extraDataMap = new C0SJ(0);
    public final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this, true);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0B(String[] strArr) {
        int i;
        int i2;
        String str;
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation")) {
                        i = Build.VERSION.SDK_INT;
                        i2 = 31;
                        if (i >= i2) {
                            return true;
                        }
                    }
                    break;
                case 100470631:
                    str = "--dump-dumpable";
                    if (str2.equals(str)) {
                        i = Build.VERSION.SDK_INT;
                        i2 = 33;
                        if (i >= i2) {
                        }
                    }
                    break;
                case 472614934:
                    str = "--list-dumpables";
                    if (str2.equals(str)) {
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture")) {
                        i = Build.VERSION.SDK_INT;
                        i2 = 29;
                        if (i >= i2) {
                        }
                    }
                    break;
                case 1455016274:
                    return str2.equals("--autofill");
            }
        }
        return false;
    }

    @Override // p000X.C0N0
    public boolean DE6(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        C24750yX.A0C(getWindow().getDecorView());
        return DE6(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        C24750yX.A0C(getWindow().getDecorView());
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        this.lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(-1405646941);
        super.onCreate(bundle);
        ReportFragment.Companion.injectIfNeededIn(this);
        C0DX.A07(1408521919, iA00);
    }
}
