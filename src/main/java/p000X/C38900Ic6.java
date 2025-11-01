package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.Ic6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38900Ic6 extends AbstractC41993JtO {
    public static final Handler A03;
    public static final MenuItemOnMenuItemClickListenerC42120Jvn A04;
    public HTL A00;
    public HTL A01;
    public L02 A02;

    static {
        MenuItemOnMenuItemClickListenerC42120Jvn menuItemOnMenuItemClickListenerC42120Jvn = new MenuItemOnMenuItemClickListenerC42120Jvn();
        A04 = menuItemOnMenuItemClickListenerC42120Jvn;
        A03 = new Handler(Looper.getMainLooper(), menuItemOnMenuItemClickListenerC42120Jvn);
    }
}
