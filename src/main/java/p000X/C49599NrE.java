package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.NrE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49599NrE implements InterfaceC162387ie {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C6W8 A02;

    public C49599NrE(Context context, FbUserSession fbUserSession, C6W8 c6w8) {
        this.A02 = c6w8;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC162387ie
    public void onFinish() {
        C6W2 c6w2 = this.A02.A00;
        if (c6w2 != null) {
            c6w2.A02(this.A00, this.A01, EnumC113315Th.A0E);
        }
    }
}
