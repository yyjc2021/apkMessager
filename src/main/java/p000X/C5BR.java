package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5BR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5BR implements InterfaceC165347no {
    public S2B A00;
    public C9YR A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162277iT, 0), C5BR.class)) {
            return false;
        }
        C5BR c5br = (C5BR) interfaceC162277iT;
        return this.A04 == c5br.A04 && C24750yX.areEqual(this.A03, c5br.A03) && C24750yX.areEqual(this.A02, c5br.A02) && this.A01 == c5br.A01;
    }
}
