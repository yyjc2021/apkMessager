package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5BJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5BJ extends AbstractC156937Xd implements InterfaceC165347no {
    public MigColorScheme A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        C24750yX.A0G(interfaceC162277iT, 0);
        if (!(interfaceC162277iT instanceof C5BJ)) {
            return false;
        }
        C5BJ c5bj = (C5BJ) interfaceC162277iT;
        return this.A04 == c5bj.A04 && this.A03 == c5bj.A03 && C24750yX.areEqual(this.A02, c5bj.A02) && C24750yX.areEqual(this.A00, c5bj.A00);
    }
}
