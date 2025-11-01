package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.H5r, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35879H5r implements InterfaceC22036AeY {
    public FbUserSession A00;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) throws NumberFormatException {
        boolean zA0V = C24750yX.A0V(context, interfaceC1519178w);
        if (interfaceC1519178w instanceof C31780EtG) {
            G7m g7m = (G7m) AbstractC272018e.A05(99723);
            long j = Long.parseLong(((C31780EtG) interfaceC1519178w).A01);
            g7m.A00(this.A00, EDK.A01(context, this, 14), j, zA0V);
        }
    }
}
