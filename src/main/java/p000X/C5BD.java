package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5BD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5BD implements InterfaceC165347no {
    public S2B A00;
    public MigColorScheme A01;
    public CharSequence A02;
    public String A03;
    public boolean A04;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162277iT, 0), C5BD.class)) {
            return false;
        }
        C5BD c5bd = (C5BD) interfaceC162277iT;
        return C24750yX.areEqual(this.A02, c5bd.A02) && this.A04 == c5bd.A04 && C24750yX.areEqual(this.A01, c5bd.A01);
    }
}
