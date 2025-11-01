package p000X;

import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.JkM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41606JkM {
    public DialogC37892Hzi A00;
    public final C273418w A02 = AbstractC165607oQ.A0M();
    public final int A01 = C5CC.A00(C0RG.A0N);

    public static final void A00(Drawable drawable, MenuItem.OnMenuItemClickListener onMenuItemClickListener, C41606JkM c41606JkM, MigColorScheme migColorScheme, C37903Hzt c37903Hzt, int i) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        InterfaceC44227Kt9 interfaceC44227Kt92;
        MenuItemC42184Jz3 menuItemC42184Jz3Add = c37903Hzt.add(i);
        menuItemC42184Jz3Add.A00 = drawable;
        Menu menu = menuItemC42184Jz3Add.A03;
        boolean z = menu instanceof InterfaceC44227Kt9;
        if (z && (interfaceC44227Kt92 = (InterfaceC44227Kt9) menu) != null) {
            interfaceC44227Kt92.CAH(menuItemC42184Jz3Add);
        }
        menuItemC42184Jz3Add.A01 = AbstractC50172Iv.A05(C0CS.A00(((AbstractMenuC37525HsK) c37903Hzt).A03, c41606JkM.A01) / 2, migColorScheme.BCJ());
        if (z && (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) != null) {
            interfaceC44227Kt9.CAH(menuItemC42184Jz3Add);
        }
        menuItemC42184Jz3Add.A04 = onMenuItemClickListener;
    }
}
