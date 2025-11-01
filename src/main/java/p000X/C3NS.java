package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.util.Iterator;

/* renamed from: X.3NS */
/* loaded from: classes2.dex */
public final class C3NS implements InterfaceC75533dD {

    /* renamed from: $t */
    public final int f305$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C3NS(int i, Object obj, Object obj2, Object obj3) {
        this.f305$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    @Override // p000X.InterfaceC75533dD
    public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) {
        if (this.f305$t == 0) {
            C24750yX.A0G(c53032Yd, 0);
            if (c53032Yd.A06() == null) {
                return null;
            }
            C49023NfD c49023NfD = (C49023NfD) this.A02;
            C273418w.A06(c49023NfD.A02).softReport(AbstractC44809L6o.A00(187), "Exception in async uploader", c53032Yd.A06());
            ((MZ6) ((BSX) this.A01).A01).A00();
            ((SmartCaptureQpl) C273418w.A0D(c49023NfD.A03)).scpUploadFail((FbUserSession) this.A00);
            return null;
        }
        if (c53032Yd.A08() || c53032Yd.A09() || !AnonymousClass001.A1U(c53032Yd.A07())) {
            return c53032Yd.A08() ? C53032Yd.A02(C18N.A0g()) : ((C03G) this.A01).element;
        }
        C64742wW c64742wW = (C64742wW) this.A00;
        synchronized (c64742wW.A02) {
            if (c64742wW.A01) {
                throw AnonymousClass001.A0P("Object already closed");
            }
            if (!c64742wW.A00) {
                c64742wW.A00 = true;
                Iterator it = AnonymousClass001.A0v(c64742wW.A03).iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("runAction");
                }
            }
        }
        return C53032Yd.A01((InterfaceC75533dD) this.A02, C53032Yd.A02(AnonymousClass001.A0K()), C53032Yd.A0A);
    }
}
