package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* renamed from: X.3SM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3SM implements C4GZ {

    /* renamed from: $t */
    public final int f315$t;
    public final Object A00;

    public C3SM(Object obj, int i) {
        this.f315$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4GZ
    public void Cpo() throws Resources.NotFoundException {
        if (this.f315$t == 0) {
            LithoView lithoView = ((C34491e2) this.A00).A08;
            C18P.A11(lithoView, C18P.A0T(lithoView.getContext()));
            return;
        }
        C34271dg c34271dg = (C34271dg) this.A00;
        View view = c34271dg.mView;
        if (view != null) {
            C18P.A11(view, C18P.A0T(c34271dg.requireContext()));
        }
        C64492w3 c64492w3 = c34271dg.A09;
        if (c64492w3 != null) {
            C41703Jm6 c41703Jm6 = c64492w3.A0D;
            FbUserSession fbUserSession = c64492w3.A03;
            C24750yX.A0G(fbUserSession, 0);
            C41703Jm6.A00(fbUserSession, c41703Jm6);
        }
    }
}
