package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5BL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5BL extends AbstractC156937Xd implements InterfaceC165347no {
    public int A00;
    public E8P A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        C24750yX.A0G(interfaceC162277iT, 0);
        if (!(interfaceC162277iT instanceof C5BL)) {
            return false;
        }
        C5BL c5bl = (C5BL) interfaceC162277iT;
        return this.A04 == c5bl.A04 && C24750yX.areEqual(this.A02, c5bl.A02);
    }
}
