package p000X;

import android.os.Build;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.HpS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37390HpS extends K24 implements InterfaceC44410KwE {
    public static Method A01;
    public InterfaceC44410KwE A00;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                A01 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    public void A02() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT > 28) {
            JBF.A00(this.A09);
            return;
        }
        Method method = A01;
        if (method != null) {
            try {
                method.invoke(this.A09, false);
            } catch (Exception unused) {
            }
        }
    }

    @Override // p000X.InterfaceC44410KwE
    public void CAU(MenuItem menuItem, K2O k2o) {
        InterfaceC44410KwE interfaceC44410KwE = this.A00;
        if (interfaceC44410KwE != null) {
            interfaceC44410KwE.CAU(menuItem, k2o);
        }
    }

    @Override // p000X.InterfaceC44410KwE
    public void CAV(MenuItem menuItem, K2O k2o) {
        InterfaceC44410KwE interfaceC44410KwE = this.A00;
        if (interfaceC44410KwE != null) {
            interfaceC44410KwE.CAV(menuItem, k2o);
        }
    }
}
