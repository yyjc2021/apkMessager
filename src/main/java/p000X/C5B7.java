package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5B7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5B7 implements InterfaceC165347no {
    public MigColorScheme A00;
    public final S2B A01;
    public final CharSequence A02;
    public final String A03;
    public final boolean A04;

    public C5B7(S2B s2b, MigColorScheme migColorScheme, CharSequence charSequence, String str, boolean z) {
        this.A02 = charSequence;
        this.A04 = z;
        this.A00 = migColorScheme;
        this.A03 = str;
        this.A01 = s2b == null ? S2B.A01 : s2b;
    }

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162277iT, 0), C5B7.class)) {
            return false;
        }
        C5B7 c5b7 = (C5B7) interfaceC162277iT;
        return C24750yX.areEqual(this.A02, c5b7.A02) && this.A04 == c5b7.A04 && C24750yX.areEqual(this.A00, c5b7.A00) && C24750yX.areEqual(this.A03, c5b7.A03);
    }
}
