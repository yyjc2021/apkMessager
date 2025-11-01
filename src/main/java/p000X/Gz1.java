package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.ByteArrayInputStream;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gz1 implements HQL {
    public FbUserSession A00;
    public C35735H0d A01;
    public InterfaceC36430HSk A02;

    @Override // p000X.HQL
    public boolean BXD() {
        return this.A01 != null;
    }

    @Override // p000X.HQL
    public /* bridge */ /* synthetic */ Object CjO() {
        return this.A01;
    }

    @Override // p000X.HQL
    public void D2d(byte[] bArr) {
        InterfaceC36430HSk interfaceC36430HSk = this.A02;
        C58982lI c58982lI = C58972lH.A02;
        AbstractC30253EFc abstractC30253EFcB82 = interfaceC36430HSk.B82(new C58972lH(new ByteArrayInputStream(bArr)));
        try {
            C5GC.A00(abstractC30253EFcB82);
            abstractC30253EFcB82.A0o();
            Long lA0C = null;
            while (true) {
                C58942lE c58942lEA0h = abstractC30253EFcB82.A0h();
                byte b = c58942lEA0h.A00;
                if (b == 0) {
                    abstractC30253EFcB82.A0p();
                    C35735H0d c35735H0d = new C35735H0d();
                    c35735H0d.time = lA0C;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A01 = c35735H0d;
                    return;
                }
                if (c58942lEA0h.A03 == 1 && b == 10) {
                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFcB82);
                } else {
                    TIF.A00(abstractC30253EFcB82, b);
                }
            }
        } catch (C79233mE e) {
            C18960nH.A0Q("TimeSyncMqttResponseProcessorCallback", e, "setPayload failed");
        }
    }
}
