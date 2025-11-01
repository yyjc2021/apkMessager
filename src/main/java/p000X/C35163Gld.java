package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gld, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35163Gld implements InterfaceC36291HMr {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C32884Fdy A02;
    public final /* synthetic */ String A03;

    public C35163Gld(Context context, FbUserSession fbUserSession, C32884Fdy c32884Fdy, String str) {
        this.A02 = c32884Fdy;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC36291HMr
    public void C4C(Integer num) {
        C32884Fdy c32884Fdy = this.A02;
        FbUserSession fbUserSession = this.A01;
        if (C18N.A1X(C1CO.A08(), 36311100931443452L)) {
            c32884Fdy.A00(this.A00, fbUserSession, this.A03);
        }
    }
}
