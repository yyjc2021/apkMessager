package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.57C, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57C implements E7D {
    public final int A00;
    public final EnumC34131dQ A01;
    public final EnumC45771zl A02;
    public final U9Q A03;
    public final MigColorScheme A04;
    public final CharSequence A05;

    public C57C(EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, U9Q u9q, MigColorScheme migColorScheme, CharSequence charSequence, int i) {
        this.A01 = enumC34131dQ;
        this.A02 = enumC45771zl;
        this.A03 = u9q;
        this.A05 = charSequence;
        this.A00 = i;
        this.A04 = migColorScheme;
    }

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        C24750yX.A0G(e7d, 0);
        if (!C24750yX.areEqual(e7d.getClass(), C57C.class)) {
            return false;
        }
        C57C c57c = (C57C) e7d;
        return this.A01 == c57c.A01 && this.A02 == c57c.A02 && this.A03 == c57c.A03 && C24750yX.areEqual(this.A05, c57c.A05) && C24750yX.areEqual(this.A04, c57c.A04);
    }
}
