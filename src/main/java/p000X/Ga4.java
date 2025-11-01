package p000X;

import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class Ga4 implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ GQE A02;
    public final /* synthetic */ InterfaceC36411HRl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public Ga4(FbUserSession fbUserSession, GQE gqe, InterfaceC36411HRl interfaceC36411HRl, String str, String str2, long j) {
        this.A02 = gqe;
        this.A01 = fbUserSession;
        this.A03 = interfaceC36411HRl;
        this.A04 = str;
        this.A05 = str2;
        this.A00 = j;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        GQE gqe = this.A02;
        GQE.A01(this.A01, gqe, this.A04, this.A05, this.A03.As9(), this.A00);
        return true;
    }
}
