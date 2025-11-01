package p000X;

import com.google.common.base.Function;

/* renamed from: X.5EG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5EG implements InterfaceC88884Cl, InterfaceC162267iS {
    public final InterfaceC163557ke A00;
    public final Function A01;
    public final Object A02;

    public C5EG(InterfaceC163557ke interfaceC163557ke, Function function, Object obj) {
        this.A00 = interfaceC163557ke;
        this.A02 = obj;
        this.A01 = function;
    }

    @Override // p000X.InterfaceC88884Cl
    public long Auf() {
        return this.A00.getId();
    }

    @Override // p000X.InterfaceC162267iS
    public boolean Bal(InterfaceC162267iS interfaceC162267iS) {
        if (interfaceC162267iS.getClass() != C5EG.class) {
            return false;
        }
        return this.A00.Bak(((C5EG) interfaceC162267iS).A00);
    }
}
