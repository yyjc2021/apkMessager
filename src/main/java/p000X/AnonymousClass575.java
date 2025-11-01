package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.575, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass575 implements InterfaceC163557ke {
    public final InterfaceC163557ke A00;
    public final InterfaceC162267iS A01;

    public AnonymousClass575(InterfaceC163557ke interfaceC163557ke, InterfaceC162267iS interfaceC162267iS) {
        this.A00 = interfaceC163557ke;
        this.A01 = interfaceC162267iS;
    }

    public static InterfaceC163557ke A00(InterfaceC163557ke interfaceC163557ke, List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC162267iS interfaceC162267iS = (InterfaceC162267iS) it.next();
                if (interfaceC162267iS != null) {
                    interfaceC163557ke = new AnonymousClass575(interfaceC163557ke, interfaceC162267iS);
                }
            }
        }
        return interfaceC163557ke;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof AnonymousClass575)) {
            return false;
        }
        AnonymousClass575 anonymousClass575 = (AnonymousClass575) interfaceC163557ke;
        return this.A00.Bak(anonymousClass575.A00) && this.A01.Bal(anonymousClass575.A01);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00.getId();
    }

    public String toString() {
        return AbstractC10760Rg.A0k(this.A00.toString(), " decorated by ", this.A01.toString());
    }
}
