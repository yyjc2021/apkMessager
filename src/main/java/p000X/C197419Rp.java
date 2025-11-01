package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.9Rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197419Rp extends C99J implements InterfaceC22329Ajq {
    public ImmutableList A00;

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A09;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        if (interfaceC22329Ajq instanceof C197419Rp) {
            return C24750yX.areEqual(this.A00, ((C197419Rp) interfaceC22329Ajq).A00);
        }
        return false;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A09 == interfaceC22329Ajq.BBO();
    }
}
