package p000X;

import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Jz0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class MenuItemOnMenuItemClickListenerC42181Jz0 implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C38901Ic7 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public MenuItemOnMenuItemClickListenerC42181Jz0(FbUserSession fbUserSession, C38901Ic7 c38901Ic7, String str, String str2, float f, float f2) {
        this.A03 = c38901Ic7;
        this.A02 = fbUserSession;
        this.A04 = str;
        this.A05 = str2;
        this.A00 = f;
        this.A01 = f2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        C38901Ic7.A00(this.A02, this.A03, this.A04, this.A00, this.A01);
        return true;
    }
}
