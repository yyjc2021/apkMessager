package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Axm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23135Axm extends ViewModel {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C23105AxC A03;
    public final C23131Axi A04;

    @NeverInline
    public C23135Axm(Context context, FbUserSession fbUserSession, C23105AxC c23105AxC, C23131Axi c23131Axi) {
        AbstractC22363AkO.A1U(context, fbUserSession, c23105AxC, c23131Axi);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = c23105AxC;
        this.A04 = c23131Axi;
        this.A02 = C273318u.A00(83221);
    }
}
