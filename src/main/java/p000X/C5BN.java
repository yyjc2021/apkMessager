package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5BN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5BN extends AbstractC156937Xd implements InterfaceC165347no {
    public MigColorScheme A00;
    public String A01;
    public boolean A02;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        C24750yX.A0G(interfaceC162277iT, 0);
        if (!(interfaceC162277iT instanceof C5BN)) {
            return false;
        }
        C5BN c5bn = (C5BN) interfaceC162277iT;
        return this.A02 == c5bn.A02 && C24750yX.areEqual(this.A00, c5bn.A00);
    }
}
