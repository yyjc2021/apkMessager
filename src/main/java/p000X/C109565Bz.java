package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109565Bz extends C0JW implements InterfaceC165347no {
    public MigColorScheme A00;
    public String A01;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        C24750yX.A0G(interfaceC162277iT, 0);
        return (interfaceC162277iT instanceof C109565Bz) && C24750yX.areEqual(((C109565Bz) interfaceC162277iT).A01, this.A01);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C109565Bz) {
                C109565Bz c109565Bz = (C109565Bz) obj;
                if (!C24750yX.areEqual(this.A01, c109565Bz.A01) || !C24750yX.areEqual(this.A00, c109565Bz.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }
}
