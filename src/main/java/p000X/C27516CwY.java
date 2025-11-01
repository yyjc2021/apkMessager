package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.CwY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27516CwY {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C22709Aq9 A02;

    public C27516CwY(FbUserSession fbUserSession, C41681s6 c41681s6, C22709Aq9 c22709Aq9) {
        this.A02 = c22709Aq9;
        this.A01 = c41681s6;
        this.A00 = fbUserSession;
    }

    public final void A00(BOE boe, String str, List list, boolean z) {
        C27228Cqx c27228Cqx = this.A02.A08;
        c27228Cqx.A00 = boe;
        c27228Cqx.A02 = list;
        c27228Cqx.A01 = str;
        C41681s6 c41681s6 = this.A01;
        FbUserSession fbUserSession = this.A00;
        Context context = c41681s6.A0C;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22352AkD.A0U(new Object[]{fbUserSession, context, boe, list, str, Boolean.valueOf(z)}, 0), "updateState:CoplayPrivacyContentTextComponent.updatePermissions");
        }
    }
}
