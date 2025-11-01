package p000X;

import android.content.Context;
import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Jyz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class MenuItemOnMenuItemClickListenerC42180Jyz implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC164787ml A02;
    public final /* synthetic */ C135256Vv A03;
    public final /* synthetic */ String A04;

    public MenuItemOnMenuItemClickListenerC42180Jyz(Context context, FbUserSession fbUserSession, InterfaceC164787ml interfaceC164787ml, C135256Vv c135256Vv, String str) {
        this.A03 = c135256Vv;
        this.A02 = interfaceC164787ml;
        this.A04 = str;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        C135256Vv c135256Vv = this.A03;
        InterfaceC164787ml interfaceC164787ml = this.A02;
        c135256Vv.A06(((AbstractC1518678r) interfaceC164787ml).A03, "messenger_banner_overflow_button", this.A04);
        interfaceC164787ml.Cgy(this.A01, this.A00);
        return true;
    }
}
