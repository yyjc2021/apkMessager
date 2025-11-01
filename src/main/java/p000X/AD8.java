package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AD8 implements InterfaceC21967AdQ {
    public final /* synthetic */ C197359Ri A00;

    public AD8(C197359Ri c197359Ri) {
        this.A00 = c197359Ri;
    }

    @Override // p000X.InterfaceC21967AdQ
    public void C7S(boolean z) {
        if (z) {
            C197359Ri c197359Ri = this.A00;
            FbUserSession fbUserSession = c197359Ri.A01;
            Context context = c197359Ri.A00;
            InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A04(context, fbUserSession, 68165);
            C8II c8ii = (C8II) AbstractC29061Hl.A04(context, fbUserSession, 65974);
            interfaceC22289Aj9.AFp();
            c8ii.A0J.clear();
        }
        C197359Ri c197359Ri2 = this.A00;
        C197359Ri.A00(c197359Ri2.A01, c197359Ri2);
    }
}
