package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.ALn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21407ALn implements InterfaceC165487o4 {
    public final InterfaceC163107ju A00;
    public final AtomicBoolean A01;

    public C21407ALn(InterfaceC163107ju interfaceC163107ju) {
        C24750yX.A0G(interfaceC163107ju, 1);
        this.A00 = interfaceC163107ju;
        this.A01 = AbstractC93744aC.A10();
    }

    @Override // p000X.InterfaceC22147AgX
    public boolean CrQ(InterfaceC22186AhF interfaceC22186AhF) {
        this.A00.CrH(0);
        return true;
    }

    @Override // p000X.InterfaceC22147AgX
    public boolean CrS(InterfaceC22186AhF interfaceC22186AhF) {
        if (this.A01.getAndSet(true)) {
            return false;
        }
        this.A00.CrH(1);
        return true;
    }

    @Override // p000X.InterfaceC165487o4
    public void Crz() {
        this.A01.set(false);
    }
}
