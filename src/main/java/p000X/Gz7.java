package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes7.dex */
public final class Gz7 implements InterfaceC36355HPg {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ GAR A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;

    public Gz7(Context context, FbUserSession fbUserSession, GAR gar, String str, List list) {
        this.A02 = gar;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = str;
        this.A04 = list;
    }

    @Override // p000X.InterfaceC36355HPg
    public void C4R() {
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        A6k a6k = new A6k(context, fbUserSession, this.A02, this.A04, this.A03, 3);
        C41804Jnv c41804Jnv = new C41804Jnv(context);
        c41804Jnv.A03(2132023030);
        c41804Jnv.A02(2132023034);
        c41804Jnv.A05(a6k, 2132034698);
        c41804Jnv.A04(null, 2132021593);
        c41804Jnv.A01.A0I = true;
        c41804Jnv.A0C(true);
        c41804Jnv.A01();
    }

    @Override // p000X.InterfaceC36355HPg
    public void onSuccess() {
        ((C48286Myd) C273418w.A0D(this.A02.A01)).A00(C0RG.A0u);
    }
}
