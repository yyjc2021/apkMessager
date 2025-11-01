package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Axb */
/* loaded from: classes6.dex */
public final class C23124Axb extends ViewModel {
    public FbUserSession A00;
    public C27846D9n A01;
    public C0WC A02;
    public C0WF A03;

    @NeverInline
    public final void A00(Context context) {
        C27846D9n c27846D9n = this.A01;
        FbUserSession fbUserSession = this.A00;
        Integer num = C0RG.A01;
        C18P.A1I(fbUserSession, num);
        CUA cua = new CUA();
        cua.A00 = fbUserSession;
        cua.A01 = num;
        cua.A02 = null;
        cua.A03 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c27846D9n.A02(context, cua);
    }
}
