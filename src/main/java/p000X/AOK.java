package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AOK implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C6WO A02;
    public final /* synthetic */ String A03;

    public AOK(Context context, FbUserSession fbUserSession, C6WO c6wo, String str) {
        this.A02 = c6wo;
        this.A01 = fbUserSession;
        this.A03 = str;
        this.A00 = context;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C6WO c6wo = this.A02;
        ((C135256Vv) c6wo.A03.get()).A05(AbstractC93724aA.A00(1372), this.A03);
        C23061AwO c23061AwOA04 = ((C93784aG) c6wo.A02.get()).A04(this.A00);
        c23061AwOA04.A0M(2132025206);
        c23061AwOA04.A05(2132025205);
        c23061AwOA04.A0A(null);
        c23061AwOA04.A0L().show();
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }
}
