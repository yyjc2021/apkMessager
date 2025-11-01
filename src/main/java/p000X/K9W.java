package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class K9W implements L0J {
    public static final String __redex_internal_original_name = "MessengerDialtoneController$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C41801sJ A03;
    public final /* synthetic */ String A04;

    public K9W(Context context, FbUserSession fbUserSession, C41801sJ c41801sJ, String str, long j) {
        this.A03 = c41801sJ;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A04 = str;
        this.A00 = j;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C41801sJ c41801sJ = this.A03;
        c41801sJ.A0H();
        C0M4 c0m4 = c41801sJ.A08;
        if (!((C40925JYe) c0m4.get()).A02()) {
            C41801sJ.A04(c41801sJ, this.A04, this.A00);
            return;
        }
        ((C40925JYe) c0m4.get()).A00(this.A01, this.A02, new K5J(this));
    }
}
