package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.59S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59S implements InterfaceC163557ke {
    public long A00;
    public E7J A01;
    public MigColorScheme A02;
    public ImmutableList A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        return (interfaceC163557ke instanceof C59S) && this.A00 == ((C59S) interfaceC163557ke).A00;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00;
    }
}
