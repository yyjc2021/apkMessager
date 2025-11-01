package p000X;

import android.view.View;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6pD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144676pD implements InterfaceC162947je, InterfaceC162957jf {
    public Capabilities A00;
    public final C144686pE A01;
    public final C4H5 A02;

    public C144676pD(C4H5 c4h5) {
        C24750yX.A0G(c4h5, 1);
        C144686pE c144686pE = new C144686pE();
        this.A02 = c4h5;
        this.A01 = c144686pE;
        this.A00 = Capabilities.A02;
    }

    @Override // p000X.InterfaceC162947je
    public void CxB(Capabilities capabilities) {
        this.A00 = capabilities;
    }

    @Override // p000X.InterfaceC162957jf
    public void D6b(View view) {
        C24750yX.A0G(view, 0);
        this.A01.D6b(view);
    }
}
