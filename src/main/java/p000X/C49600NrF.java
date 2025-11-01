package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.NrF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49600NrF implements InterfaceC162387ie {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C6W7 A02;

    public C49600NrF(Context context, FbUserSession fbUserSession, C6W7 c6w7) {
        this.A02 = c6w7;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC162387ie
    public void onFinish() {
        C6W1 c6w1 = this.A02.A00;
        if (c6w1 != null) {
            c6w1.Cgy(this.A01, this.A00);
        }
    }
}
