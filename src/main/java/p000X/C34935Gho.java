package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gho */
/* loaded from: classes7.dex */
public final class C34935Gho implements C0M4 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C33385Foe A02;
    public final /* synthetic */ C34639Gcp A03;

    public C34935Gho(Context context, FbUserSession fbUserSession, C33385Foe c33385Foe, C34639Gcp c34639Gcp) {
        this.A03 = c34639Gcp;
        this.A02 = c33385Foe;
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        C32674FVj c32674FVj = new C32674FVj();
        c32674FVj.A00 = ECG.A0C();
        c32674FVj.A01 = new F7p((C4GJ) C1C7.A02(context, fbUserSession, 16585));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32674FVj;
    }
}
