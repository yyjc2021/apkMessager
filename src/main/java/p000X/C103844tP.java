package p000X;

import android.database.SQLException;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4tP */
/* loaded from: classes4.dex */
public final class C103844tP {
    public final C0NH A00;
    public final C1D3 A01;
    public final InterfaceC17960lN A02;
    public final C103984td A03;

    public C103844tP(FbUserSession fbUserSession) {
        C103984td c103984tdA00 = ((C61612qq) AbstractC272018e.A05(16926)).A00(fbUserSession);
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A03 = c103984tdA00;
        this.A01 = c1d3;
        this.A02 = interfaceC17960lN;
        this.A00 = c0nh;
    }

    @NeverInline
    public void A00() throws SQLException {
        this.A03.A04(AbstractC103994te.A00, Integer.toString(Build.VERSION.SDK_INT));
    }
}
