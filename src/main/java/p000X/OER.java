package p000X;

import android.content.Context;
import com.facebook.auth.login.p006ui.GenericLoginApprovalViewGroup;

/* loaded from: classes9.dex */
public final class OER implements Runnable {
    public static final String __redex_internal_original_name = "GenericLoginApprovalViewGroup$6";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ GenericLoginApprovalViewGroup A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public OER(Context context, GenericLoginApprovalViewGroup genericLoginApprovalViewGroup, String str, String str2) {
        this.A01 = genericLoginApprovalViewGroup;
        this.A00 = context;
        this.A03 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41804Jnv c41804Jnv = new C41804Jnv(this.A00);
        c41804Jnv.A0B(this.A03);
        c41804Jnv.A0A(this.A02);
        c41804Jnv.A05(null, 2132029486);
        c41804Jnv.A0C(true);
        c41804Jnv.A01();
    }
}
