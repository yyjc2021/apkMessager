package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6pF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144696pF extends C184748mW implements InterfaceC162947je, InterfaceC162957jf {
    public final /* synthetic */ C144706pG A00;
    public final /* synthetic */ C144706pG A01;

    public C144696pF(Context context, FbUserSession fbUserSession, C144666pC c144666pC, C144676pD c144676pD) {
        C144706pG c144706pG = new C144706pG(fbUserSession, c144666pC, c144676pD);
        super(context, c144706pG);
        this.A00 = c144706pG;
        this.A01 = c144706pG;
    }

    @Override // p000X.InterfaceC162947je
    public void CxB(Capabilities capabilities) {
        this.A01.CxB(capabilities);
    }

    @Override // p000X.InterfaceC162957jf
    public void D6b(View view) {
        C24750yX.A0G(view, 0);
        this.A00.D6b(view);
    }
}
