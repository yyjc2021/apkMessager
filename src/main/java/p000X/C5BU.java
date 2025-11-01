package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5BU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5BU implements InterfaceC165347no {
    public final int A00;
    public final C29V A01;
    public final C29T A02;
    public final MigColorScheme A03;
    public final CharSequence A04;

    public C5BU(C29V c29v, C29T c29t, MigColorScheme migColorScheme, CharSequence charSequence, int i) {
        this.A04 = charSequence;
        this.A03 = migColorScheme;
        this.A02 = c29t;
        this.A01 = c29v;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (!(interfaceC162277iT instanceof C5BU)) {
            return false;
        }
        C5BU c5bu = (C5BU) interfaceC162277iT;
        return this.A04.equals(c5bu.A04) && this.A03.equals(c5bu.A03) && this.A02.equals(c5bu.A02) && this.A01.equals(c5bu.A01) && this.A00 == c5bu.A00;
    }
}
