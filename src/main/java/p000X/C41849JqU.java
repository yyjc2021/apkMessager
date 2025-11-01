package p000X;

import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.JqU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41849JqU {
    public static final int A02 = C5CC.A00(C0RG.A0N);
    public DialogC37892Hzi A00;
    public final C273418w A01 = AbstractC165607oQ.A0M();

    public static final void A00(MenuItem.OnMenuItemClickListener onMenuItemClickListener, EnumC34141dR enumC34141dR, C41849JqU c41849JqU, MigColorScheme migColorScheme, C37903Hzt c37903Hzt, int i) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        InterfaceC44227Kt9 interfaceC44227Kt92;
        Drawable drawableA08 = AbstractC165617oR.A0D(c41849JqU.A01).A08(enumC34141dR, C2JK.SIZE_32, migColorScheme.B7P());
        MenuItemC42184Jz3 menuItemC42184Jz3Add = c37903Hzt.add(i);
        menuItemC42184Jz3Add.A00 = drawableA08;
        Menu menu = menuItemC42184Jz3Add.A03;
        boolean z = menu instanceof InterfaceC44227Kt9;
        if (z && (interfaceC44227Kt92 = (InterfaceC44227Kt9) menu) != null) {
            interfaceC44227Kt92.CAH(menuItemC42184Jz3Add);
        }
        menuItemC42184Jz3Add.A01 = AbstractC50172Iv.A05(AbstractC36435HSq.A01(C0CS.A00(((AbstractMenuC37525HsK) c37903Hzt).A03, A02)), migColorScheme.BCJ());
        if (z && (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) != null) {
            interfaceC44227Kt9.CAH(menuItemC42184Jz3Add);
        }
        menuItemC42184Jz3Add.A04 = onMenuItemClickListener;
    }
}
