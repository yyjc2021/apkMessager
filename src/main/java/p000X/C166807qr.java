package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.7qr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166807qr implements InterfaceC44631Kzp {
    public final boolean A00;

    public C166807qr(boolean z) {
        this.A00 = z;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        if (this.A00) {
            return false;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        Capabilities capabilities = c131016Ek.A01.A00;
        C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(C1299269r.A00);
        return (c186248pg == null || !c186248pg.A00) && !C6E4.A00(interfaceC164647mX) && capabilities.A00(20);
    }

    public C166807qr() {
        this(false);
    }
}
