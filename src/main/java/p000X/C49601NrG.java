package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.NrG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49601NrG implements InterfaceC162387ie {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C6W5 A02;

    public C49601NrG(Context context, FbUserSession fbUserSession, C6W5 c6w5) {
        this.A02 = c6w5;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC162387ie
    public void onFinish() {
        C135266Vw c135266Vw = this.A02.A00;
        if (c135266Vw != null) {
            c135266Vw.Cgy(this.A01, this.A00);
        }
    }
}
