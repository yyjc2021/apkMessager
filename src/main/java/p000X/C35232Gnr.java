package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gnr */
/* loaded from: classes7.dex */
public final class C35232Gnr implements C4AD {
    public final /* synthetic */ C33051Fj8 A00;
    public final /* synthetic */ H7E A01;

    public C35232Gnr(C33051Fj8 c33051Fj8, H7E h7e) {
        this.A01 = h7e;
        this.A00 = c33051Fj8;
    }

    @Override // p000X.C4AD
    public boolean CDN() {
        return false;
    }

    @Override // p000X.C4AD
    public void onClick(View view) {
        C4C0 c4c0 = AnonymousClass200.A00;
        C24750yX.A0D(c4c0);
        c4c0.A02();
        H7E h7e = this.A01;
        FbUserSession fbUserSession = h7e.A02;
        Context context = h7e.A00;
        InterfaceC883249o interfaceC883249o = h7e.A04;
        AbstractC93764aE.A13(fbUserSession, context, interfaceC883249o);
        interfaceC883249o.Cfu(fbUserSession, context);
    }
}
